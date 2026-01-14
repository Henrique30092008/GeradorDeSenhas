import java.util.Scanner;

public class Gerador {

    public static void main(String []args)  {

        Scanner sc = new Scanner(System.in);
            
        String caracter = "1234567890QWERTYUIOPASDFGHJKLZXCVBNMqwertyuiopasdfghjklzxcvbnm";
        String geradosenha = "";
        
        System.out.println("Digite a quantidade de caracteres que vc quer em sua senha: ");
        int numgerado = sc.nextInt();
        
        for(int i = 0; i < numgerado; i++) {
            int processo = (int) (Math.random() * caracter.length());
            char pegarNum = caracter.charAt(processo);
            geradosenha = pegarNum + geradosenha;

        }
        
        System.out.println(geradosenha);

        sc.close();
    }
}