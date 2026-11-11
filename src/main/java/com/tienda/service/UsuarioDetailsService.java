/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda.service;

import com.tienda.model.Usuario;
import com.tienda.repository.UsuarioRepository;
import jakarta.servlet.http.HttpSession;
import java.util.stream.Collectors;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

/**
 *
 * @author Juan
 */
@Service("userDetailsService")
@RequiredArgsConstructor
public class UsuarioDetailsService implements UserDetailsService{

    //se accede al repositorio de usuarios
    private final UsuarioRepository usuarioRepository;
    // se va a almacenar la foto del usuario en una variable de session
    private final HttpSession session;
    
    // este método busca un usuario en la tabla de usuarios
    // si lo encuentra guarda la foto en una variable de session 
    
    @Override
    @Transactional(readOnly=true)
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        // Se busca el usuario por medio del username
        Usuario usuario = usuarioRepository.findByUsernameAndActivoTrue(username)
                .orElseThrow(() -> new UsernameNotFoundException("Usuario no encontrado"+username));
        
        // si estamos acá, es que el usuario SI se encuentró, podemos tomar su foto
        session.removeAttribute("imagenUsuario");
        session.setAttribute("imagenUsuario", usuario.getRutaImagen());
    
        // se cargan los roles del usuario y se generan como roles de seguridad
        var roles = usuario.getRoles().stream()
                .map(rol -> new SimpleGrantedAuthority("ROLE_"+rol.getRol()))
                .collect(Collectors.toSet());
    
        return new User(usuario.getUsername(), usuario.getPassword(), roles);
        
    }    
    
}
