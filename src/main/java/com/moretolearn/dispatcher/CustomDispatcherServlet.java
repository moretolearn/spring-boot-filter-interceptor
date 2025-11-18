package com.moretolearn.dispatcher;

import org.springframework.web.servlet.DispatcherServlet;
import org.springframework.stereotype.Component;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@Component
public class CustomDispatcherServlet extends DispatcherServlet {

	private static final long serialVersionUID = 1L;

	@Override
    protected void doDispatch(HttpServletRequest request, HttpServletResponse response) throws Exception {
        System.out.println("[DispatcherServlet] Custom logic before dispatching request: " + request.getRequestURI());

        super.doDispatch(request, response);

        System.out.println("[DispatcherServlet] Custom logic after dispatching request: " + request.getRequestURI());
    }
}

