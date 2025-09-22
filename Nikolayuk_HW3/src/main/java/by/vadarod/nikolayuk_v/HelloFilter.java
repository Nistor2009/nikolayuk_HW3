package by.vadarod.nikolayuk_v;

import jakarta.servlet.*;

import java.io.IOException;

public class HelloFilter implements Filter {
    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        System.out.println("Привет\n" +
                "сервлет");
        filterChain.doFilter(servletRequest, servletResponse);
    }
}
