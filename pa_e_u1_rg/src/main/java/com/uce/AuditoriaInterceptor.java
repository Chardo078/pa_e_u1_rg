
@Auditoria
@Interceptor

public class AuditoriaInterceptor {


    @AroundInvoke
    public Object auditar(InvocationContext context) throws Exception {
        System.out.println("Auditoria: " + context.getMethod().getName());
        return context.proceed();
    }

}
