import java.util.Scanner;

import model.Bicicleta;
import repository.BicicletaRepository;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BicicletaRepository bicicletaRepository = new BicicletaRepository();

        int opcion = 0;
        do {
            System.out.println("Seleccione una opcion:");
            System.out.println("1. Insertar una bicicleta nueva");
            System.out.println("2. Consultar lista de bicicletas");
            System.out.println("3. Consultar bicicleta");
            System.out.println("4. Eliminar bicicleta");
            System.out.println("5. Actualizar bicicleta");
            System.out.println("6. Comprar bicicleta");
            System.out.println("7. Salir");
            System.out.print("Opcion: ");
            opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {
                case 1:
                    System.out.println("Ingrese el nombre de la bicicleta:");
                    String nombre = scanner.nextLine();

                    System.out.println("Ingrese el modelo de la bicicleta:");
                    int modelo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Ingrese el tipo de la bicicleta:");
                    String tipo = scanner.nextLine();

                    System.out.println("Ingrese el precio de la bicicleta:");
                    double precio = scanner.nextDouble();

                    System.out.println("Ingrese la cantidad de bicicletas:");
                    int cantidad = scanner.nextInt();

                    Bicicleta bicicleta = new Bicicleta(nombre, modelo, tipo, precio, cantidad);
                    bicicletaRepository.InsertarBicicleta(bicicleta);
                    break;

                case 2:
                    System.out.println("Lista de bicicletas:");
                    for (Bicicleta bici : BicicletaRepository.listarBicicletas()) {
                        System.out.println("Id: " + bici.getId() +
                                ", Nombre: " + bici.getNombre() +
                                ", Modelo: " + bici.getModelo() +
                                ", Tipo: " + bici.getTipo() +
                                ", Precio: " + bici.getPrecio() +
                                ", Cantidad: " + bici.getCantidad());
                    }
                    break;

                case 3:
                    System.out.println("Ingrese el nombre de la bicicleta que desea consultar:");
                    String nombreBuscar = scanner.nextLine();
                    Bicicleta bicicletaEncontrada = bicicletaRepository.buscarBicicletaPorNombre(nombreBuscar);

                    if (bicicletaEncontrada != null) {
                        System.out.println("Bicicleta encontrada:");
                        System.out.println("Id: " + bicicletaEncontrada.getId() +
                                ", Nombre: " + bicicletaEncontrada.getNombre() +
                                ", Modelo: " + bicicletaEncontrada.getModelo() +
                                ", Tipo: " + bicicletaEncontrada.getTipo() +
                                ", Precio: " + bicicletaEncontrada.getPrecio() +
                                ", Cantidad: " + bicicletaEncontrada.getCantidad());
                    } else {
                        System.out.println("Bicicleta no encontrada.");
                    }
                    break;

                case 4:
                    System.out.println("Ingrese el ID de la bicicleta que desea eliminar:");
                    int eliminarId = scanner.nextInt();
                    BicicletaRepository.eliminarBicicleta(eliminarId);
                    break;

                case 5:
                    System.out.println("Ingrese el ID de la bicicleta que desea actualizar:");
                    int actualizarId = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Ingrese el nuevo nombre:");
                    String nombreNuevo = scanner.nextLine();

                    System.out.println("Ingrese el nuevo modelo:");
                    int modeloNuevo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Ingrese el nuevo tipo:");
                    String tipoNuevo = scanner.nextLine();

                    System.out.println("Ingrese el nuevo precio:");
                    double precioNuevo = scanner.nextDouble();

                    System.out.println("Ingrese la nueva cantidad:");
                    int cantidadNueva = scanner.nextInt();

                    BicicletaRepository.actualizarBicicleta(actualizarId, nombreNuevo, modeloNuevo, tipoNuevo,
                            precioNuevo, cantidadNueva);
                    break;

                case 6:
                    System.out.println("Ingrese el ID de la bicicleta que desea comprar:");
                    int idCompra = scanner.nextInt();

                    System.out.println("Ingrese la cantidad que desea comprar:");
                    int cantidadCompra = scanner.nextInt();

                    BicicletaRepository.comprarBicicleta(idCompra, cantidadCompra);
                    break;
                case 7:
                    System.out.println("Saliendo del sistema...");
                    break;

                default:
                    System.out.println("Opcion no valida.");
            }

            System.out.println("----------------------");
        } while (opcion != 7);

        scanner.close();
    }
}
