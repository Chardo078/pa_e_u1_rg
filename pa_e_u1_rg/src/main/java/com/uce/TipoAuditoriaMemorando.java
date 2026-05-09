@ApplicationScoped
@Priority(2)
public class TipoAuditoriaMemorando implements TipoAuditoria {

    @Override
    public String ejecutar(String mensaje) {
        System.out.println("Auditoria Memorando: " + mensaje);
        return "Auditoria Memorando: " + mensaje;
    }

}
