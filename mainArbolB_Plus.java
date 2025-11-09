package semana10;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.IOException;

public class mainArbolB_Plus {

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in));
        ArbolB_Plus arbol = new ArbolB_Plus(4); // puedes cambiar el orden según necesites
        int opcion = 0;

        do {
            System.out.println("\n========== MENÚ ÁRBOL B+ ==========");
            System.out.println("1. Insertar clave");
            System.out.println("2. Buscar clave");
            System.out.println("3. Eliminar clave");
            System.out.println("4. Recorrer por rango");
            System.out.println("5. Mostrar árbol completo");
            System.out.println("6. Salir");
            System.out.print("Seleccione una opción: ");

            try {
                opcion = Integer.parseInt(in.readLine());
                System.out.println();

                switch (opcion) {
                    case 1:
                        System.out.print("Ingrese la clave a insertar: ");
                        int claveInsertar = Integer.parseInt(in.readLine());
                        arbol.Insetar(claveInsertar);
                        System.out.println(" Clave " + claveInsertar + " insertada correctamente.");
                        break;

                    case 2:
                        System.out.print("Ingrese la clave a buscar: ");
                        int claveBuscar = Integer.parseInt(in.readLine());
                        boolean encontrada = arbol.buscar(claveBuscar);
                        if (encontrada) {
                            System.out.println(" Clave " + claveBuscar + " encontrada en el árbol.");
                        } else {
                            System.out.println(" Clave " + claveBuscar + " no se encuentra en el árbol.");
                        }
                        break;

                    case 3:
                        System.out.print("Ingrese la clave a eliminar: ");
                        int claveEliminar = Integer.parseInt(in.readLine());
                        arbol.eliminar(claveEliminar);
                        break;

                    case 4:
                        System.out.print("Ingrese la clave inicial del recorrido: ");
                        int claveInicio = Integer.parseInt(in.readLine());
                        System.out.print("Ingrese la cantidad de elementos a mostrar: ");
                        int n = Integer.parseInt(in.readLine());
                        arbol.recorrer(claveInicio, n);
                        break;

                    case 5:
                        System.out.println(" Estructura actual del árbol B+:");
                        arbol.imprimirArbol();
                        break;

                    case 6:
                        System.out.println(" Saliendo del programa...");
                        break;

                    default:
                        System.out.println(" Opción inválida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println(" Error: debe ingresar un número válido.");
            }

        } while (opcion != 6);
    }
}
