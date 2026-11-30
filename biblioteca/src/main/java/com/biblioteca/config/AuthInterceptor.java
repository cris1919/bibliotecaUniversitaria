package com.biblioteca.config;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;
import com.biblioteca.models.Bibliotecario;
import org.springframework.web.servlet.HandlerInterceptor;

public class AuthInterceptor implements HandlerInterceptor {

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) throws Exception {
        HttpSession session = request.getSession(false);

        if (session == null || session.getAttribute("bibliotecarioLogueado") == null) {
            response.sendRedirect(request.getContextPath() + "/login");
            return false;
        }
        if (request.getRequestURI().startsWith(request.getContextPath() + "/bibliotecarios")) {
            Object usuario = session.getAttribute("bibliotecarioLogueado");
            if (!(usuario instanceof Bibliotecario bibliotecario) || !"ADMIN".equals(bibliotecario.getRol())) {
                response.sendError(HttpServletResponse.SC_FORBIDDEN, "No tienes permiso para administrar bibliotecarios.");
                return false;
            }
        }
        return true;
    }
}
