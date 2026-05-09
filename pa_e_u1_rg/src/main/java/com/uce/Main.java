import package java.com.uce;


@QuarkusMain
public class Main {

    public static void main(String... args) {

        Quarkus.run(App.class, args);

    }
@ApplicationScoped

public static class App implements QuarkusApplication{

    @Inject
    private TipoAuditoriaProcesador tipoAuditoriaProcesador;
    @Inkect
    private RegistrarService registrarService;


    @Override

    public int run(String... args) {
        
        
        Evento ev1 = new Evento("C")
        this.registrarService.registrar(new Usuario("Juan"), ev1);
        this.tipoAuditoriaProcesador.auditar("Evento registrado: " + ev1.getNombre());

        Evento ev2 = new Evento("N")
        this.registrarService.registrar(new Usuario("María"), ev2);
        this.tipoAuditoriaProcesador.auditar("Evento registrado: " + ev2.getNombre());

        return 0;
    }

}}
