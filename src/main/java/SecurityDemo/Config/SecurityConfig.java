package SecurityDemo.Config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;

@Configuration 
public class SecurityConfig {
     @Bean
         public SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {

             http
                 .authorizeHttpRequests(auth -> auth
                     .requestMatchers("/login").permitAll()
                     .anyRequest().authenticated()
                 )
                 .formLogin(form -> form
                     .loginPage("/login")
                     .loginProcessingUrl("/login")   // IMPORTANT FIX
                     .defaultSuccessUrl("/home", true)
                     .permitAll()
                 )
                 .logout(out -> out
                     .logoutSuccessUrl("/login?logout")
                     .permitAll()
                 );

             return http.build();
         }
     
}
