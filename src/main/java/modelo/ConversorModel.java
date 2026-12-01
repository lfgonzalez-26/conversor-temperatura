package modelo;

public class ConversorModel {
    public static double convertir(double temp, String opcion) {
        switch (opcion) {
            case "F" -> {
                return (temp * (9.0/ 5.0)) + 32;
            }
            case "C" -> {
                return (temp - 32) * (5.0 / 9.0);
            }
            default -> {
                System.out.println("Opción inválida.");
                return 0;
            }
        }
    }
}
