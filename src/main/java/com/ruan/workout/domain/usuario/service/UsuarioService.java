package com.ruan.workout.domain.usuario.service;

import com.ruan.workout.domain.usuario.dto.UsuarioDTO;
import com.ruan.workout.domain.usuario.enums.RoleEnum;
import com.ruan.workout.domain.usuario.enums.StatusUsuario;
import com.ruan.workout.infra.exception.ValidationPesoException;
import com.ruan.workout.infra.exception.ValidationUsuarioException;
import com.ruan.workout.domain.usuario.Usuario;
import com.ruan.workout.domain.usuario.UsuarioRepository;
import lombok.AllArgsConstructor;
import org.jspecify.annotations.NonNull;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
@AllArgsConstructor
public class UsuarioService {
    private final PasswordEncoder passwordEncoder;
    private final UsuarioRepository usuarioRepository;

    public void cadastro(UsuarioDTO dto) {

        if (usuarioRepository.existsByEmailOrUsuario(dto.email(), dto.usuario())){
            throw new ValidationUsuarioException("Usuário já cadastrado no sistema");
        }

        Usuario usuario = new Usuario();
        usuario.setName(dto.name());
        usuario.setEmail(dto.email());
        usuario.setUsuario(dto.usuario());
        usuario.setTelefone(dto.telefone());
        usuario.setDataNascimento(dto.dataNascimento());
        usuario.setPersonalId(dto.personalId());

        // Criptografa a senha
        String senhaCriptografada = passwordEncoder.encode(dto.password());
        usuario.setPassword(senhaCriptografada);

        // Criação da Data de Cadastro do Usuário
        usuario.setDataCadastro(LocalDateTime.now());

        if (dto.role()!= null) {
            usuario.setRole(dto.role());

        } else {
            usuario.setRole(RoleEnum.USUARIOALUNO);
        }

        usuario.setStatus(StatusUsuario.ATIVO);

        usuarioRepository.save(usuario);
    }


    public void atualizarSenha(Long id, String senhaAtual, String novaSenha) {
        Usuario usuario = usuarioExiste(id);

        // Verifica se a senha atual está correta
        boolean senhaBate = passwordEncoder.matches(senhaAtual, usuario.getPassword());

        // Se a senha estiver errada, lança uma exceção
        if (!senhaBate) {
            throw new ValidationUsuarioException("Senha atual Incorreta!");
        }

        // Se a senha estiver correta, atualiza a senha
        String senhaNovaCriptografada = passwordEncoder.encode(novaSenha);
        usuario.setPassword(senhaNovaCriptografada);

        // Salva no Banco
        usuarioRepository.save(usuario);
    }

    @Transactional
    public void atualizarPesoMeta(BigDecimal pesoMeta, Long idUsuario) {
        if (pesoMeta == null || pesoMeta.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ValidationPesoException("Peso Invalido! Tente novamente! ");
        }
        Usuario usuario = usuarioExiste(idUsuario);
        usuario.setPesoMeta(pesoMeta);
        usuario.setDataAtualizacao(LocalDateTime.now());
        return;
    }

    @Transactional(readOnly = true)
    public BigDecimal consultaPesoMeta(Long idUsuario) {
        Usuario usuario = usuarioExiste(idUsuario);
        return usuario.getPesoMeta();
    }
    public void deletaUsuario(Long id) {
        Usuario usuario = usuarioRepository.findById(id).orElseThrow(() -> new ValidationUsuarioException("Usuario não encontrado"));
        usuario.setStatus(StatusUsuario.INATIVO);
        usuarioRepository.save(usuario);
    }

    private @NonNull Usuario usuarioExiste(Long idUsuario) {
        return usuarioRepository.findById(idUsuario).orElseThrow(() -> new ValidationUsuarioException("Usuario não encontrado ou não cadastrado no sistema!"));
    }


}
