package com.devesh.product.configuration.security;

import lombok.AllArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.authentication.configuration.AuthenticationConfiguration;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableMethodSecurity
public class SpringSecurityConfig   {


    UserDetailsService userDetailsService;

    public SpringSecurityConfig(UserDetailsService userDetailsService) {
        this.userDetailsService = userDetailsService;
    }

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http)
    {
        http.csrf((cs) ->cs.disable())
                .authorizeHttpRequests((auth)->
                        auth.requestMatchers(HttpMethod.POST,"/user/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.PUT,"/user/**").hasRole("ADMIN")
                                .requestMatchers(HttpMethod.DELETE).hasRole("ADMIN")
                                .requestMatchers(HttpMethod.GET,"/user/**").hasAnyRole("ADMIN","USER")
                                .anyRequest().authenticated())
                .httpBasic( Customizer.withDefaults());
        return http.build();
    }


//        @Bean
//        public UserDetailsService userDetailsService()
//        {
//            UserDetails admin= User.builder()
//                    .username("admin")
//                    .password(passwordEncoder().encode("admin"))
//                    .roles("ADMIN")
//                    .build();
//
//            UserDetails user= User.builder()
//                    .username("user")
//                    .password(passwordEncoder().encode("user"))
//                    .roles("USER")
//                    .build();
//
//            return new InMemoryUserDetailsManager(admin,user);
//        }

        @Bean
        public static PasswordEncoder passwordEncoder()
        {
            return new BCryptPasswordEncoder();
        }

        /// ///////////////    authentcationManager

        @Bean
        AuthenticationManager authenticationManager(AuthenticationConfiguration configuration) throws Exception
        {
            return configuration.getAuthenticationManager();
        }

}
