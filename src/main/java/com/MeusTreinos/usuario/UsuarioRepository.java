package com.MeusTreinos.usuario;

import com.MeusTreinos.Aluno;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.security.core.userdetails.UserDetails;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    UserDetails findByLogin(String usuario);

    boolean existsByLogin(@NotBlank String login);

    boolean existsByEmail(@NotBlank @Email String email);

    @Query("SELECT u From Usuario u WHERE u.login = ?1")
    Optional<Usuario> existePeloLogin(@NotBlank String subject);

    @Query("SELECT u.usuarioVerificado FROM Usuario u WHERE u.login = ?1 AND u.usuarioVerificado = ?2")
    Boolean existsByLoginAndUsuarioVerificado(String login, boolean verificado);
}
