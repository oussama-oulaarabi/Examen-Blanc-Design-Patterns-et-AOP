package com.enset.drawing.aspect;

import com.enset.drawing.annotation.SecuredByRole;
import com.enset.drawing.auth.UserSession;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {
    private static final Logger log = LoggerFactory.getLogger(SecurityAspect.class);

    @Around("@annotation(com.enset.drawing.annotation.SecuredByRole)")
    public Object checkSecurity(ProceedingJoinPoint pjp) throws Throwable {
        MethodSignature signature = (MethodSignature) pjp.getSignature();
        SecuredByRole annotation = signature.getMethod().getAnnotation(SecuredByRole.class);
        String[] requiredRoles = annotation.roles();

        UserSession session = UserSession.getInstance();
        if (!session.isAuthenticated()) {
            throw new SecurityException("Acces refuse: authentification requise");
        }

        for (String role : requiredRoles) {
            if (session.hasRole(role)) {
                log.info("Acces autorise pour {} avec le role {}", session.getCurrentUser().getUsername(), role);
                return pjp.proceed();
            }
        }

        throw new SecurityException("Acces refuse: aucun des roles " + String.join(", ", requiredRoles)
                + " n'est attribue a " + session.getCurrentUser().getUsername());
    }
}
