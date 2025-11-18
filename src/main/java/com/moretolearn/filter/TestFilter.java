  package com.moretolearn.filter;

import java.io.IOException;

import org.springframework.stereotype.Component;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;

@Component
public class TestFilter implements Filter{

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
		// 🔹 Code executed BEFORE controller (pre-processing)
        System.out.println("[Filter] Request received at: " + System.currentTimeMillis());

        // Continue filter chain (move to next filter or DispatcherServlet)
        chain.doFilter(request, response);

        // 🔹 Code executed AFTER controller (post-processing)
        System.out.println("[Filter] Response sent at: " + System.currentTimeMillis());
	}

}
