import java.util.List;

public class ControladorContenido {
    protected RepositorioContenido repositorio;

    public ControladorContenido(RepositorioContenido repositorio) {
        this.repositorio = repositorio;
    }

    public void crearContenido(Usuario u, Contenido c) {
        repositorio.agregar(c);
        u.crearContenido(c);
    }

    public void editarContenido(Usuario u, Contenido c) {
        u.editarContenido(c);
    }

    public void eliminarContenido(Usuario u, Contenido c) {
        if (u.rol == 1) repositorio.eliminar(c);
        else System.out.println("Permiso denegado: solo administradores pueden eliminar.");
    }

    public List<Contenido> buscar(String palabra) {
        return repositorio.buscar(palabra);
    }

    public void publicarContenido(Contenido c) {
        c.publicar();
    }
}
