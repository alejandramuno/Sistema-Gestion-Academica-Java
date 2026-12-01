/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template

}
 */




package sistemagestionacademica;

import java.util.Scanner;

public class SistemaGestionAcademica {

    static Scanner entrada = new Scanner(System.in);

    static final int MAX_ESTUDIANTES = 50;
    static final int MAX_ASIGNATURAS = 10;
    static final double NOTA_APROBACION = 3.0;

    // Arreglos de estudiantes
    static String[] codigos = new String[MAX_ESTUDIANTES];
    static String[] nombres = new String[MAX_ESTUDIANTES];
    static int[] edades = new int[MAX_ESTUDIANTES];
    static String[] programas = new String[MAX_ESTUDIANTES];
    static int[] cantidadAsignaturas = new int[MAX_ESTUDIANTES];

    // Arreglos para asignaturas y calificaciones
    static String[][] asignaturas =
            new String[MAX_ESTUDIANTES][MAX_ASIGNATURAS];

    static double[][] notas =
            new double[MAX_ESTUDIANTES][MAX_ASIGNATURAS];

    static boolean[] notasRegistradas =
            new boolean[MAX_ESTUDIANTES];

    static int totalEstudiantes = 0;

    public static void main(String[] args) {

        int opcion;

        do {

            mostrarMenu();
            opcion = leerEntero("Seleccione una opcion: ");

            switch (opcion) {

                case 1:
                    registrarEstudiante();
                    break;

                case 2:
                    consultarEstudiantes();
                    break;

                case 3:
                    registrarCalificaciones();
                    break;

                case 4:
                    calcularPromedioAcademico();
                    break;

                case 5:
                    mostrarAprobadosReprobados();
                    break;

                case 6:
                    buscarEstudiante();
                    break;

                case 7:
                    mostrarEstadisticas();
                    break;

                case 8:
                    System.out.println("\nGracias por utilizar el sistema.");
                    break;

                default:
                    System.out.println("\nOpcion no valida.");
                    break;
            }

        } while (opcion != 8);

        entrada.close();
    }

    // MENU PRINCIPAL
    public static void mostrarMenu() {

        System.out.println("\n======================================");
        System.out.println("       SISTEMA DE GESTION ACADEMICA");
        System.out.println("======================================");
        System.out.println("1. Registrar estudiante");
        System.out.println("2. Consultar estudiantes");
        System.out.println("3. Registrar calificaciones");
        System.out.println("4. Calcular promedio academico");
        System.out.println("5. Mostrar aprobados y reprobados");
        System.out.println("6. Buscar estudiante");
        System.out.println("7. Mostrar estadisticas del grupo");
        System.out.println("8. Salir");
        System.out.println("======================================");
    }

    // OPCION 1: REGISTRAR ESTUDIANTE
    public static void registrarEstudiante() {

        System.out.println("\n--- REGISTRO DE ESTUDIANTE ---");

        if (totalEstudiantes >= MAX_ESTUDIANTES) {
            System.out.println("No hay espacio para mas estudiantes.");
            return;
        }

        String codigo;

        do {

            codigo = leerTexto("Ingrese el codigo del estudiante: ");

            if (buscarIndice(codigo) != -1) {
                System.out.println("Ese codigo ya se encuentra registrado.");
            }

        } while (buscarIndice(codigo) != -1);

        codigos[totalEstudiantes] = codigo;

        nombres[totalEstudiantes] =
                leerTexto("Ingrese el nombre completo: ");

        edades[totalEstudiantes] =
                leerEnteroPositivo("Ingrese la edad: ");

        programas[totalEstudiantes] =
                leerTexto("Ingrese el programa academico: ");

        cantidadAsignaturas[totalEstudiantes] =
                leerEnteroRango(
                        "Ingrese la cantidad de asignaturas (1-10): ",
                        1,
                        MAX_ASIGNATURAS
                );

        totalEstudiantes++;

        System.out.println("\nEstudiante registrado correctamente.");
    }

    // OPCION 2: CONSULTAR TODOS LOS ESTUDIANTES
    public static void consultarEstudiantes() {

        System.out.println("\n--- LISTADO DE ESTUDIANTES ---");

        if (totalEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        for (int i = 0; i < totalEstudiantes; i++) {

            mostrarInformacionEstudiante(i);
        }
    }

    // OPCION 3: REGISTRAR CALIFICACIONES
    public static void registrarCalificaciones() {

        System.out.println("\n--- REGISTRO DE CALIFICACIONES ---");

        if (totalEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        String codigo = leerTexto("Ingrese el codigo del estudiante: ");

        int indice = buscarIndice(codigo);

        if (indice == -1) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        System.out.println("\nEstudiante: " + nombres[indice]);

        if (notasRegistradas[indice]) {
            System.out.println("Este estudiante ya tiene notas registradas.");
            System.out.println("Se actualizaran las calificaciones anteriores.");
        }

        for (int i = 0; i < cantidadAsignaturas[indice]; i++) {

            System.out.println("\nAsignatura " + (i + 1));

            asignaturas[indice][i] =
                    leerTexto("Nombre de la asignatura: ");

            notas[indice][i] =
                    leerNota("Ingrese la nota (0.0 a 5.0): ");
        }

        notasRegistradas[indice] = true;

        System.out.println("\nCalificaciones registradas correctamente.");
    }

    // OPCION 4: CALCULAR PROMEDIO
    public static void calcularPromedioAcademico() {

        System.out.println("\n--- CALCULO DEL PROMEDIO ACADEMICO ---");

        if (totalEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        String codigo = leerTexto("Ingrese el codigo del estudiante: ");

        int indice = buscarIndice(codigo);

        if (indice == -1) {
            System.out.println("Estudiante no encontrado.");
            return;
        }

        if (!notasRegistradas[indice]) {
            System.out.println("El estudiante aun no tiene calificaciones.");
            return;
        }

        double promedio = calcularPromedio(indice);
        double notaMayor = obtenerNotaMayor(indice);
        double notaMenor = obtenerNotaMenor(indice);

        System.out.println("\nEstudiante: " + nombres[indice]);
        System.out.println("Promedio academico: " + promedio);
        System.out.println("Nota mas alta: " + notaMayor);
        System.out.println("Nota mas baja: " + notaMenor);

        if (promedio >= NOTA_APROBACION) {
            System.out.println("Resultado: APROBADO");
        } else {
            System.out.println("Resultado: REPROBADO");
        }
    }

    // OPCION 5: MOSTRAR APROBADOS Y REPROBADOS
    public static void mostrarAprobadosReprobados() {

        System.out.println("\n--- APROBADOS Y REPROBADOS ---");

        if (totalEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        boolean hayResultados = false;

        System.out.println("\nESTUDIANTES APROBADOS:");

        for (int i = 0; i < totalEstudiantes; i++) {

            if (notasRegistradas[i]) {

                double promedio = calcularPromedio(i);

                if (promedio >= NOTA_APROBACION) {

                    System.out.println(
                            codigos[i] + " - " + nombres[i]
                            + " - Promedio: " + promedio
                    );

                    hayResultados = true;
                }
            }
        }

        System.out.println("\nESTUDIANTES REPROBADOS:");

        for (int i = 0; i < totalEstudiantes; i++) {

            if (notasRegistradas[i]) {

                double promedio = calcularPromedio(i);

                if (promedio < NOTA_APROBACION) {

                    System.out.println(
                            codigos[i] + " - " + nombres[i]
                            + " - Promedio: " + promedio
                    );

                    hayResultados = true;
                }
            }
        }

        if (!hayResultados) {
            System.out.println("No hay estudiantes con calificaciones registradas.");
        }
    }

    // OPCION 6: BUSCAR ESTUDIANTE
    public static void buscarEstudiante() {

        System.out.println("\n--- BUSQUEDA DE ESTUDIANTE ---");

        if (totalEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        String codigo = leerTexto("Ingrese el codigo del estudiante: ");

        int indice = buscarIndice(codigo);

        if (indice == -1) {

            System.out.println("Estudiante no encontrado.");

        } else {

            mostrarInformacionEstudiante(indice);
        }
    }

    // OPCION 7: ESTADISTICAS DEL GRUPO
    public static void mostrarEstadisticas() {

        System.out.println("\n--- ESTADISTICAS DEL GRUPO ---");

        if (totalEstudiantes == 0) {
            System.out.println("No hay estudiantes registrados.");
            return;
        }

        System.out.println("Total de estudiantes: " + totalEstudiantes);

        int estudiantesConNotas = 0;
        double sumaPromedios = 0;

        int indiceMayor = -1;
        int indiceMenor = -1;

        for (int i = 0; i < totalEstudiantes; i++) {

            if (notasRegistradas[i]) {

                double promedio = calcularPromedio(i);

                sumaPromedios += promedio;
                estudiantesConNotas++;

                if (indiceMayor == -1
                        || promedio > calcularPromedio(indiceMayor)) {

                    indiceMayor = i;
                }

                if (indiceMenor == -1
                        || promedio < calcularPromedio(indiceMenor)) {

                    indiceMenor = i;
                }
            }
        }

        if (estudiantesConNotas == 0) {

            System.out.println("Todavia no hay calificaciones registradas.");
            return;
        }

        double promedioGrupo = sumaPromedios / estudiantesConNotas;

        System.out.println("Estudiantes con notas: " + estudiantesConNotas);
        System.out.println("Promedio general del grupo: " + promedioGrupo);

        System.out.println("\nESTUDIANTE CON MAYOR PROMEDIO:");
        System.out.println("Nombre: " + nombres[indiceMayor]);
        System.out.println("Promedio: " + calcularPromedio(indiceMayor));

        System.out.println("\nESTUDIANTE CON MENOR PROMEDIO:");
        System.out.println("Nombre: " + nombres[indiceMenor]);
        System.out.println("Promedio: " + calcularPromedio(indiceMenor));
    }

    // MOSTRAR INFORMACION DE UN ESTUDIANTE
    public static void mostrarInformacionEstudiante(int indice) {

        System.out.println("\n--------------------------------------");
        System.out.println("Codigo: " + codigos[indice]);
        System.out.println("Nombre: " + nombres[indice]);
        System.out.println("Edad: " + edades[indice]);
        System.out.println("Programa academico: " + programas[indice]);
        System.out.println("Cantidad de asignaturas: "
                + cantidadAsignaturas[indice]);

        if (notasRegistradas[indice]) {

            System.out.println("\nCALIFICACIONES:");

            for (int i = 0; i < cantidadAsignaturas[indice]; i++) {

                System.out.println(
                        asignaturas[indice][i]
                        + ": " + notas[indice][i]
                );
            }

            System.out.println("Promedio: " + calcularPromedio(indice));

        } else {

            System.out.println("Calificaciones: No registradas");
        }

        System.out.println("--------------------------------------");
    }

    // BUSCAR ESTUDIANTE POR CODIGO
    public static int buscarIndice(String codigo) {

        for (int i = 0; i < totalEstudiantes; i++) {

            if (codigos[i].equalsIgnoreCase(codigo)) {
                return i;
            }
        }

        return -1;
    }

    // CALCULAR PROMEDIO
    public static double calcularPromedio(int indice) {

        double suma = 0;

        for (int i = 0; i < cantidadAsignaturas[indice]; i++) {

            suma += notas[indice][i];
        }

        return suma / cantidadAsignaturas[indice];
    }

    // OBTENER NOTA MAYOR
    public static double obtenerNotaMayor(int indice) {

        double mayor = notas[indice][0];

        for (int i = 1; i < cantidadAsignaturas[indice]; i++) {

            if (notas[indice][i] > mayor) {
                mayor = notas[indice][i];
            }
        }

        return mayor;
    }

    // OBTENER NOTA MENOR
    public static double obtenerNotaMenor(int indice) {

        double menor = notas[indice][0];

        for (int i = 1; i < cantidadAsignaturas[indice]; i++) {

            if (notas[indice][i] < menor) {
                menor = notas[indice][i];
            }
        }

        return menor;
    }

    // LEER TEXTO
    public static String leerTexto(String mensaje) {

        String texto;

        do {

            System.out.print(mensaje);
            texto = entrada.nextLine().trim();

            if (texto.isEmpty()) {
                System.out.println("El campo no puede estar vacio.");
            }

        } while (texto.isEmpty());

        return texto;
    }

    // LEER ENTERO
    public static int leerEntero(String mensaje) {

        int numero;

        while (true) {

            System.out.print(mensaje);

            try {

                numero = Integer.parseInt(entrada.nextLine());
                return numero;

            } catch (NumberFormatException e) {

                System.out.println("Debe ingresar un numero entero.");
            }
        }
    }

    // LEER EDAD
    public static int leerEnteroPositivo(String mensaje) {

        int numero;

        do {

            numero = leerEntero(mensaje);

            if (numero <= 0) {
                System.out.println("La edad debe ser mayor que cero.");
            }

        } while (numero <= 0);

        return numero;
    }

    // LEER NUMERO EN UN RANGO
    public static int leerEnteroRango(
            String mensaje, int minimo, int maximo) {

        int numero;

        do {

            numero = leerEntero(mensaje);

            if (numero < minimo || numero > maximo) {

                System.out.println(
                        "Ingrese un valor entre "
                        + minimo + " y " + maximo + "."
                );
            }

        } while (numero < minimo || numero > maximo);

        return numero;
    }

    // LEER NOTA ENTRE 0.0 Y 5.0
    public static double leerNota(String mensaje) {

        double nota;

        while (true) {

            System.out.print(mensaje);

            try {

                nota = Double.parseDouble(
                        entrada.nextLine().replace(",", ".")
                );

                if (nota >= 0.0 && nota <= 5.0) {
                    return nota;
                }

                System.out.println("La nota debe estar entre 0.0 y 5.0.");

            } catch (NumberFormatException e) {

                System.out.println("Ingrese una nota numerica valida.");
            }
        }
    }

}
