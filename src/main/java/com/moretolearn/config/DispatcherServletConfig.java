package com.moretolearn.config;

import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.boot.webmvc.autoconfigure.DispatcherServletPath;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import com.moretolearn.dispatcher.CustomDispatcherServlet;

@Configuration
public class DispatcherServletConfig {
    
	@Bean
    public ServletRegistrationBean<CustomDispatcherServlet> customDispatcher() {
		CustomDispatcherServlet servlet = new CustomDispatcherServlet();
        ServletRegistrationBean<CustomDispatcherServlet> registration =
                new ServletRegistrationBean<>(servlet, "/");
        registration.setLoadOnStartup(1);
        servlet.setContextConfigLocation("");
        return registration;
    }
}

