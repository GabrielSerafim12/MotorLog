package Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.util.ArrayList;
import java.util.NoSuchElementException;
import java.util.Scanner;

public class menu {

    public static Scanner scanner = new Scanner(System.in);

    // Usa a lista original de motoristas e os veículos já cadastrados.
    private ArrayList<Motorista> motoristas = Motorista.listaMotoristas;
    private ArrayList<veiculo> veiculos = new ArrayList<>();
    private ArrayList<Multa> multas = new ArrayList<>();
    private final frota frotaLocacao = new frota();
    private int[][] matrizMultas = new int[0][0];

    public static int lerOpcaoMenu() {
        while (scanner.hasNextLine()) {
            try {
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("Opção inválida. Digite um número: ");
            }
        }
        return 9;
    }

    public void Menu() throws InterruptedException {
        int opcao = 0;

        while (opcao != 9) {
            System.out.println("\n         -- MotorLog --");
            System.out.println("|-------------------------------|");
            System.out.println("|           Cadastro            |");
            System.out.println("| 1 - Cadastrar Veículo         |");
            System.out.println("| 2 - Cadastrar Motorista       |");
            System.out.println("| 3 - Cadastrar Multa           |");
            System.out.println("|-------------------------------|");
            System.out.println("|           Consulta            |");
            System.out.println("| 4 - Consultar Veículos        |");
            System.out.println("| 5 - Consultar Motoristas      |");
            System.out.println("| 6 - Consultar Multas          |");
            System.out.println("|-------------------------------|");
            System.out.println("| 7 - Frota / Locação           |");
            System.out.println("| 8 - Retirar Multa             |");
            System.out.println("| 9 - Sair                      |");
            System.out.println("|-------------------------------|");
            System.out.print("Digite uma opção: ");
            opcao = lerOpcaoMenu();

            try {
                switch (opcao) {
                    case 1:
                        veiculo.AdicionarVeiculo(scanner);
                        atualizarListasEMatriz();
                        break;
                    case 2:
                        Motorista.cadastrarMotorista(scanner);
                        atualizarListasEMatriz();
                        break;
                    case 3:
                        cadastrarMulta();
                        break;
                    case 4:
                        consultarVeiculos();
                        break;
                    case 5:
                        consultarMotoristas();
                        break;
                    case 6:
                        atualizarListasEMatriz();
                        Multa.consultarMultas(multas);
                        Multa.consultarQuantidadeMultas(motoristas, veiculos, matrizMultas);
                        break;
                    case 7:
                        frotaLocacao.menuLocacao(scanner, multas);
                        break;
                    case 8:
                        excluirMulta();
                        break;
                    case 9:
                        System.out.println("A equipe MotorLog agradece pelo uso do aplicativo!");
                        Thread.sleep(2000);
                        break;
                    default:
                        System.out.println("Opção inválida, tente novamente.");
                        Thread.sleep(2000);
                        break;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Use dd/MM/aaaa.");
            } catch (IllegalArgumentException e) {
                System.out.println("Erro: " + e.getMessage());
            } catch (NoSuchElementException e) {
                System.out.println("Entrada encerrada.");
                break;
            }
        }
        scanner.close();
    }

    // Reúne os três tipos de veículo por herança, sem criar novos objetos.
    // A matriz acompanha o tamanho das listas, sem limite fixo de cadastro.
    private void atualizarListasEMatriz() {
        veiculos.clear();
        veiculos.addAll(veiculo.carList);
        veiculos.addAll(veiculo.caminhaoList);
        veiculos.addAll(veiculo.motoList);

        matrizMultas = new int[motoristas.size()][veiculos.size()];

        // Reconstrói as quantidades a partir das multas existentes.
        for (Multa multa : multas) {
            int i = motoristas.indexOf(multa.getaMotorista());
            int j = veiculos.indexOf(multa.getaVeiculos());

            if (i != -1 && j != -1) {
                matrizMultas[i][j]++;
            }
        }
    }

    private String lerTexto(String mensagem) {
        System.out.print(mensagem);
        return scanner.nextLine().trim();
    }

    private void cadastrarMulta() {
        atualizarListasEMatriz();
        if (motoristas.isEmpty() || veiculos.isEmpty()) {
            System.out.println("Cadastre um motorista e um veículo primeiro.");
            return;
        }

        consultarMotoristas();
        String cnh = lerTexto("CNH do motorista: ");
        consultarVeiculos();
        String placa = lerTexto("Placa do veículo (como cadastrada): ");
        String gravidade = lerTexto("Gravidade (leve, media, grave, gravissima): ");
        while (!gravidade.equalsIgnoreCase("leve") && !gravidade.equalsIgnoreCase("media")
                && !gravidade.equalsIgnoreCase("grave") && !gravidade.equalsIgnoreCase("gravissima")) {
            System.out.println("Gravidade inválida. Digite novamente.");
            gravidade = lerTexto("Gravidade (leve, media, grave, gravissima): ");
        }
        String descricao = lerTexto("Descrição: ");
        while (descricao.isBlank()) {
            System.out.println("Descrição inválida. Digite novamente.");
            descricao = lerTexto("Descrição: ");
        }
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        // Evita que os setters originais criem uma segunda leitura de System.in.
        LocalDate data = null;
        while (data == null) {
            try {
                LocalDate tentativa = LocalDate.parse(lerTexto("Data (dd/MM/aaaa): "), formato);
                if (tentativa.isAfter(LocalDate.now())) {
                    System.out.println("A data não pode ser futura.");
                } else {
                    data = tentativa;
                }
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Digite novamente.");
            }
        }
        double valor;
        while (true) {
            try {
                valor = Double.parseDouble(lerTexto("Valor: R$ ").replace(',', '.'));
                if (Double.isFinite(valor) && valor >= 0) {
                    break;
                }
            } catch (NumberFormatException e) {
                // Solicita novamente o valor.
            }
            System.out.println("Valor inválido. Digite novamente.");
        }

        // A classe Multa continua responsável por buscar, validar e cadastrar.
        Multa.cadastrarMulta(motoristas, veiculos, multas, matrizMultas,
                cnh, placa, gravidade, descricao, data, valor);
    }

    private void consultarMotoristas() {
        if (motoristas.isEmpty()) {
            System.out.println("Nenhum motorista cadastrado.");
            return;
        }
        for (Motorista motorista : motoristas) {
            System.out.println("-------------------------");
            System.out.println("Nome: " + motorista.getNome());
            System.out.println("CNH: " + motorista.getCNH());
            System.out.println("CPF: " + motorista.getCpf());
            System.out.println("Nascimento: " + motorista.getDataNascimento());
            System.out.println("Endereço: " + motorista.getEndereco());
            System.out.println("Telefone: " + motorista.getTelefone());
        }
    }

    private void consultarVeiculos() {
        atualizarListasEMatriz();
        if (veiculos.isEmpty()) {
            System.out.println("Nenhum veículo cadastrado.");
            return;
        }
        for (veiculo v : veiculos) {
            System.out.println("-------------------------");
            System.out.println("Marca: " + v.getMarca());
            System.out.println("Modelo: " + v.getModelo());
            System.out.println("Placa: " + v.getPlaca());
            System.out.println("Ano: " + v.getAno());
            System.out.println("Câmbio: " + v.getCambio());
            System.out.println("Combustível: " + v.getCombustivel());
            System.out.println("Cor: " + v.getCor());
            System.out.println("Situação: " + (frota.veiculoDisponivel(v) ? "Disponível" : "Alugado"));
            if (v instanceof carro) {
                carro c = (carro) v;
                System.out.println("Portas: " + c.getQnt_Portas());
                System.out.println("Passageiros: " + c.getQnt_Passageiros());
                System.out.println("Categoria: " + c.getCategoria_Carro());
            } else if (v instanceof caminhao) {
                caminhao c = (caminhao) v;
                System.out.println("Classificação: " + c.getClassCaminhao());
                System.out.println("Eixos: " + c.getQntEixos());
                System.out.println("Carga: " + c.getQntCarga());
            } else if (v instanceof moto) {
                moto m = (moto) v;
                System.out.println("Cilindrada: " + m.getCilindrada());
                System.out.println("Categoria: " + m.getCategoria_Moto());
                System.out.println("Partida elétrica: " + m.getPartida_Eletrica());
            }
        }
    }

    // Não existe um método de exclusão na classe Multa original.
    private void excluirMulta() {
        if (multas.isEmpty()) {
            System.out.println("Nenhuma multa cadastrada.");
            return;
        }
        for (int i = 0; i < multas.size(); i++) {
            Multa multa = multas.get(i);
            System.out.println((i + 1) + " - " + multa.getaDescricao()
                    + " | CNH: " + multa.getaMotorista().getCNH()
                    + " | Placa: " + multa.getaVeiculos().getPlaca()
                    + " | Data: " + multa.getaData()
                    + " | R$ " + multa.getaValor());
        }
        int numero = Integer.parseInt(lerTexto("Número da multa (0 cancela): "));
        if (numero == 0) {
            return;
        }
        if (numero < 1 || numero > multas.size()) {
            System.out.println("Multa inválida.");
            return;
        }
        multas.remove(numero - 1);
        atualizarListasEMatriz();
        System.out.println("Multa excluída com sucesso!");
    }
}
