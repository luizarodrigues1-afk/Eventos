import java.util.Scanner;

public class Eventos {

    public static void exibirEvento(String nome, String data, int inicio, int duracao, int totalParticipantes) {
        System.out.printf("| Nome: %s%n", nome);
        System.out.printf("| Data: %s%n", data);

        int horasInicio = inicio / 100;
        int minutosInicio = inicio - horasInicio * 100;
        System.out.printf("| Hora de início: %d:%d%n", horasInicio, minutosInicio);

        int horasDuracao = duracao / 60;
        int minutosDuracao = duracao % 60;
        System.out.printf("| Duração: %d:%d%n", horasDuracao, minutosDuracao);

        int horasEncerramento = horasInicio + horasDuracao;
        int minutosEncerramento = minutosInicio + minutosDuracao;
        if (minutosEncerramento >= 60) {
            minutosEncerramento = minutosEncerramento % 60;
            horasEncerramento += 1;
        }
        
        System.out.printf("| Hora de encerramento: %d:%d%n", horasEncerramento, minutosEncerramento);
        System.out.printf("| Total de participantes: %d%n", totalParticipantes);
        System.out.println("|-------------------------------------------------------|");
    }
    
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        int opcao; 

        String[] nomeEvento = new String[10];
        String[] dataEvento = new String[10];
        int[] inicioEvento = new int[10];
        int[] duracaoEvento = new int[10];
        int[] totalParticipantesEvento = new int[10];
        int indiceEventosCadastrados = 0;

        nomeEvento[0] = "Evento Padrão";
        dataEvento[0] = "2026-10-27";
        inicioEvento[0] = 1045;
        duracaoEvento[0] = 90;
        totalParticipantesEvento[0] = 3;

        String[][] participantes = new String[0][2];

        do {

            System.out.println("---------- Sistema de Gerenciamento de Eventos ----------");
            System.out.println("| 1 - Cadastrar evento                                  |");
            System.out.println("| 2 - Listar eventos                                    |");
            System.out.println("| 3 - Cadastrar participantes                           |");
            System.out.println("| 4 - Listar participantes                              |");
            System.out.println("|                                                       |");
            System.out.println("| 0 - Encerrar                                          |");
            System.out.print("---------------------------------- Selecione sua opção: ");

            opcao = teclado.nextInt();
            teclado.nextLine(); // Limpa o buffer

            switch (opcao) {
                case 0:
                    System.out.println("|-------------------------------------------------------|");
                    System.out.println("|----------- Obrigado por usar nosso sistema! ----------|");
                    break;
                case 1:
                    indiceEventosCadastrados++;
                    System.out.println("|----------------- Cadastro de Evento ------------------|");
                    System.out.print("| Nome: ");
                    nomeEvento[indiceEventosCadastrados] = teclado.nextLine();
                    System.out.print("| Data de realização (YYYY-MM-DD): ");
                    dataEvento[indiceEventosCadastrados] = teclado.nextLine();
                    System.out.print("| Hora de início (HHMM): ");
                    inicioEvento[indiceEventosCadastrados] = teclado.nextInt();
                    System.out.print("| Duração (em minutos): ");
                    duracaoEvento[indiceEventosCadastrados] = teclado.nextInt();
                    System.out.print("| Total de participantes: ");
                    totalParticipantesEvento[indiceEventosCadastrados] = teclado.nextInt();
                    System.out.println("|------------ Evento cadastrado com sucesso ------------|");
                    break;
                case 2:
                    System.out.println("|------------------ Lista de Evento/s ------------------|");
                    for (int i = 0; i <= indiceEventosCadastrados; i++) {
                        exibirEvento(
                            nomeEvento[i],
                            dataEvento[i],
                            inicioEvento[i],
                            duracaoEvento[i],
                            totalParticipantesEvento[i]
                        );
                    }

                    break;
                case 3:
                    System.out.println("|--------------- Cadastrar participantes ---------------|");
                    System.out.println("|------------------ Lista de Evento/s ------------------|");
                    for (int i = 1; i <= indiceEventosCadastrados + 1; i++) {
                        System.out.printf("| %d - %s%n", i, nomeEvento[i - 1]);
                    }

                    System.out.println("|                                                       |");
                    System.out.println("| 0 - Retornar ao menu principal                        |");
                    System.out.print("----------------------------------- Selecione o evento: ");
                    int eventoC = teclado.nextInt() - 1;
                    teclado.nextLine();

                    String[][] participantesAux = participantes;
                    int totalParticipantes = participantesAux.length + totalParticipantesEvento[eventoC];
                    participantes = new String[totalParticipantes][2];
                    int p = 0;
                    for (; p < participantesAux.length; p++) {
                        participantes[p][0] = participantesAux[p][0];
                        participantes[p][1] = participantesAux[p][1];
                    }

                    for (; p < totalParticipantes; p++) {
                        System.out.printf("Nome do participante %d: ", p + 1);
                        participantes[p][0] = teclado.nextLine();
                        participantes[p][1] = nomeEvento[eventoC];
                    }

                    break;
                case 4:
                    System.out.println("|----------------- Listar participantes ----------------|");
                    System.out.println("|------------------ Lista de Evento/s ------------------|");
                    for (int i = 1; i <= indiceEventosCadastrados + 1; i++) {
                        System.out.printf("| %d - %s%n", i, nomeEvento[i - 1]);
                    }

                    System.out.println("|                                                       |");
                    System.out.println("| 0 - Retornar ao menu principal                        |");
                    System.out.print("----------------------------------- Selecione o evento: ");
                    int eventoL = teclado.nextInt() - 1;
                    teclado.nextLine();

                    System.out.printf("Envento: %s%n", nomeEvento[eventoL]);
                    for (int i = 0; i < participantes.length; i++) {
                        if (participantes[i][1].equals(nomeEvento[eventoL])) {
                            System.out.printf("Participante %d: %s%n", i + 1, participantes[i][0]);
                        }
                    }
                    break;
                default:
                    System.out.println("Opção inválida!");
            }
        } while (opcao != 0);

        teclado.close(); 
}
}