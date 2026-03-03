package com.example.mission02.config;

import com.example.mission02.model.Authority;
import com.example.mission02.model.Member;
import com.example.mission02.model.MemberUserDetails;
import com.example.mission02.repository.AuthorityRepository;
import com.example.mission02.repository.MemberRepository;
import org.springframework.context.annotation.Bean;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.builders.WebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityCustomizer;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.RememberMeServices;
import org.springframework.security.web.authentication.rememberme.JdbcTokenRepositoryImpl;
import org.springframework.security.web.authentication.rememberme.PersistentTokenBasedRememberMeServices;
import org.springframework.security.web.authentication.rememberme.PersistentTokenRepository;
import org.springframework.stereotype.Controller;

import javax.sql.DataSource;
import java.util.List;

@Controller
public class SecurityConfig {

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }

    @Bean
    public UserDetailsService userDetailsService(MemberRepository memberRepository,
                                                 AuthorityRepository authorityRepository) {
        return new UserDetailsService() {
            @Override
            public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
                Member member = (Member) memberRepository.findByEmail(username).orElseThrow();
                List<Authority> authorities = authorityRepository.findByMember(member);
                return new MemberUserDetails(member, authorities);
            }
        };
    }

    @Bean
    PersistentTokenRepository persistentTokenRepository(DataSource dataSource) {
        JdbcTokenRepositoryImpl repository = new JdbcTokenRepositoryImpl();
        repository.setDataSource(dataSource);
        return repository;
    }

    @Bean
    RememberMeServices rememberMeServices(UserDetailsService userDetailsService,
                                          PersistentTokenRepository persistentTokenRepository) {
        return new PersistentTokenBasedRememberMeServices(
                "myRememberMeKey",
                userDetailsService,
                persistentTokenRepository
        );
    };

    @Bean
    public WebSecurityCustomizer webSecurityCustomizer() {
        return new WebSecurityCustomizer() {
            @Override
            public void customize(WebSecurity web) {
                web.ignoring().requestMatchers(
                        "/css/**",
                        "/js/**",
                        "/image/**"
                );
            }
        };
    }
/*    2.메인 페이지 작성(모든 사용자 접근 가능)

- 비로그인 사용자 - 로그인 페이지 이동 태그 제공

- 로그인 사용자 - 환영 메세지 출력 태그 및 로그아웃 페이지 이동 태그 제공

- 권한과 관련 있는 페이지의 이동 태그 제공*/

    @Bean
    public SecurityFilterChain securityFilterChain(HttpSecurity http,
                                                   RememberMeServices rememberMeServices) throws Exception {
        http.authorizeHttpRequests(authorize -> authorize
                    .requestMatchers("/", "/home", "/login", "/product/list").permitAll()
                    .anyRequest().authenticated())
                .rememberMe(remember -> remember.rememberMeServices(rememberMeServices))
                .formLogin(login -> login
                        .loginPage("/login")
                        .defaultSuccessUrl("/")
                        .usernameParameter("username")
                        .passwordParameter("password")
                        .permitAll())
                .logout(logout -> logout
                        .logoutUrl("/logout")
                        .logoutSuccessUrl("/home")
                        .permitAll());
        return http.build();
    }
}
