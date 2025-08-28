import java.util.Scanner;

public class Algoritmo42 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // Declaração de variáveis
        double anguloGraus, anguloRadianos;
        
        // Solicita e lê o ângulo em graus
        System.out.print("Digite um angulo em graus: ");
        anguloGraus = scanner.nextDouble();
        
        // Converte graus para radianos
        // A fórmula é: radianos = graus * PI / 180
        anguloRadianos = Math.toRadians(anguloGraus);
        
        // Calcula e imprime os valores
        System.out.println("\nSeno: " + Math.sin(anguloRadianos));
        System.out.println("Cosseno: " + Math.cos(anguloRadianos));
        System.out.println("Tangente: " + Math.tan(anguloRadianos));
        System.out.println("Cossecante: " + (1 / Math.sin(anguloRadianos)));
        System.out.println("Secante: " + (1 / Math.cos(anguloRadianos)));
        System.out.println("Cotangente: " + (1 / Math.tan(anguloRadianos)));
        
        scanner.close();
    }
}