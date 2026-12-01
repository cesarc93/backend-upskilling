package com.upskilling.w01.grademanager;

import java.util.Scanner;

public class GradeManagerCli {

    private final GradeManagerService service;

    public GradeManagerCli(GradeManagerService service) {
        this.service = service;
    }

    public static void main(String[] args) {
        try (Scanner scanner = new Scanner(System.in)) {
            int capacity = readPositiveInt(scanner, "Ingresa la capacidad maxima de estudiantes: ");
            GradeManagerService service = new GradeManagerService(capacity);
            new GradeManagerCli(service).run(scanner);
        }
    }

    public void run(Scanner scanner) {
        boolean running = true;

        while (running) {
            printMenu();
            String option = scanner.nextLine().trim();

            try {
                switch (option) {
                    case "1" -> handleAddGrade(scanner);
                    case "2" -> System.out.printf("Promedio general: %.2f%n", service.calculateAverage());
                    case "3" -> System.out.printf("Calificacion maxima: %.2f%n", service.findMax());
                    case "4" -> System.out.printf("Calificacion minima: %.2f%n", service.findMin());
                    case "5" -> handleCountPassed(scanner);
                    case "6" -> handleShowDistribution();
                    case "0" -> {
                        running = false;
                        System.out.println("Saliendo de Student Grade Manager...");
                    }
                    default -> System.out.println("Opcion no valida. Intenta de nuevo.");
                }
            } catch (IllegalArgumentException | IllegalStateException ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }
    }

    private void handleAddGrade(Scanner scanner) {
        System.out.print("Nombre del estudiante: ");
        String name = scanner.nextLine();
        double grade = readDouble(scanner, "Calificacion (0 - 10): ");
        service.addGrade(name, grade);
        System.out.println("Calificacion registrada correctamente (" + service.size() + " en total).");
    }

    private void handleCountPassed(Scanner scanner) {
        double notaminima = readDouble(scanner, "Nota minima aprobatoria (6): ");
        int passed = service.countPassed(notaminima);
        System.out.println("Aprobados: " + passed + " de " + service.size());
    }

    private void handleShowDistribution() {
        int[] distribution = service.gradeDistribution();
        System.out.println("--- Distribucion de Calificaciones ---");
        System.out.println("A (9.0 - 10.0):   " + distribution[0]);
        System.out.println("B (8.0 - 8.9):  " + distribution[1]);
        System.out.println("C (7.0 - 7.9):  " + distribution[2]);
        System.out.println("D (6.0 - 6.9):  " + distribution[3]);
        System.out.println("F (< 6.0):       " + distribution[4]);
    }

    private void printMenu() {
        System.out.println("\n=== STUDENT GRADE MANAGER ===");
        System.out.println("1. Registrar calificacion");
        System.out.println("2. Ver promedio");
        System.out.println("3. Ver calificacion maxima");
        System.out.println("4. Ver calificacion minima");
        System.out.println("5. Contar aprobados");
        System.out.println("6. Ver distribucion por letras");
        System.out.println("0. Salir");
        System.out.print("Elige una opcion: ");
    }

    private static int readPositiveInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                int value = Integer.parseInt(input);
                if (value > 0) {
                    return value;
                }
                System.out.println("Debe ser un numero entero mayor que 0.");
            } catch (NumberFormatException ex) {
                System.out.println("Entrada invalida. Ingresa un numero entero.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException ex) {
                System.out.println("Entrada invalida. Ingresa un numero valido (ej. 8.5).");
            }
        }
    }
}