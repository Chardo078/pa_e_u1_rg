@ApplicationScoped
@Priority(3)
public class TipoAuditoriaMail implements TipoAuditoria {

    @Override
    public String ejecutar(String mensaje) {
        System.out.println("Auditoria Mail: " + mensaje);
        return "Auditoria Mail: " + mensaje;
    }

}
