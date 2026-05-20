package com.MeusTreinos.usuario;

import com.MeusTreinos.usuario.autenticacaoECadastroDeUsuarios.cadastroDeUsuario.DadosCadastroUsuario;
import jakarta.persistence.*;
import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Collection;
import java.util.List;

@Entity(name = "Usuario")
@Table(name = "usuarios")
@EqualsAndHashCode(of = "id")
@Data
public class Usuario implements UserDetails {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String login;
    private String senha;
    private String email;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String tokenUsuarios;

    private boolean usuarioVerificado;


    private String nome;
    private LocalDate dataAniversario;
    private String numeroDoUsuario;
    private LocalDate dataDeNascimento;
    private LocalDateTime dataDeCadastro;

    public Usuario(DadosCadastroUsuario dados, String senha, LocalDateTime dataDeCadastro, Role role, boolean usuarioVerificado) {
        this.login = dados.login();
        this.senha = senha;
        this.nome = dados.nome();
        this.role = role;
        this.dataDeCadastro = dataDeCadastro;
        this.usuarioVerificado = usuarioVerificado;
    }

    public Usuario(){

    }


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        if (this.role == Role.ADMIN) {
            return List.of(new SimpleGrantedAuthority("ROLE_ADMIN"), new SimpleGrantedAuthority("ROLE_USER"));
        }
        return List.of(new SimpleGrantedAuthority("ROLE_USER"));
    }

    @Override
    public String getPassword() {
        return senha;
    }

    @Override
    public String getUsername() {
        return login;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return this.usuarioVerificado;
    }
}