package universidad;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class SistemaUniversidad {
    public static List<String> listCodigoEst = new ArrayList<>();
    public static List<String> listNombreEst = new ArrayList<>();
    public static List<Integer> listEdadEst = new ArrayList<>();
    public static List<String> listProgramaAcadEst = new ArrayList<>();
    public static List<Integer> listNumeroAsignaturasEst = new ArrayList<>();

    public static List<Double> listNotasEst = new ArrayList<>();
    public static List<String> listIdAsignaturaEst = new ArrayList<>();
    public static List<String> listCodigoNotaEst = new ArrayList<>();
    private static double NOTA_APROBACION = 3.0;

    //Datos de prueba
    //static {
    //    listCodigoEst.addAll(Arrays.asList("EST-101", "EST-102", "EST-103", "EST-104", "EST-105"));
    //    listNombreEst.addAll(Arrays.asList("Valentina Rojas", "Mateo Morales", "Camila Vargas", "Daniel Herrera", "Sofia Mendoza"));
    //    listEdadEst.addAll(Arrays.asList(19, 21, 20, 22, 18));
    //    listProgramaAcadEst.addAll(Arrays.asList("Ingenieria de Sistemas", "Administracion de Empresas", "Contaduria Publica", "Ingenieria Industrial", "Diseno Grafico"));
    //    listNumeroAsignaturasEst.addAll(Arrays.asList(3, 2, 3, 2, 3));

    //    listCodigoNotaEst.addAll(Arrays.asList("EST-101", "EST-102", "EST-103", "EST-104", "EST-105"));
    //    listIdAsignaturaEst.addAll(Arrays.asList("MAT-101", "ADM-202", "CON-105", "IND-301", "DIS-110"));
    //    listNotasEst.addAll(Arrays.asList(4.2, 2.5, 3.8, 2.1, 4.7));
    // }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // MENU
        int opcion;
        do {
            System.out.println("======== MENU ========");
            System.out.print("1. Registrar Estudiante" + "\n" +
                    "2. Consultar estudiantes" + "\n" +
                    "3. Registrar Calificaciones" + "\n" +
                    "4. Promedio academico" + "\n" +
                    "5. Consultar estudiantes aprobados y reprobados" + "\n" +
                    "6. Consultar estudiante por codigo" + "\n" +
                    "7. Estadisticas generales" + "\n");
            System.out.print("Ingrese una opcion:");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.println("========== Registrar estudiante ========== ");
                    registroEstudiante();
                    System.out.print("Presione Enter para continuar...");
                    sc.nextLine();
                    sc.nextLine();
                    break;
                case 2:
                    System.out.println("========== Consultar todos los estudiantes =========");
                    consultarEstudiantes();
                    System.out.print("Presione Enter para continuar...");
                    sc.nextLine();
                    sc.nextLine();
                    break;
                case 3:
                    System.out.println("========== Registro de calificaciones ==========");
                    registrarCalificaciones();
                    System.out.print("Presione Enter para continuar...");
                    sc.nextLine();
                    sc.nextLine();
                    break;
                case 4:
                    System.out.println("======= Consultar promedio por estudiante ========");
                    promedioPorEstudiante();
                    System.out.print("Presione Enter para continuar...");
                    sc.nextLine();
                    sc.nextLine();
                    break;
                case 5:
                    System.out.println("======= Consultar estudiantes aprobados y reprobados =====");
                    consultarAprobadosReprobados();
                    System.out.print("Presione Enter para continuar...");
                    sc.nextLine();
                    sc.nextLine();
                    break;
                case 6:
                    System.out.println("========== Consultar estudiantes por codigo ========");
                    consultarEstudiantePorCodigo();
                    System.out.print("Presione Enter para continuar...");
                    sc.nextLine();
                    sc.nextLine();
                    break;
                case 7:
                    System.out.println("========== Estadisticas generales ========");
                    estadisticasGenerales();
                    System.out.print("Presione Enter para continuar...");
                    sc.nextLine();
                    sc.nextLine();
                    break;

                case 8:
                    System.out.println(" ");
                    break;
                default:
                    System.out.println("Opcion invalida");
                    break;
            }
        } while (opcion != 8);
        System.out.println("PROGRAMA FINALIZADO.. ¡HASTA LUEGO!");
    }

    // OPC 1
    static void registroEstudiante() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite el codigo del estudiante: ");
        String codigoEst = sc.nextLine();
        boolean existeEst = false;

        for (String codigo : listCodigoEst) {
            if (codigo.equals(codigoEst)) {
                existeEst = true;
                break;
            }
        }

        if (existeEst) {
            System.out.println("El codigo ya existe");
            return;
        } else {
            listCodigoEst.add(codigoEst);
            System.out.println("Se registro correctamente el codigo");
        }

        String nombre;
        do {
            System.out.print("Ingrese el nombre completo: ");
            nombre = sc.nextLine();
        } while (nombre.isBlank());
        listNombreEst.add(nombre);

        int edad;
        do {
            System.out.print("Ingrese la edad: ");
            edad = sc.nextInt();
        } while (edad <= 0);
        listEdadEst.add(edad);
        sc.nextLine();

        String nombrePrograma;
        do {
            System.out.print("Ingrese el nombre del programa: ");
            nombrePrograma = sc.nextLine();
        } while (nombrePrograma.isBlank());
        listProgramaAcadEst.add(nombrePrograma);

        int numeroAsignaturas;
        do {
            System.out.print("Ingrese el numero de asignaturas: ");
            numeroAsignaturas = sc.nextInt();
        } while (numeroAsignaturas <= 0);
        listNumeroAsignaturasEst.add(numeroAsignaturas);


        System.out.println("============== DATOS REGISTRADOS DEL ESTUDIANTE ==============" + "\n" +
                "Codigo: " + codigoEst + "\n" +
                "Nombre: " + nombre + "\n" +
                "Edad: " + edad + "\n" +
                "Nombre del Programa: " + nombrePrograma + "\n" +
                "Numero de Asignaturas: " + numeroAsignaturas + "\n" +
                "Se registro el estudiante con  exito");
    }

    // opc 2
    static void consultarEstudiantes() {

        System.out.println("Listar estudiantes registrados ");
        for (int i = 0; i < listCodigoEst.size(); i++) {
            System.out.println("Codigo: " + listCodigoEst.get(i) + "\n" +
                    "Nombre: " + listNombreEst.get(i) + "\n" +
                    "Edad: " + listEdadEst.get(i) + "\n" +
                    "Nombre del Programa: " + listProgramaAcadEst.get(i) + "\n" +
                    "Numero de Asignaturas: " + listNumeroAsignaturasEst.get(i) + "\n");
        }
    }

    //opc 3
    static void registrarCalificaciones() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el codigo del estudiante: ");
        String codigoEst = sc.nextLine();

        int posicionEstudiante = -1;

        for (int i = 0; i < listCodigoEst.size(); i++) {
            if (listCodigoEst.get(i).equals(codigoEst)) {
                posicionEstudiante = i;
                break;
            }
        }

        if (posicionEstudiante == -1) {
            System.out.println("El estudiante no existe");
            return;
        }

        int cantidadAsignaturas = listNumeroAsignaturasEst.get(posicionEstudiante);
        System.out.println("Estudiante encontrado: " + listNombreEst.get(posicionEstudiante));
        System.out.println("Debe registrar " + cantidadAsignaturas + " asignaturas.\n");

        for (int i = 0; i < cantidadAsignaturas; i++) {
            System.out.println("Asignatura #" + (i + 1));

            System.out.print("Ingrese el ID de la asignatura: ");
            String idAsignatura = sc.nextLine();

            double nota;
            do {
                System.out.print("Ingrese la nota (0 - 5): ");
                nota = sc.nextDouble();

                if (nota < 0 || nota > 5) {
                    System.out.println("Nota inválida");
                }

            } while (nota < 0 || nota > 5);

            sc.nextLine();

            listCodigoNotaEst.add(codigoEst);
            listIdAsignaturaEst.add(idAsignatura);
            listNotasEst.add(nota);
        }

        System.out.println("\n===== CALIFICACIONES REGISTRADAS =====");

        for (int i = 0; i < listCodigoNotaEst.size(); i++) {

            if (listCodigoNotaEst.get(i).equals(codigoEst)) {

                System.out.println(
                        "Codigo: " + listCodigoNotaEst.get(i)
                                + " | Asignatura: " + listIdAsignaturaEst.get(i)
                                + " | Nota: " + listNotasEst.get(i));
            }
        }
    }

    // opc 4
    private static void promedioPorEstudiante() {
        System.out.println("PROMEDIO ACADEMICO");
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el codigo del estudiante: ");
        String codigoEst = sc.nextLine();

        int posicion = buscarPosicionEstudiante(codigoEst);

        if (posicion == -1) {
            System.out.println("El estudiante no existe.");
            return;
        }

        int cantidadNotas = contarNotas(codigoEst);
        if (cantidadNotas == 0) {
            System.out.println("El estudiante aun no tiene calificaciones.");
            return;
        }

        double promedio = calcularPromedio(codigoEst);
        System.out.println("Codigo: " + codigoEst);
        System.out.println("Nombre: " + listNombreEst.get(posicion));
        System.out.println("Cantidad de notas registradas: " + cantidadNotas);
        double promedioRedondeado = Math.round(promedio * 10.0) / 10.0;
        System.out.println("Promedio academico: " + promedioRedondeado);
    }

    // OPCION 5: ESTUDIANTES APROBADOS Y REPROBADOS
    private static void consultarAprobadosReprobados() {
        System.out.println(" APROBADOS Y REPROBADOS ");
        System.out.println("1. Consultar estudiantes aprobados");
        System.out.println("2. Consultar estudiantes reprobados");

        Scanner sc = new Scanner(System.in);
        System.out.print("Seleccione una opcion: ");
        int opcion = sc.nextInt();


        if (opcion != 1 && opcion != 2) {
            System.out.println("Opcion invalida.");
            return;
        }

        boolean encontrado = false;

        for (int i = 0; i < listCodigoEst.size(); i++) {
            String codigo = listCodigoEst.get(i);

            if (contarNotas(codigo) == 0) {
                continue;
            }

            double promedio = calcularPromedio(codigo);
            boolean aprobado = promedio >= NOTA_APROBACION;

            if ((opcion == 1 && aprobado) || (opcion == 2 && !aprobado)) {
                if (!encontrado) {
                    switch (opcion) {
                        case 1:
                            System.out.println(" ESTUDIANTES APROBADOS ");
                            break;
                        case 2:
                            System.out.println(" ESTUDIANTES REPROBADOS ");
                            break;
                    }
                }

                encontrado = true;
                System.out.println("Codigo: " + codigo);
                System.out.println("Nombre: " + listNombreEst.get(i));
                System.out.printf(java.util.Locale.US, "Promedio: %.1f%n%n", promedio);
            }
        }

        if (!encontrado) {
            System.out.println("No hay estudiantes clasificados en esta lista con notas registradas.");
        }
    }
    
    //opc 6
    private static void consultarEstudiantePorCodigo() {
        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el codigo del estudiante: ");
        String codigoEst = sc.nextLine();

        int posicionEstudiante = -1;

        for (int i = 0; i < listCodigoEst.size(); i++) {
            if (listCodigoEst.get(i).equals(codigoEst)) {
                posicionEstudiante = i;
                break;
            }
        }

        if (posicionEstudiante == -1) {
            System.out.println("El estudiante no existe");
        } else {
            System.out.println("\n===== INFORMACION DEL ESTUDIANTE =====");
            System.out.println("Codigo del estudiante: " + listCodigoEst.get(posicionEstudiante));
            System.out.println("Nombre completo: " + listNombreEst.get(posicionEstudiante));
            System.out.println("Edad: " + listEdadEst.get(posicionEstudiante));
            System.out.println("Programa academico: " + listProgramaAcadEst.get(posicionEstudiante));
            System.out.println("Numero de asignaturas: " + listNumeroAsignaturasEst.get(posicionEstudiante));
        }
    }
    private static double calcularPromedio(String codigoEst) {
        double suma = 0;
        int contador = 0;

        for (int i = 0; i < listCodigoNotaEst.size(); i++) {
            if (listCodigoNotaEst.get(i).equals(codigoEst)) {
                suma += listNotasEst.get(i);
                contador++;
            }
        }

        if (contador == 0) {
            return 0.0;
        }
        return suma / contador;
    }
    // opc 7
    private static void estadisticasGenerales() {
        if (listCodigoEst.isEmpty()) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        // 1. Promedio general del grupo
        double sumaPromedios = 0;
        for (int i = 0; i < listCodigoEst.size(); i++) {
            sumaPromedios += calcularPromedio(listCodigoEst.get(i));
        }
        double promedioGeneral = sumaPromedios / listCodigoEst.size();

        // 2. Estudiante con mayor promedio y 3. Estudiante con menor promedio
        int posMayor = 0;
        int posMenor = 0;
        double mayorPromedio = calcularPromedio(listCodigoEst.get(0));
        double menorPromedio = mayorPromedio;

        for (int i = 1; i < listCodigoEst.size(); i++) {
            double promActual = calcularPromedio(listCodigoEst.get(i));
            if (promActual > mayorPromedio) {
                mayorPromedio = promActual;
                posMayor = i;
            }
            if (promActual < menorPromedio) {
                menorPromedio = promActual;
                posMenor = i;
            }
        }

        // 4. Total de estudiantes registrados
        int totalEstudiantes = listCodigoEst.size();

        // Mostrar toda la informacion junta
        System.out.println("\n===== RESUMEN DE ESTADISTICAS GENERALES =====");
        System.out.println("Total de estudiantes registrados: " + totalEstudiantes);
        System.out.println("Promedio general del grupo: " + String.format(java.util.Locale.US, "%.1f", promedioGeneral));

        System.out.println("\n--- Estudiante con MAYOR promedio ---");
        System.out.println("Codigo: " + listCodigoEst.get(posMayor));
        System.out.println("Nombre: " + listNombreEst.get(posMayor));
        System.out.println("Edad: " + listEdadEst.get(posMayor));
        System.out.println("Programa academico: " + listProgramaAcadEst.get(posMayor));
        System.out.println("Numero de asignaturas: " + listNumeroAsignaturasEst.get(posMayor));
        System.out.println("Promedio: " + String.format(java.util.Locale.US, "%.1f", mayorPromedio));

        System.out.println("\n--- Estudiante con MENOR promedio ---");
        System.out.println("Codigo: " + listCodigoEst.get(posMenor));
        System.out.println("Nombre: " + listNombreEst.get(posMenor));
        System.out.println("Edad: " + listEdadEst.get(posMenor));
        System.out.println("Programa academico: " + listProgramaAcadEst.get(posMenor));
        System.out.println("Numero de asignaturas: " + listNumeroAsignaturasEst.get(posMenor));
        System.out.println("Promedio: " + String.format(java.util.Locale.US, "%.1f", menorPromedio));
        System.out.println("=============================================\n");
    }

    private static int buscarPosicionEstudiante(String codigoEst) {
        for (int i = 0; i < listCodigoEst.size(); i++) {
            if (listCodigoEst.get(i).trim().equalsIgnoreCase(codigoEst.trim())) {
                return i;
            }
        }
        return -1;
    }

    private static int contarNotas(String codigoEst) {
        int contador = 0;
        for (int i = 0; i < listCodigoNotaEst.size(); i++) {
            if (listCodigoNotaEst.get(i).trim().equalsIgnoreCase(codigoEst.trim())) {
                contador++;
            }
        }
        return contador;
    }

}


