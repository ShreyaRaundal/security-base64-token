package com.mgf.securityjwt.aspect;

import com.mgf.securityjwt.Security.TokenUtil;
import com.mgf.securityjwt.Service.UserService;
import com.mgf.securityjwt.annotation.MFS;
import com.mgf.securityjwt.exception.InvalidTokenException;
import jakarta.servlet.http.HttpServletRequest;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Aspect
@Component
public class MFSSecurityAspect {

    private static final Logger log =
            LoggerFactory.getLogger(MFSSecurityAspect.class);

    @Autowired
    private HttpServletRequest request;

    @Autowired
    private UserService userService;

    @Before("@annotation(mfs)")
    public void validateToken(MFS mfs) {

        log.info("MFS Security check for URI={}", request.getRequestURI());

        String token = request.getHeader("Authorization");
        if (token == null) {
            log.warn("MFS Security: Token missing");
            throw new InvalidTokenException("Token is missing");
        }

        Long userId = TokenUtil.validateToken(token);
        if (userId == null) {
            log.error("MFS Security: Invalid token");
            throw new InvalidTokenException("Invalid token");
        }

        userService.getById(userId);
        log.info("MFS Security: Token validated for userId={}", userId);
    }
}
