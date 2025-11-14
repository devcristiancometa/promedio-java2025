//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        // Definir un vector para almacenar las notas de 5 estudiantes
        double[] notas = new double[5];

        // Ingresar las notas de los 5 estudiantes
        for (int i = 0; i < notas.length; i++) {
            System.out.print("Ingrese la nota del estudiante " + (i + 1) + ": ");
            notas[i] = Double.parseDouble(System.console().readLine());
        }

        // Calcular el promedio del grupo
        double suma = 0;
        for (double nota : notas) {
            suma += nota;
        }
        double promedio = suma / notas.length;
        System.out.println("El promedio del grupo es: " + promedio);
        // Contar cuántos estudiantes aprobaron y cuántos reprobaron
        int aprobados = 0;
        int reprobados = 0;
        for (double nota : notas) {
            if (nota >= 60) {
                aprobados++;
            } else {
                reprobados++;
            }
        }
        System.out.println("Número de estudiantes aprobados: " + aprobados);
        System.out.println("Número de estudiantes reprobados: " + reprobados);
    }
}