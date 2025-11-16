import modelo.Cliente;
import dao.ClienteDAO;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        ClienteDAO dao = new ClienteDAO();

        // Crear clientes
        Cliente c1 = new Cliente(0, "Nicolas", "Sarmiento", "3227318508", "nico@gmail.com");
        Cliente c2 = new Cliente(0, "Ana", "Gomez", "3112223333", "ana@gmail.com");
        dao.insertarCliente(c1);
        dao.insertarCliente(c2);

        // Leer clientes
        List<Cliente> clientes = dao.listarClientes();
        System.out.println("Clientes actuales:");
        clientes.forEach(System.out::println);

        // Actualizar cliente
        Cliente cActualizado = new Cliente(1, "Carlos", "Perez", "3001112222", "carlos@gmail.com");
        dao.actualizarCliente(cActualizado);

        // Leer de nuevo
        System.out.println("\nClientes después de la actualización:");
        dao.listarClientes().forEach(System.out::println);

        // Eliminar cliente
        dao.eliminarCliente(2);

        // Leer final
        System.out.println("\nClientes finales:");
        dao.listarClientes().forEach(System.out::println);
    }
}
