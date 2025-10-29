package repository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import db.Conexion;
import model.Bicicleta;

public class BicicletaRepository {
    public void InsertarBicicleta(Bicicleta bicicleta) {
        String sql = "INSERT INTO bicicletas (nombre, modelo, tipo, precio, cantidad) VALUES (?, ?, ?, ?, ?)";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);

            preparedStatement.setString(1, bicicleta.getNombre());
            preparedStatement.setInt(2, bicicleta.getModelo());
            preparedStatement.setString(3, bicicleta.getTipo());
            preparedStatement.setDouble(4, bicicleta.getPrecio());
            preparedStatement.setInt(5, bicicleta.getCantidad());

            preparedStatement.execute();

            System.out.println("Bicicleta insertada correctamente.");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    /**
     * Obtiene todos las bicicletas registradas en la base de datos.
     * 
     * @return lista de objetos bicicleta
     */

    public static List<Bicicleta> listarBicicletas() {
        List<Bicicleta> bicicletas = new ArrayList<>();
        String sql = "SELECT * FROM bicicletas";

        try (Connection connection = Conexion.getConnection()) {
            Statement statement = connection.createStatement();
            ResultSet resultSet = statement.executeQuery(sql);

            while (resultSet.next()) {
                bicicletas.add(new Bicicleta(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getInt("modelo"),
                        resultSet.getString("tipo"),
                        resultSet.getDouble("precio"),
                        resultSet.getInt("cantidad")));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return bicicletas;
    }

    public Bicicleta buscarBicicletaPorNombre(String nombreBuscar) {
        Bicicleta bicicleta = null;
        String sql = "SELECT * FROM bicicletas WHERE nombre = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nombreBuscar);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                bicicleta = new Bicicleta(
                        resultSet.getInt("id"),
                        resultSet.getString("nombre"),
                        resultSet.getInt("modelo"),
                        resultSet.getString("tipo"),
                        resultSet.getDouble("precio"),
                        resultSet.getInt("cantidad"));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return bicicleta;
    }

    public static void eliminarBicicleta(int id) {
        String sql = "DELETE FROM bicicletas WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, id);

            int resultSet = preparedStatement.executeUpdate();

            if (resultSet > 0) {
                System.out.println("Bicicleta eliminada correctamente.");
            } else {
                System.out.println("No se encontró la bicicleta con el ID ingresado.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void actualizarBicicleta(int id, String nombreNuevo, int modeloNuevo, String tipoNuevo,
            double precioNuevo, int cantidadNueva) {
        String sql = "UPDATE bicicletas SET nombre = ?, modelo = ?, tipo = ?, precio = ?, cantidad = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, nombreNuevo);
            preparedStatement.setInt(2, modeloNuevo);
            preparedStatement.setString(3, tipoNuevo);
            preparedStatement.setDouble(4, precioNuevo);
            preparedStatement.setInt(5, cantidadNueva);
            preparedStatement.setInt(6, id);

            int resultSet = preparedStatement.executeUpdate();

            if (resultSet > 0) {
                System.out.println("Bicicleta actualizada correctamente.");
            } else {
                System.out.println("No se encontró la bicicleta con el ID ingresado.");
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static void comprarBicicleta(int id, int cantidadComprada) {
        String sqlSelect = "SELECT cantidad FROM bicicletas WHERE id = ?";
        String sqlUpdate = "UPDATE bicicletas SET cantidad = ? WHERE id = ?";

        try (Connection connection = Conexion.getConnection()) {

            PreparedStatement preparedStatementSelect = connection.prepareStatement(sqlSelect);
            preparedStatementSelect.setInt(1, id);
            ResultSet resultSet = preparedStatementSelect.executeQuery();

            if (resultSet.next()) {
                int cantidadAct = resultSet.getInt("cantidad");

                if (cantidadAct >= cantidadComprada) {

                    int nuevaCantidad = cantidadAct - cantidadComprada;

                    PreparedStatement preparedStatementUpdate = connection.prepareStatement(sqlUpdate);
                    preparedStatementUpdate.setInt(1, nuevaCantidad);
                    preparedStatementUpdate.setInt(2, id);
                    preparedStatementUpdate.executeUpdate();

                    System.out.println("Compra realizada con éxito.");
                } else {
                    System.out.println("Cantidad insuficiente. Solo hay: " + cantidadAct);
                }
            } else {
                System.out.println("No se encontró ninguna bicicleta con ese ID.");
            }

        } catch (Exception exception) {
            exception.printStackTrace();
        }
    }
}