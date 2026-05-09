@ApplicationScoped
@Priority(1)
public class TipoAuditoriaSMS implements TipoAuditoria {

    @Override
    public String ejecutar(String mensaje) {
        System.out.println("Auditoria SMS: " + mensaje);
        return "Auditoria SMS: " + mensaje;
    }

}
