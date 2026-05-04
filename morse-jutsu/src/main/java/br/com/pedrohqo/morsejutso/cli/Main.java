package br.com.pedrohqo.morsejutso.cli;

import br.com.pedrohqo.morsejutso.domain.JutsuSign;
import br.com.pedrohqo.morsejutso.service.JutsuDecoderService;
import br.com.pedrohqo.morsejutso.service.JutsuEncoderService;
import br.com.pedrohqo.morsejutso.service.JutsuPlayserService;
import br.com.pedrohqo.morsejutso.service.SecretScrollService;

import java.util.Arrays;
import java.util.Queue;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        Scanner scan = new Scanner(System.in);

        JutsuEncoderService enconder = new JutsuEncoderService();
        JutsuDecoderService decoder = new JutsuDecoderService();
        SecretScrollService scrollService = new SecretScrollService();
        JutsuPlayserService player = new JutsuPlayserService();

        int opcao = -1;

        System.out.println("¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨");
        System.out.println("\uD83D\uDC38 BEM-VINDO AO MORSE JUTSU \uD83D\uDC38");
        System.out.println("¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨¨");

        while (opcao != 0){
            System.out.println("\nEscolha seu Jutsu: ");
            System.out.println("1 - Codificar Mensagem (Texto - Morse com Som)");
            System.out.println("2 - Decodificar Pergaminho (Morse -> Texto)");
            System.out.println("3 - Pergaminho Inverso (Texto Invertido -> Morse)");
            System.out.println("0 - Sair da Vila");
            System.out.print("Entre com sua escolha: ");

            opcao = scan.nextInt();
            scan.nextLine();

            try{
                switch (opcao){
                    case 1:
                        System.out.println("Digite a mensagem para codificar: ");
                        String texto = scan.nextLine();
                        Queue<JutsuSign> fila = enconder.encode(texto);
                        player.play(fila);
                        break;

                    case 2:
                        System.out.println("Digite o código Morse (separe as letras por espaço): ");
                        String morse = scan.nextLine();
                        System.out.println("A mensagem secreta é: " + decoder.decode(morse));
                        break;

                    case 3:
                        System.out.println("Digite a mensagem para o pergaminho inverso: ");
                        String textoInvertido = scan.nextLine();
                        String invertido = scrollService.reverseMessage(textoInvertido);
                        System.out.println("Texto invertido: " + invertido);
                        Queue<JutsuSign> filaInversa = enconder.encode(invertido);
                        player.play(filaInversa);
                        break;

                    case 0:
                        System.out.println("Saindo... Que a Vontade do Fogo esteja com você!");
                        break;
                    default:
                        System.out.println("Opção inválida, tente novamente");
                }
            }catch(InterruptedException e){
                System.out.println("O jutsu foi interrompido!");
            }
        }
        scan.close();
    }
}
