package udla.jcomina.UI;

import udla.jcomina.Servicio.SistemaReparto;
import udla.jcomina.model.*;

import java.util.List;
import java.util.Scanner;

public class main {

    private static Scanner scanner = new Scanner(System.in);
    private static SistemaReparto sistemaReparto = new SistemaReparto();

    public static void main(String[] args) {

        int opcion;

        do {
            menu();
            opcion = leerEntero("Seleccione una opción: ");
            scanner.nextLine();

            try {
                switch (opcion) {
                    case 1:
                        registrarCliente();
                        break;
                    case 2:
                        listarClientes();
                        editarCliente();
                        break;
                    case 3:
                        eliminarCliente();
                        break;
                    case 4:
                        registrarRepartidor();
                        break;
                    case 5:
                        listarRepartidores();
                        editarRepartidor();
                        break;
                    case 6:
                        eliminarRepartidor();
                        break;
                    case 7:
                        listarClientes();
                        crearPedido();
                        break;
                    case 8:
                        listarPedidosPendientes();
                        asignarPedido();
                        break;
                    case 9:
                        marcarComoEntregado();
                        break;
                    case 10:
                        eliminarPedido();
                        break;
                    case 11:
                        listarClientes();
                        break;
                    case 12:
                        listarRepartidores();
                        break;
                    case 13:
                        listarPedidosPendientes();
                        break;
                    case 14:
                        listarTodosPedidos();
                        break;
                    case 0:
                        System.out.println("Salir");
                        break;
                    default:
                        System.out.println("Opcion Invalida");
                }
            } catch (Exception e) {
                System.out.println(e.getMessage());
            }

        } while (opcion != 0);
    }

    private static void menu() {
        System.out.println("\n=========== SISTEMA DE REPARTO ===========");
        System.out.println("1. Registrar Cliente");
        System.out.println("2. Editar Cliente");
        System.out.println("3. Eliminar Cliente");
        System.out.println("4. Registrar Repartidor");
        System.out.println("5. Editar Repartidor");
        System.out.println("6. Eliminar Repartidor");
        System.out.println("7. Crear Pedido");
        System.out.println("8. Asignar Pedido");
        System.out.println("9. Marcar Pedido como Entregado");
        System.out.println("10. Eliminar Pedido");
        System.out.println("11. Listar Clientes");
        System.out.println("12. Listar Repartidores");
        System.out.println("13. Listar Pedidos Pendientes");
        System.out.println("14. Lista de todos los Pedidos");
        System.out.println("0. Salir");
    }

    private static void registrarCliente() throws Exception {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();
        int cedula = leerEntero("Cedula: ");
        scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Direccion: ");
        String direccion = scanner.nextLine();
        System.out.print("Sector (NORTE/SUR/CENTRO): ");
        Zona zona = Zona.valueOf(scanner.nextLine().toUpperCase());

        Cliente cliente = new Cliente(nombre, telefono, cedula, email, direccion, zona);
        sistemaReparto.registrarClientes(cliente);
        System.out.println("Cliente registrado");
    }

    private static void editarCliente() throws Exception {
        int id = leerEntero("ID Cliente: ");
        scanner.nextLine();

        Cliente cliente = sistemaReparto.buscarCliente(id);
        if (cliente == null) {
            System.out.println("Cliente no encontrado.");
            return;
        }

        int opcion;
        do {
            System.out.println("\n--- Editar Cliente ---");
            System.out.println(cliente);
            System.out.println("1. Nombre");
            System.out.println("2. Teléfono");
            System.out.println("3. Cédula");
            System.out.println("4. Email");
            System.out.println("5. Dirección");
            System.out.println("6. Zona (NORTE/SUR/CENTRO)");
            System.out.println("0. Guardar y salir");

            opcion = leerEntero("¿Qué desea cambiar?: ");
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nuevo nombre: ");
                    cliente.setNombre(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Nuevo teléfono: ");
                    cliente.setTelefono(scanner.nextLine());
                    break;
                case 3:
                    int nuevaCedula = leerEntero("Nueva cédula: ");
                    scanner.nextLine();
                    cliente.setCedula(nuevaCedula);
                    break;
                case 4:
                    System.out.print("Nuevo email: ");
                    cliente.setEmail(scanner.nextLine());
                    break;
                case 5:
                    System.out.print("Nueva dirección: ");
                    cliente.setDireccion(scanner.nextLine());
                    break;
                case 6:
                    System.out.print("Nueva zona (NORTE/SUR/CENTRO): ");
                    cliente.setSectordondevive(Zona.valueOf(scanner.nextLine().toUpperCase()));
                    break;
                case 0:
                    // Guardar y salir
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sistemaReparto.editarCliente(cliente);
        System.out.println("Cliente actualizado.");
    }


    private static void eliminarCliente() throws Exception {
        int id = leerEntero("ID Cliente: ");
        scanner.nextLine();
        sistemaReparto.eliminarCliente(id);
        System.out.println("Cliente eliminado");
    }

    private static void registrarRepartidor() throws Exception {
        System.out.print("Nombre: ");
        String nombre = scanner.nextLine();
        System.out.print("Telefono: ");
        String telefono = scanner.nextLine();
        int cedula = leerEntero("Cedula: ");
        scanner.nextLine();
        System.out.print("Zona (NORTE/SUR/CENTRO): ");
        Zona zona = Zona.valueOf(scanner.nextLine().toUpperCase());
        System.out.print("Vehiculo (MOTO/AUTOMOVIL/BICICLETA): ");
        TipoVehiculo vehiculo = TipoVehiculo.valueOf(scanner.nextLine().toUpperCase());

        Repartidor r = new Repartidor(nombre, telefono, cedula, zona, vehiculo, estadoRepartidor.DISPONIBLE);
        sistemaReparto.registrarRepartidores(r);
        System.out.println("Repartidor registrado");
    }

    private static void editarRepartidor() throws Exception {
        int id = leerEntero("ID Repartidor: ");
        scanner.nextLine();

        Repartidor r = sistemaReparto.buscarRepartidor(id);
        if (r == null) {
            System.out.println("Repartidor no encontrado.");
            return;
        }

        int opcion;
        do {
            System.out.println("\n--- Editar Repartidor ---");
            System.out.println(r);
            System.out.println("1. Nombre");
            System.out.println("2. Teléfono");
            System.out.println("3. Cédula");
            System.out.println("4. Zona (NORTE/SUR/CENTRO)");
            System.out.println("5. Vehículo (MOTO/AUTOMOVIL/BICICLETA)");
            System.out.println("6. Estado (DISPONIBLE/OCUPADO)");
            System.out.println("0. Guardar y salir");

            opcion = leerEntero("¿Qué desea cambiar?: ");
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.print("Nuevo nombre: ");
                    r.setNombre(scanner.nextLine());
                    break;
                case 2:
                    System.out.print("Nuevo teléfono: ");
                    r.setTelefono(scanner.nextLine());
                    break;
                case 3:
                    int nuevaCedula = leerEntero("Nueva cédula: ");
                    scanner.nextLine();
                    r.setCedula(nuevaCedula);
                    break;
                case 4:
                    System.out.print("Nueva zona (NORTE/SUR/CENTRO): ");
                    r.setLugar(Zona.valueOf(scanner.nextLine().toUpperCase()));
                    break;
                case 5:
                    System.out.print("Nuevo vehículo (MOTO/AUTOMOVIL/BICICLETA): ");
                    r.setVehiculo(TipoVehiculo.valueOf(scanner.nextLine().toUpperCase()));
                    break;
                case 6:
                    System.out.print("Nuevo estado (DISPONIBLE/OCUPADO): ");
                    r.setEstado(estadoRepartidor.valueOf(scanner.nextLine().toUpperCase()));
                    break;
                case 0:
                    // Guardar y salir
                    break;
                default:
                    System.out.println("Opción inválida.");
            }

        } while (opcion != 0);

        sistemaReparto.editarRepartidor(r);
        System.out.println("Repartidor actualizado.");
    }


    private static void eliminarRepartidor() throws Exception {
        int id = leerEntero("ID Repartidor: ");
        scanner.nextLine();
        sistemaReparto.eliminarRepartidor(id);
        System.out.println("Repartidor eliminado");
    }

    private static void crearPedido() throws Exception {
        int idCliente = leerEntero("ID Cliente: ");
        scanner.nextLine();
        Cliente cliente = sistemaReparto.buscarCliente(idCliente);

        System.out.print("Direccion entrega: ");
        String direccion = scanner.nextLine();

        System.out.print("Descripcion del pedido: ");
        String descripcion = scanner.nextLine();

        System.out.print("Prioridad (ALTA/MEDIA/BAJA): ");
        prioridad p = prioridad.valueOf(scanner.nextLine().toUpperCase());

        Pedido pedido = new Pedido(direccion, descripcion, estadoPedido.PENDIENTE, p, cliente, null); // NUEVO
        sistemaReparto.crearPedido(pedido);
        System.out.println("Pedido creado");
    }


    private static void asignarPedido() throws Exception {
        int id = leerEntero("ID Pedido: ");
        scanner.nextLine();
        sistemaReparto.asignarPedido(id);
        System.out.println("Pedido asignado");
    }

    private static void marcarComoEntregado() throws Exception {
        int id = leerEntero("ID Pedido: ");
        scanner.nextLine();
        sistemaReparto.marcarcomoEntregado(id);
        System.out.println("Pedido entregado");
    }

    private static void eliminarPedido() throws Exception {
        int id = leerEntero("ID Pedido: ");
        scanner.nextLine();
        sistemaReparto.eliminarPedido(id);
        System.out.println("Pedido eliminado");
    }

    private static void listarClientes() {
        sistemaReparto.listarClientes().forEach(System.out::println);
    }

    private static void listarRepartidores() {
        sistemaReparto.listarRepartidores().forEach(System.out::println);
    }

    private static void listarPedidosPendientes() {
        sistemaReparto.listarPedidosPendientes().forEach(System.out::println);
    }

    private static void listarTodosPedidos() {
        sistemaReparto.listarTodosPedidos().forEach(System.out::println);
    }

    private static int leerEntero(String msg) {
        System.out.print(msg);
        while (!scanner.hasNextInt()) {
            scanner.next();
            System.out.print("Ingrese un número válido: ");
        }
        return scanner.nextInt();
    }
}
