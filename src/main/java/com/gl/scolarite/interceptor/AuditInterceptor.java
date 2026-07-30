package com.gl.scolarite.interceptor;

import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

import java.io.Serializable;
import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.logging.Level;
import java.util.logging.Logger;

@Audited
@Interceptor
public class AuditInterceptor implements Serializable {

    private static final Logger LOGGER = Logger.getLogger(AuditInterceptor.class.getName());

    @AroundInvoke
    public Object auditer(InvocationContext ctx) throws Exception {
        String methode = ctx.getMethod().getName();
        LocalDateTime debut = LocalDateTime.now();

        LOGGER.log(Level.INFO, "[AUDIT] Début de {0} | paramètres = {1} | date/heure = {2}",
                new Object[]{methode, Arrays.toString(ctx.getParameters()), debut});

        long debutMs = System.currentTimeMillis();
        try {
            Object resultat = ctx.proceed();
            long duree = System.currentTimeMillis() - debutMs;
            LOGGER.log(Level.INFO, "[AUDIT] Succès de {0} | durée = {1} ms | résultat = {2}",
                    new Object[]{methode, duree, resultat});
            return resultat;
        } catch (Exception e) {
            long duree = System.currentTimeMillis() - debutMs;
            LOGGER.log(Level.INFO, "[AUDIT] Échec de {0} | durée = {1} ms | exception = {2} : {3}",
                    new Object[]{methode, duree, e.getClass().getName(), e.getMessage()});
            throw e;
        }
    }
}
