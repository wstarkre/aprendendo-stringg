package com.javanauta.aprendendo_springg.business;

import com.javanauta.aprendendo_springg.infrastructure.entity.Usuario;
import com.javanauta.aprendendo_springg.infrastructure.exceptions.ConflictException;
import com.javanauta.aprendendo_springg.infrastructure.repository.UsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.lang.module.ResolutionException;

@Service
@RequiredArgsConstructor
public class UsuarioService {


    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public Usuario salvaUsuario(Usuario usuario) {
        try {
            emailExiste(usuario.getEmail());
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
            return usuarioRepository.save(usuario);
        } catch (ConflictException e) {
            throw new ConflictException("Email já cadasrado", e.getCause());
        }
    }

    public void emailExiste(String email){
        try{
            boolean existe = verificaEmailExistente(email);
            if(existe){
                throw new ConflictException("Email já cadastrado" + email);
            }
        }catch (ConflictException e){
            throw new ConflictException("Email já cadastrado" + e.getCause());
        }
    }
     public boolean verificaEmailExistente(String email){
        return usuarioRepository.existsByEmail(email);
     }

     public Usuario buscarUsuarioPorEmail(String email){
        return usuarioRepository.findByEmail(email).orElseThrow(
                ()-> new ResolutionException("Email não encontrado" + email));
     }
     public void deletaUsuarioPorEmail(String email){
        usuarioRepository.deleteByEmail(email);
     }
}