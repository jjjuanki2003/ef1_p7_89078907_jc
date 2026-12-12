package ec.edu.ec.eva_p7_8922_ec.infraestructure.interceptor;

import java.time.LocalDateTime;

import ec.edu.ec.eva_p7_8922_ec.domain.model.Auditoria;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Interceptor
@MedirTiempo
public class MedirTiempoInterceptor {

    @AroundInvoke
    public Object medirTiempo(InvocationContext context) throws Exception {

        long inicio = System.currentTimeMillis();
        Object result = context.proceed();
        long fin = System.currentTimeMillis();
        System.out.println("Tiempo de ejecución: " + (fin-inicio) +"ms");

        Auditoria auditoria = new Auditoria();

        auditoria.setNombreMetodo(context.getMethod().getName());
        auditoria.setFechaEjecucion(LocalDateTime.now());
        auditoria.setTiempoEjecucion(fin-inicio);

        return result;
    }
}
