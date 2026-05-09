
@ApplicationScoped
public class RegistrarService {

@Auditoria
    public void registrar(Usuario usuario, Evento evento) {

System.out.println("Usuario registrado: " + usuario.getNombre()); 
System.out.println("Evento registrado: " + evento.getNombre()); 

}}
