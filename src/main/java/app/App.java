package app;

public class App {
    public static void main(String[] args) {
        System.out.println("Hola, este es el proyecto base con código defectuoso.");

        // Ejemplo de código defectuoso intencional
        int a = 5;
        int b = 0;
        System.out.println("Resultado: " + (a / b)); // Esto generará una excepción
    }
}
