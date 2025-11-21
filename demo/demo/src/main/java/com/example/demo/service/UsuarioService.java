package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class UsuarioService implements UserDetailsService {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder){
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        return usuarioRepository.findByUsername(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuário não encontrado: " + username));
    }

    public Usuario save(Usuario usuario){
        String senhaCodificada = passwordEncoder.encode(usuario.getPassword());
        usuario.setPassword(senhaCodificada);

        if(usuario.getRole() == null || usuario.getRole().isEmpty()){
            usuario.setRole("ROLE_USER");
        }
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> findAll(){
        return usuarioRepository.findAll();
    }

    public Optional<Usuario> findById(Long id){
        return usuarioRepository.findById(id);
    }

    public Usuario update(Usuario usuarioAtualizado){
        return usuarioRepository.findById(Long.valueOf(usuarioAtualizado.getRole()))
                .map(usuarioExistente -> {
                    String novaSenha = usuarioAtualizado.getPassword();
                    if(novaSenha != null && !novaSenha.isEmpty()){
                        usuarioExistente.setPassword(passwordEncoder.encode(novaSenha));
                    }

                    usuarioExistente.setUsername(usuarioAtualizado.getUsername());
                    usuarioExistente.setRole(usuarioAtualizado.getRole());

                    return usuarioRepository.save(usuarioExistente);

                })
                .orElse(null);
    }

    public void delete(Long id){
        usuarioRepository.deleteById(id);
    }
}
