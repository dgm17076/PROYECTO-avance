public class Main {

    public static String leerCadena() {
        StringBuilder sb = new StringBuilder();
        try {
            int c;
            while ((c = System.in.read()) != -1) {
                if (c == '\n') break;
                if (c != '\r') sb.append((char) c);
            }
        } catch (Exception e) {}
        return sb.toString();
    }

    public static int leerEntero() {
        try {
            return Integer.parseInt(leerCadena());
        } catch (Exception e) {
            return -1;
        }
    }

    public static void main(String[] args) {

        Pila<String> pilaUrgentes = new Pila<>();
        Cola<String> colaProgramadas = new Cola<>();
        ListaLigada<String> listaDepartamentos = new ListaLigada<>();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Agregar tarea urgente (Pila)");
            System.out.println("2. Agregar tarea programada (Cola)");
            System.out.println("3. Agregar tarea por departamento (Lista)");
            System.out.println("4. Ver tareas urgentes");
            System.out.println("5. Ver tareas programadas");
            System.out.println("6. Ver tareas por departamento");
            System.out.println("7. Eliminar tarea por valor en Lista");
            System.out.println("8. Ver todas las tareas");
            System.out.println("9. Salir");
            System.out.print("Opción: ");

            int op = leerEntero();

            switch (op) {

                case 1:
                    System.out.print("Tarea urgente: ");
                    pilaUrgentes.push(leerCadena());
                    break;

                case 2:
                    System.out.print("Tarea programada: ");
                    colaProgramadas.enqueue(leerCadena());
                    break;

                case 3:
                    System.out.print("Tarea por departamento: ");
                    listaDepartamentos.insert(leerCadena());
                    break;

                case 4:
                    System.out.println("\n--- TAREAS URGENTES (PILA) ---");
                    pilaUrgentes.print();
                    break;

                case 5:
                    System.out.println("\n--- TAREAS PROGRAMADAS (COLA) ---");
                    colaProgramadas.print();
                    break;

                case 6:
                    System.out.println("\n--- TAREAS POR DEPARTAMENTO (LISTA) ---");
                    listaDepartamentos.print();
                    break;

                case 7:
                    System.out.print("Tarea a eliminar: ");
                    String del = leerCadena();
                    boolean elim = listaDepartamentos.delete(del);
                    System.out.println(elim ? "Eliminada." : "No encontrada.");
                    break;

                case 8:
                    System.out.println("\n===== TODAS LAS TAREAS =====");
                    System.out.println("\n(URGENTES)");
                    pilaUrgentes.print();
                    System.out.println("\n(PROGRAMADAS)");
                    colaProgramadas.print();
                    System.out.println("\n(POR DEPARTAMENTO)");
                    listaDepartamentos.print();
                    break;

                case 9:
                    return;

                default:
                    System.out.println("Opción inválida.");
            }
        }
    }
}