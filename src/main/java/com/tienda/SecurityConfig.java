/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.tienda;

import com.tienda.model.Ruta;
import com.tienda.service.RutaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Lazy;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;

/**
 *
 * @author Juan
 */
@Configuration
public class SecurityConfig {

    // queda en comentario pero ya no aplica
    // rutas públicas
//    public static final String[] PUBLIC_URLS = {
//        "/",
//        "/index",
//        "/fav/**",
//        "/carrito/**",
//        "/consultas/**",
//        "/registro/**",
//        "/js/**",
//        "/webjars/**",
//        "/login",
//        "/acceso_denegado"
//    };
//
//    // rutas para el rol "usuario"
//    public static final String[] USUARIO_URLS = {
//        "/facturar/carrito",};
//
//    // rutas para "vendedor o admin"
//    public static final String[] ADMIN_OR_VENDOR_URLS = {
//        "/producto/listado",
//        "/categoria/listado",
//        "/usuario/listado"
//    };
//
//    // rutas para rol "admin"
//    public static final String[] ADMIN_URLS = {
//        "/producto/**",
//        "/categoria/**",
//        "/usuario/**"
//    };

    // proceso de autorización (una persona cuando se hace el login y entra, se llama autenticación
    // luego de autenticarse, tiene que existir autorización, se autoriza acceso a diferentes elementos
    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http, 
            @Lazy RutaService rutaService) throws Exception {

        var rutas = rutaService.getRutas();
        
        http.authorizeHttpRequests(request -> {
            for(Ruta ruta: rutas) {
                if (ruta.isRequiereRol()) {
                    request.requestMatchers(ruta.getRuta()).hasRole(ruta.getRol().getRol());
                } else {
                    request.requestMatchers(ruta.getRuta()).permitAll();
                }
            }
            request.anyRequest().authenticated();
        });
        
        http.formLogin(form -> form.loginPage("/login")
                .loginProcessingUrl("/login")
                .defaultSuccessUrl("/", true)
                .failureUrl("/login?error=true")
                .permitAll()
        ).logout(logout -> logout.logoutUrl("/logout")
                .logoutSuccessUrl("/login?logout=true")
                .invalidateHttpSession(true)
                .deleteCookies("JSESSIONID")
                .permitAll()
        ).sessionManagement(session -> session.maximumSessions(1)
                .maxSessionsPreventsLogin(false)
        );

        return http.build();

    }

    // se crea un método para generar claves encriptadas
    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    // Se crean 3 usuarios con 3 roles (ya no aplica, queda en comentario, porque ahora es automático)
//    @Bean
//    public UserDetailsService users(PasswordEncoder passwordEncoder) {
//        UserDetails usuario1 = User.builder()
//                .username("juan")
//                .password(passwordEncoder.encode("123"))
//                .roles("ADMIN")
//                .build();
//        UserDetails usuario2 = User.builder()
//                .username("rebeca")
//                .password(passwordEncoder.encode("456"))
//                .roles("VENDEDOR")
//                .build();    
//        UserDetails usuario3 = User.builder()
//                .username("pedro")
//                .password(passwordEncoder.encode("789"))
//                .roles("USUARIO")
//                .build(); 
//        
//        return new InMemoryUserDetailsManager(usuario1,usuario2,usuario3);
//    }

    @Autowired
    public void configurerGlobal(AuthenticationManagerBuilder build,
            @Lazy PasswordEncoder passwordEncoder,
            @Lazy UserDetailsService userDetailsService ) {
    
        build.userDetailsService(userDetailsService).passwordEncoder(passwordEncoder);
    
    }


}
