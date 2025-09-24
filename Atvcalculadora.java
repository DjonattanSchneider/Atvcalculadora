import java.util.Scanner;

public class Atvcalculadora {
 public static void main(String [] args){
Scanner scanner = new Scanner (System.in);
System.out.println("Digite qual sera a operacao:");
System.out.println("1= adição");
System.out.println("2= subtração");
System.out.println("3= multiplicação");
System.out.println("4= divisão");
int operacao = scanner.nextInt();

System.out.println("Digite o primeiro numero:");
double num1= scanner.nextDouble();
System.out.println("Digite o segundo numero:");
double num2= scanner.nextDouble();
scanner.close();

      if (operacao == 1){
        System.out.println("Resultado:" + (num1+num2));
    }

      if (operacao == 2){
        System.out.println("Resultado:" +(num1-num2));
    }

      if (operacao == 3){
        System.out.println("Resultado:" +(num1*num2));
    }

      if (operacao == 4){
        System.out.println("Resultado:" +(num1/num2));
    }
      if ((operacao<1) || (operacao>4)){
        System.out.println("deu erro na soma dos valores, escolha outro numero");
    }
 }
}