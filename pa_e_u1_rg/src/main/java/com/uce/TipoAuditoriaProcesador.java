@ApplicationScoped
public class TipoAuditoriaProcesador {
 
    @Inject 
    private Instance <TipoAuditoria> tipoAuditoriaInstance;

    public String auditar (String mensaje) {

        for (TipoAuditoria tipoAuditoria : tipoAuditoriaInstance) {
            tipoAuditoria.ejecutar(mensaje);
        }
        return "Auditoria procesada: " + mensaje;   
     
        
    }


}
