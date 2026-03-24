// Nome:Joào Pedro Bastos Neves
// Matrícula: 1261948367
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        double salario;

        System.out.print("Digite o salário atual: ");
        salario = entrada.nextDouble();

        System.out.println("Novo salário após o ajuste de 7%: " + (salario * 1.07));

        entrada.close();
    }
}