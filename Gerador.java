import java.util.Scanner;

public class Gerador {

    public static void main(String []args)  {

        Scanner sc = new Scanner(System.in);
            
        String Caracter = "1234567890QWERTYUIOPASDFGHJKLZXCVBNMqwertyuiopasdfghjklzxcvbnm";
        String GeradoSenha = "";
        
        System.out.println("Digite a quantidade de caracteres que vc quer em sua senha: ");
        int numGerado = sc.nextInt();
        
        for(int i = 0; i < numGerado; i++) {
            int processo = (int) (Math.random() * Caracter.length());
            char PegarNum = Caracter.charAt(processo);
            GeradoSenha = PegarNum + GeradoSenha;

        }
        
        System.out.println(GeradoSenha);

        sc.close();
    }
}