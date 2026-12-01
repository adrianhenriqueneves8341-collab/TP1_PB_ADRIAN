
import java.util.Scanner;

public class CampusLab {

    // SCANNER PARA RECEBER AS ENTRADAS
    static Scanner input = new Scanner(System.in);

    // LISTAS DE EQUIPAMENTOS, DISPONIBILIDADES E INFORMAÇÕES
    static String[] codigosPatrimonio = {"PAT-101", "PAT-102", "PAT-103", "PAT-104", "PAT-105"};
    static String[] equipamentos = {"Notebook", "Celular", "Câmera", "Monitor", "Projetor"};
    static String[] statusEquipamentos = {"disponivel", "disponivel", "emprestado", "disponivel", "em manutencao"};

    // LISTAS PARA ARMAZENAR OS DADOS DOS USUÁRIOS
    static String[] nomesAlunos = new String[50];
    static String[] emailAlunos = new String[50];
    static String[] matriculas = new String[50];

    static String[] nomesProfessores = new String[50];
    static String[] emailProfessores = new String[50];

    static String[] nomesFuncionarios = new String[50];
    static String[] emailFuncionarios = new String[50];

    // LISTAS PARA ARMAZENAR AS SOLICITAÇÕES
    static String[] solicitacaoPatrimonio = new String[50];
    static String[] solicitacaoEquipamentos = new String[50];
    static String[] solicitacaoUsuarios = new String[50];
    static String[] solicitacaoStatus = new String[50];

    // VARIÁVEIS CONTABILIZADORAS
    static int emprestimosVigentes = 0;
    static int totalAlunos = 0;
    static int totalProfessores = 0;
    static int totalFuncionarios = 0;
    static int totalSolicitacoes = 0;

    static String separador = "-".repeat(10);

    // MÉTODO PRINCIPAL
    public static void main(String[] args) {

        boolean repetirMenu = true;

        while (repetirMenu) {

            exibirMenuInicial();

            int opcao = lerInteiro();

            if (opcao == 1) {

                menuSolicitante();

            } else if (opcao == 2) {

                menuFuncionario();

            } else if (opcao == 3) {

                repetirMenu = !confirmarSaida();

            } else {

                System.out.println("Opção inválida! Escolha de 1 a 3.");
            }
        }

        input.close();
    }

    // EXIBINDO O MENU INICIAL
    public static void exibirMenuInicial() {

        System.out.println("\n" + separador + " Inicio - CampusLab " + separador);

        System.out.print(
                "1 - Entrar como Aluno ou Professor.\n" +
                        "2 - Entrar como Funcionário Administrativo.\n" +
                        "3 - Sair.\n" +
                        separador.repeat(4) +
                        "\nDigite o número da ação que deseja realizar: "
        );
    }

    // MÉTODO PARA RECEBER E VALIDAR ENTRADAS NUMÉRICAS
    public static int lerInteiro() {

        try {

            return Integer.parseInt(input.nextLine().trim());

        } catch (NumberFormatException e) {

            System.out.println("Erro: Entrada inválida! Digite apenas números.");
            return -1;
        }
    }

    // CADASTRANDO E IDENTIFICANDO O ALUNO OU PROFESSOR
    public static String cadastrarSolicitante() {

        System.out.println("\n" + separador + " IDENTIFICAÇÃO - SOLICITANTE " + separador);

        System.out.print("1 - Aluno.\n2 - Professor.\nDigite sua opção: ");

        int tipoSolicitante = lerInteiro();

        if (tipoSolicitante == 1) {

            System.out.print("Digite sua matrícula: ");
            String matriculaAtual = input.nextLine().trim();

            // VERIFICANDO SE O ALUNO JÁ ESTÁ CADASTRADO
            for (int i = 0; i < totalAlunos; i++) {

                if (matriculas[i].equalsIgnoreCase(matriculaAtual)) {

                    System.out.println("Aluno já cadastrado! Bem-vindo novamente.");

                    return nomesAlunos[i] + " (Aluno - Mat: " + matriculas[i] + ")";
                }
            }

            if (totalAlunos >= nomesAlunos.length) {

                System.out.println("Limite de cadastros de alunos atingido.");
                return null;
            }

            System.out.print("Digite seu nome: ");
            nomesAlunos[totalAlunos] = input.nextLine().trim();

            System.out.print("Digite seu e-mail: ");
            emailAlunos[totalAlunos] = input.nextLine().trim();

            String nomeAtual = nomesAlunos[totalAlunos] +
                    " (Aluno - Mat: " + matriculas[totalAlunos] + ")";

            matriculas[totalAlunos] = matriculaAtual;

            // CORRIGINDO A IDENTIFICAÇÃO DO ALUNO
            nomeAtual = nomesAlunos[totalAlunos] +
                    " (Aluno - Mat: " + matriculas[totalAlunos] + ")";

            totalAlunos++;

            return nomeAtual;

        } else if (tipoSolicitante == 2) {

            System.out.print("Digite seu e-mail: ");
            String emailAtual = input.nextLine().trim();

            // VERIFICANDO SE O PROFESSOR JÁ ESTÁ CADASTRADO
            for (int i = 0; i < totalProfessores; i++) {

                if (emailProfessores[i].equalsIgnoreCase(emailAtual)) {

                    System.out.println("Professor já cadastrado! Bem-vindo novamente.");

                    return nomesProfessores[i] + " (Professor)";
                }
            }

            if (totalProfessores >= nomesProfessores.length) {

                System.out.println("Limite de cadastros de professores atingido.");
                return null;
            }

            System.out.print("Digite seu nome: ");
            nomesProfessores[totalProfessores] = input.nextLine().trim();

            emailProfessores[totalProfessores] = emailAtual;

            String nomeAtual = nomesProfessores[totalProfessores] + " (Professor)";

            totalProfessores++;

            return nomeAtual;

        } else {

            System.out.println("Opção inválida!");
            return null;
        }
    }

    // CONTROLANDO O MENU DO SOLICITANTE
    public static void menuSolicitante() {

        String nomeSolicitanteAtual = cadastrarSolicitante();

        if (nomeSolicitanteAtual == null) {
            return;
        }

        boolean repetir = true;

        while (repetir) {

            System.out.println("\n" + separador + " MENU - SOLICITANTE " + separador);

            System.out.print(
                    "1 - Consultar Equipamentos.\n" +
                            "2 - Sair.\n" +
                            separador.repeat(4) +
                            "\nDigite o número da ação que deseja realizar: "
            );

            int opcao = lerInteiro();

            if (opcao == 1) {

                consultarEquipamentos();

                System.out.print("\nDeseja realizar uma solicitação de empréstimo? S/N: ");

                String resposta = input.nextLine().trim().toUpperCase();

                if (resposta.equals("S")) {

                    solicitarEmprestimo(nomeSolicitanteAtual);

                } else if (!resposta.equals("N")) {

                    System.out.println("Resposta inválida!");
                }

            } else if (opcao == 2) {

                repetir = false;

            } else {

                System.out.println("Opção inválida!");
            }
        }
    }

    // CONSULTANDO OS EQUIPAMENTOS
    public static void consultarEquipamentos() {

        System.out.println("\nConsultando inventário...\n");

        System.out.println("Patrimônio | Equipamento | Status");

        for (int i = 0; i < equipamentos.length; i++) {

            System.out.println(
                    "--> " + codigosPatrimonio[i] +
                            " | " + equipamentos[i] +
                            " [" + statusEquipamentos[i] + "]"
            );
        }
    }

    // LOCALIZANDO A POSIÇÃO DO PATRIMÔNIO
    public static int localizarPatrimonio(String codigoPatrimonio) {

        for (int i = 0; i < codigosPatrimonio.length; i++) {

            if (codigosPatrimonio[i].equalsIgnoreCase(codigoPatrimonio)) {

                return i;
            }
        }

        return -1;
    }

    // REALIZANDO A SOLICITAÇÃO DE EMPRÉSTIMO
    public static void solicitarEmprestimo(String nomeSolicitanteAtual) {

        System.out.print("Digite o código do Patrimônio: ");

        String codigoPatrimonio = input.nextLine().trim().toUpperCase();

        int posicao = localizarPatrimonio(codigoPatrimonio);

        // VERIFICANDO SE O PATRIMÔNIO EXISTE
        if (posicao == -1) {

            System.out.println("O código informado não corresponde a nenhum equipamento.");
            return;
        }

        // VERIFICANDO SE O EQUIPAMENTO ESTÁ DISPONÍVEL
        if (!statusEquipamentos[posicao].equals("disponivel")) {

            System.out.println("Equipamento indisponível para empréstimo.");
            return;
        }

        // VERIFICANDO O LIMITE DE EMPRÉSTIMOS
        if (emprestimosVigentes >= 2) {

            System.out.println("Limite de 2 empréstimos atingido.");
            return;
        }

        // VERIFICANDO O ESPAÇO DISPONÍVEL NAS LISTAS
        if (totalSolicitacoes >= solicitacaoPatrimonio.length) {

            System.out.println("Limite de solicitações atingido.");
            return;
        }

        // REGISTRANDO A SOLICITAÇÃO
        solicitacaoPatrimonio[totalSolicitacoes] = codigoPatrimonio;
        solicitacaoEquipamentos[totalSolicitacoes] = equipamentos[posicao];
        solicitacaoUsuarios[totalSolicitacoes] = nomeSolicitanteAtual;
        solicitacaoStatus[totalSolicitacoes] = "pendente";

        totalSolicitacoes++;

        // RESERVANDO O EQUIPAMENTO ENQUANTO AGUARDA ANÁLISE
        statusEquipamentos[posicao] = "Em análise";

        // CONTABILIZANDO TAMBÉM AS SOLICITAÇÕES PENDENTES
        emprestimosVigentes++;

        System.out.println("\nSolicitação registrada com sucesso!");
        System.out.println("Status: Em análise.");

        System.out.print("Deseja cancelar sua solicitação? S/N: ");

        String cancelar = input.nextLine().trim().toUpperCase();

        if (cancelar.equals("S")) {

            // CANCELANDO A SOLICITAÇÃO E LIBERANDO O EQUIPAMENTO
            solicitacaoStatus[totalSolicitacoes - 1] = "cancelado";

            statusEquipamentos[posicao] = "disponivel";

            emprestimosVigentes--;

            System.out.println("Solicitação cancelada com sucesso!");

        } else if (cancelar.equals("N")) {

            System.out.println("Solicitação encaminhada para análise do funcionário.");

        } else {

            System.out.println("Resposta inválida. A solicitação continuará pendente.");
        }
    }

    // CADASTRANDO O FUNCIONÁRIO
    public static void cadastrarFuncionario() {

        System.out.println("\n" + separador + " IDENTIFICAÇÃO - RESPONSÁVEL " + separador);

        System.out.print("Digite seu e-mail: ");

        String emailAtual = input.nextLine().trim();

        // VERIFICANDO SE O FUNCIONÁRIO JÁ ESTÁ CADASTRADO
        for (int i = 0; i < totalFuncionarios; i++) {

            if (emailFuncionarios[i].equalsIgnoreCase(emailAtual)) {

                System.out.println("Funcionário já cadastrado! Bem-vindo novamente.");
                return;
            }
        }

        if (totalFuncionarios >= nomesFuncionarios.length) {

            System.out.println("Limite de cadastros atingido.");
            return;
        }

        System.out.print("Digite seu nome: ");

        nomesFuncionarios[totalFuncionarios] = input.nextLine().trim();

        emailFuncionarios[totalFuncionarios] = emailAtual;

        totalFuncionarios++;
    }

    // CONTROLANDO O MENU DO FUNCIONÁRIO
    public static void menuFuncionario() {

        cadastrarFuncionario();

        boolean repetir = true;

        while (repetir) {

            System.out.println("\n" + separador + " MENU - RESPONSÁVEL " + separador);

            System.out.print(
                    "1 - Analisar Solicitações Pendentes (Aprovar/Recusar).\n" +
                            "2 - Registrar Devolução de Equipamento.\n" +
                            "3 - Consultar Inventário Completo.\n" +
                            "4 - Consultar Histórico de Empréstimos.\n" +
                            "5 - Voltar ao Menu Inicial.\n" +
                            separador.repeat(4) +
                            "\nDigite o número da ação que deseja realizar: "
            );

            int opcao = lerInteiro();

            if (opcao == 1) {

                analisarSolicitacoes();

            } else if (opcao == 2) {

                registrarDevolucao();

            } else if (opcao == 3) {

                consultarInventario();

            } else if (opcao == 4) {

                consultarHistorico();

            } else if (opcao == 5) {

                repetir = false;

            } else {

                System.out.println("Opção inválida! Escolha de 1 a 5.");
            }
        }
    }

    // ANALISANDO AS SOLICITAÇÕES PENDENTES
    public static void analisarSolicitacoes() {

        System.out.println("\n--- Solicitações Pendentes ---");

        boolean temPendente = false;

        for (int i = 0; i < totalSolicitacoes; i++) {

            if (solicitacaoStatus[i].equals("pendente")) {

                System.out.println(
                        "ID --> [" + i + "] Patrimônio: " + solicitacaoPatrimonio[i] +
                                " | Equipamento: " + solicitacaoEquipamentos[i] +
                                " | Solicitante: " + solicitacaoUsuarios[i]
                );

                temPendente = true;
            }
        }

        if (!temPendente) {

            System.out.println("Nenhuma solicitação pendente no momento.");
            return;
        }

        System.out.print("\nDigite o ID da solicitação que deseja analisar: ");

        int id = lerInteiro();

        // VALIDANDO O ID INFORMADO
        if (id < 0 || id >= totalSolicitacoes ||
                !solicitacaoStatus[id].equals("pendente")) {

            System.out.println("ID de solicitação inválido.");
            return;
        }

        System.out.print("Deseja A para aprovar ou R para recusar? ");

        String decisao = input.nextLine().trim().toUpperCase();

        int posicao = localizarPatrimonio(solicitacaoPatrimonio[id]);

        if (decisao.equals("A")) {

            solicitacaoStatus[id] = "aprovado";

            if (posicao != -1) {

                statusEquipamentos[posicao] = "emprestado";
            }

            System.out.println("Solicitação APROVADA!");

        } else if (decisao.equals("R")) {

            solicitacaoStatus[id] = "recusado";

            if (posicao != -1) {

                statusEquipamentos[posicao] = "disponivel";
            }

            // LIBERANDO A VAGA DA SOLICITAÇÃO RECUSADA
            emprestimosVigentes--;

            System.out.println("Solicitação RECUSADA!");

        } else {

            System.out.println("Decisão inválida! Use A ou R.");
        }
    }

    // REGISTRANDO A DEVOLUÇÃO DE EQUIPAMENTOS
    public static void registrarDevolucao() {

        System.out.print("\nDigite o código do Patrimônio devolvido: ");

        String patDevolvido = input.nextLine().trim().toUpperCase();

        int posicao = localizarPatrimonio(patDevolvido);

        if (posicao == -1 ||
                !statusEquipamentos[posicao].equals("emprestado")) {

            System.out.println("Equipamento não encontrado ou não consta como emprestado.");
            return;
        }

        // ATUALIZANDO O STATUS DO EQUIPAMENTO
        statusEquipamentos[posicao] = "disponivel";

        if (emprestimosVigentes > 0) {

            emprestimosVigentes--;
        }

        // ATUALIZANDO A ÚLTIMA SOLICITAÇÃO APROVADA DESTE PATRIMÔNIO
        for (int i = totalSolicitacoes - 1; i >= 0; i--) {

            if (solicitacaoPatrimonio[i].equals(patDevolvido) &&
                    solicitacaoStatus[i].equals("aprovado")) {

                solicitacaoStatus[i] = "devolvido";
                break;
            }
        }

        System.out.println("Devolução registrada com sucesso!");
        System.out.println("Equipamento disponível novamente.");
    }

    // CONSULTANDO O INVENTÁRIO COMPLETO
    public static void consultarInventario() {

        System.out.println("\n--- Inventário Atual ---");

        for (int i = 0; i < equipamentos.length; i++) {

            System.out.println(
                    "--> " + codigosPatrimonio[i] +
                            " | " + equipamentos[i] +
                            " [" + statusEquipamentos[i] + "]"
            );
        }

        System.out.println("\nEmpréstimos e solicitações vigentes: " + emprestimosVigentes);
    }

    // CONSULTANDO O HISTÓRICO DE EMPRÉSTIMOS
    public static void consultarHistorico() {

        System.out.println("\n--- Histórico de Empréstimos e Solicitações ---");

        if (totalSolicitacoes == 0) {

            System.out.println("Nenhum empréstimo ou solicitação registrada até o momento.");
            return;
        }

        for (int i = 0; i < totalSolicitacoes; i++) {

            System.out.println(
                    "ID --> [" + i + "] Patrimônio: " + solicitacaoPatrimonio[i] +
                            " | Equipamento: " + solicitacaoEquipamentos[i] +
                            " | Solicitante: " + solicitacaoUsuarios[i] +
                            " | Status: [" + solicitacaoStatus[i] + "]"
            );
        }
    }

    // CONFIRMANDO A SAÍDA DO CAMPUSLAB
    public static boolean confirmarSaida() {

        System.out.print("Deseja realmente sair do CampusLab? S/N: ");

        String sair = input.nextLine().trim().toUpperCase();

        if (sair.equals("S")) {

            System.out.println("\nEncerrando CampusLab...");
            System.out.println("CampusLab encerrado com sucesso.");

            return true;

        } else if (sair.equals("N")) {

            System.out.println("Voltando ao Menu inicial...");

            return false;

        } else {

            System.out.println("Digite apenas S para SIM ou N para NÃO.");

            return false;
        }
    }
}
