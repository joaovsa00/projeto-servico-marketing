import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String mensagem = "";
        ServicoMarketing servicoMarketing = null;
        var scanner = new Scanner(System.in);
        boolean opBool= false;

        while (true){
            if (!opBool) {
                System.out.println("Digite a mensagem que deseja enviar:");
                mensagem = scanner.nextLine();
            }
            System.out.println("Para qual serviço você deseja enviar a mensagem?");
            System.out.println("1 - SMS");
            System.out.println("2 - E-Mail");
            System.out.println("3 - Redes Sociais");
            System.out.println("4 - WhatsApp");
            System.out.println("0 - Sair");
            var option = scanner.nextInt();
            switch (option){
                case 0 -> System.exit(0);
                case 1 -> {
                    servicoMarketing = new SMS(mensagem);
                    System.out.println(servicoMarketing.enviarMensagem());
                }
                case 2 ->{
                    servicoMarketing = new Email(mensagem);
                    System.out.println(servicoMarketing.enviarMensagem());
                }
                case 3 ->{
                    servicoMarketing = new RedesSociais(mensagem);
                    System.out.println(servicoMarketing.enviarMensagem());
                }
                case 4 ->{
                    servicoMarketing = new WhatsApp(mensagem);
                    System.out.println(servicoMarketing.enviarMensagem());
                }
                default -> {
                    System.out.println("Opção inválida");
                    opBool = true;
                    continue;
                }
            }
            System.out.println("Deseja enviar a mesma mensagem para outra plataforma? S = Sim / Qualquer tecla = Não");
            String op = scanner.next();
            scanner.nextLine();

            opBool = op.equalsIgnoreCase("S");

        }
    }
}
