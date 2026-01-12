package com.payment.app.config;

import com.payment.app.interceptor.HeaderInterceptor;
import com.payment.app.interceptor.RequestLoggingInterceptor;
import com.payment.app.resolver.PaymentRequestHeadersArgumentResolver;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.method.support.HandlerMethodArgumentResolver;
import org.springframework.web.servlet.config.annotation.*;

import java.util.List;

@Configuration
public class WebConfig implements WebMvcConfigurer {

    private final HeaderInterceptor headerInterceptor;
    private final RequestLoggingInterceptor requestLoggingInterceptor;

    public WebConfig(HeaderInterceptor headerInterceptor,
                     RequestLoggingInterceptor requestLoggingInterceptor) {
        this.headerInterceptor = headerInterceptor;
        this.requestLoggingInterceptor = requestLoggingInterceptor;
    }

    @Override
    public void addInterceptors(InterceptorRegistry registry) {
        registry.addInterceptor(headerInterceptor).order(0);         // validate + set MDC
        registry.addInterceptor(requestLoggingInterceptor).order(1); // request start/end logs
    }

    @Override
    public void addArgumentResolvers(List<HandlerMethodArgumentResolver> resolvers) {
        resolvers.add(new PaymentRequestHeadersArgumentResolver());
    }
}
