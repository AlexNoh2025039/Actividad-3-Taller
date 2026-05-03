package com.alexandernoh.supermercado.config;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import java.io.IOException;

public class CustomSuccessHandler implements AuthenticationSuccessHandler {


    @Override
    public void onAuthenticationSuccess(HttpServletRequest request,
                                        HttpServletResponse response,
                                        Authentication authentication) throws IOException, ServletException {

        for (GrantedAuthority role : authentication.getAuthorities()) {

            if (role.getAuthority().equals("ROLE_ADMIN")) {
                response.sendRedirect("/admin/home");
                return;
            }

            if (role.getAuthority().equals("ROLE_USER")) {
                response.sendRedirect("/home");
                return;
            }
        }

        response.sendRedirect("/home");
    }
}