// Esquema
//Cuando se envia una solicitud del jsp lo envia al servlet
//el serlet llama a la controladora de la logica
//la controladora de la logica llama a la controladora de la persistencia
//la controladora de la persistencia llama a jpa
//jpa hace las acciones en la base de datos

package logica;
import java.util.List;
import persistencia.controladoraPersistencia;

public class controladora {
    controladoraPersistencia controlPersis = new controladoraPersistencia();
    
    public void crearUsuario(claseUsuario usu) {
        controlPersis.crearUsuario(usu);
    }
    
    public List<claseUsuario> traerUsuarios() {
        return controlPersis.traerUsuarios();
    }
    
    public void borrarUsuario(int id_eliminar) {
        controlPersis.borrarUsuario(id_eliminar);
    }
    
    public void editarUsuario(claseUsuario usu) {
        controlPersis.editarUsuario(usu);
    }
    
    public claseUsuario traerUsuario(int id_editar) {
        return controlPersis.traerUsuario(id_editar);
    }
}