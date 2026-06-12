import java.util.Scanner;

public class RomanoParaInt {
    public static int AlgarismoRomanoParaInteiro(String s) {
        int resultado = 0;
        for(int i = 0; i < s.length(); i++){
            int atual = romano(s.charAt(i));
            if(i < s.length() -1){
                int prox =  romano(s.charAt(i+1));

                if(atual < prox){
                    resultado -= atual;
                } else {
                    resultado += atual;
                }
            } else {
                resultado += atual;
            }
        }
        return resultado;
    }

    private static int romano(char c){
        switch (c) {
            case 'I': return 1;
            case 'V': return 5;
            case 'X': return 10;
            case 'L': return 50;
            case 'C': return 100;
            case 'D': return 500;
            case 'M': return 1000;
            default:
                throw new IllegalArgumentException("Algarismo invalido: " + c);
        }
    }

    public static void main(String[] args) {
        // Passando argumento.
        if (args.length > 0) {
            String algarismos = String.join("", args);
            int valor = AlgarismoRomanoParaInteiro(algarismos);
            System.out.println(algarismos + " = " + valor);
            return;
        }
        // Por pipe | ou interação com usuário.
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe o algarismo: ");
        String algarismos = sc.nextLine();

        int valor = AlgarismoRomanoParaInteiro(algarismos);
        System.out.println(algarismos + " = " + valor);
    }
}