package com.payment.app.resolver;

import com.payment.app.headers.PaymentRequestHeaders;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.MethodParameter;
import org.springframework.web.bind.support.WebDataBinderFactory;
import org.springframework.web.context.request.NativeWebRequest;
import org.springframework.web.method.support.*;

public class PaymentRequestHeadersArgumentResolver implements HandlerMethodArgumentResolver {

    private static final String ATTR_REQUEST_ID = "attr.requestId";
    private static final String ATTR_CLIENT_ID = "attr.clientId";
    private static final String ATTR_SESSION_ID = "attr.sessionId";
    private static final String ATTR_CORRELATION_ID = "attr.correlationId";

    @Override
    public boolean supportsParameter(MethodParameter parameter) {
        return PaymentRequestHeaders.class.isAssignableFrom(parameter.getParameterType());
    }

    @Override
    public Object resolveArgument(MethodParameter parameter,
                                  ModelAndViewContainer mavContainer,
                                  NativeWebRequest webRequest,
                                  WebDataBinderFactory binderFactory) {

        HttpServletRequest req = webRequest.getNativeRequest(HttpServletRequest.class);

        return new PaymentRequestHeaders(
                (String) req.getAttribute(ATTR_REQUEST_ID),
                (String) req.getAttribute(ATTR_CLIENT_ID),
                (String) req.getAttribute(ATTR_SESSION_ID),
                (String) req.getAttribute(ATTR_CORRELATION_ID)
        );
    }

    public static void setAttributes(HttpServletRequest req,
                                     String requestId,
                                     String clientId,
                                     String sessionId,
                                     String correlationId) {
        req.setAttribute(ATTR_REQUEST_ID, requestId);
        req.setAttribute(ATTR_CLIENT_ID, clientId);
        req.setAttribute(ATTR_SESSION_ID, sessionId);
        req.setAttribute(ATTR_CORRELATION_ID, correlationId);
    }
}
