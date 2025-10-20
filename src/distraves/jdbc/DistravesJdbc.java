package distraves.jdbc;

import distraves.jdbc.dao.EmpleadoDAO;
import distraves.jdbc.model.Empleado;
import java.util.List;

public class DistravesJdbc {

    public static void main(String[] args) {
        EmpleadoDAO empleadoDAO = new EmpleadoDAO();

        // Crear un nuevo empleado (sin ID manual)
        Empleado nuevo = new Empleado("Ana Gómez", "Analista", 4200.00);

        // Insertar empleado
        empleadoDAO.insertar(nuevo);

        // Listar empleados en formato tabla
        List<Empleado> lista = empleadoDAO.listar();

        System.out.println("\n📋 LISTA DE EMPLEADOS:");
        System.out.println("---------------------------------------------");
        System.out.printf("%-5s %-20s %-15s %-10s%n", "ID", "Nombre", "Cargo", "Salario");
        System.out.println("---------------------------------------------");

        for (Empleado e : lista) {
            System.out.printf("%-5d %-20s %-15s %-10.2f%n", 
                    e.getId(), e.getNombre(), e.getCargo(), e.getSalario());
        }

        System.out.println("---------------------------------------------");
    }
}
