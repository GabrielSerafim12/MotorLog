package Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.time.format.ResolverStyle;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Scanner;

public class frota {

    public static ArrayList<locacao> listaLocacoes = new ArrayList<>();

    public static class locacao {
        private final Motorista aMotorista;
        private final veiculo aVeiculo;
        private final LocalDate aDataInicio;
        private final LocalDate aDataFim;
        private final double aValorDiaria;
        private final double aValorTotal;
        private boolean aAtiva;

        public locacao(Motorista pMotorista, veiculo pVeiculo, LocalDate pDataInicio,
                LocalDate pDataFim, double pValorDiaria) {
            this.aMotorista = pMotorista;
            this.aVeiculo = pVeiculo;
            this.aDataInicio = pDataInicio;
            this.aDataFim = pDataFim;
            this.aValorDiaria = pValorDiaria;
            this.aValorTotal = pValorDiaria * Math.max(1, ChronoUnit.DAYS.between(pDataInicio, pDataFim));
            this.aAtiva = true;
        }

        public Motorista getMotorista() {
            return aMotorista;
        }

        public veiculo getVeiculo() {
            return aVeiculo;
        }

        public LocalDate getDataInicio() {
            return aDataInicio;
        }

        public LocalDate getDataFim() {
            return aDataFim;
        }

        public double getValorDiaria() {
            return aValorDiaria;
        }

        public double getValorTotal() {
            return aValorTotal;
        }

        public boolean isAtiva() {
            return aAtiva;
        }

        public void finalizar() {
            aAtiva = false;
        }
    }

    public void menuLocacao(Scanner sc, ArrayList<Multa> multas) {
        System.out.println("|-----------------------------------------|\n" +
                "|               Locação                   |\n" +
                "|                                         |\n" +
                "| 1) Alugar veículo                       |\n" +
                "| 2) Devolver veículo                     |\n" +
                "| 3) Consultar locações                   |\n" +
                "| 0) Voltar ao menu principal             |\n" +
                "|                                         |\n" +
                "|-----------------------------------------|\n\n\n" +
                "Digite a opção desejada: ");

        int escolha;
        while (true) {
            if (!sc.hasNextLine()) {
                return;
            }
            try {
                escolha = Integer.parseInt(sc.nextLine().trim());
                break;
            } catch (NumberFormatException e) {
                System.out.print("Opção inválida. Digite um número: ");
            }
        }

        switch (escolha) {
            case 0:
                return;
            case 1:
                alugarVeiculo(sc, multas);
                break;
            case 2:
                devolverVeiculo(sc);
                break;
            case 3:
                consultarLocacoes();
                break;
            default:
                System.out.println("Opção inválida. Tente novamente.");
        }

    }

    public static void alugarVeiculo(Scanner sc, ArrayList<Multa> multas) {
        System.out.print("Digite a CNH do motorista: ");
        Motorista motorista = buscarMotorista(sc.nextLine());
        if (motorista == null) {
            System.out.println("Motorista não encontrado. Locação não realizada.");
            return;
        }
        if (!validarSenha(sc, motorista)) {
            System.out.println("Senha não confirmada. Locação não realizada.");
            return;
        }
        if (!confirmarLocacaoComMultas(sc, motorista, multas)) {
            System.out.println("Locação cancelada pelo usuário.");
            return;
        }

        veiculo veiculo = escolherVeiculo(sc);
        if (veiculo == null) {
            return;
        }

        LocalDate dataInicio = lerDataInicio(sc);
        LocalDate dataFim = lerDataFim(sc, dataInicio);
        double valorDiaria = lerValorDiaria(sc);
        locacao novaLocacao = new locacao(motorista, veiculo, dataInicio, dataFim, valorDiaria);
        listaLocacoes.add(novaLocacao);

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu");
        System.out.println("Locação realizada com sucesso!");
        System.out.println("Motorista: " + motorista.getNome() + " (CNH: " + motorista.getCNH() + ")");
        System.out.println("Veículo: " + veiculo.getMarca() + " " + veiculo.getModelo()
                + " (Placa: " + veiculo.getPlaca() + ")");
        System.out.println("Período: " + dataInicio.format(formato) + " a " + dataFim.format(formato));
        System.out.println("Diária: R$ " + String.format("%.2f", novaLocacao.getValorDiaria())
                + " | Valor total: R$ " + String.format("%.2f", novaLocacao.getValorTotal()));
    }

    public static void devolverVeiculo(Scanner sc) {
        System.out.print("Digite a placa do veículo: ");
        locacao ativa = buscarLocacaoAtiva(sc.nextLine());
        if (ativa == null) {
            System.out.println("Nenhuma locação ativa encontrada para esta placa.");
            return;
        }
        if (!validarSenha(sc, ativa.getMotorista())) {
            System.out.println("Senha não confirmada. Devolução não realizada.");
            return;
        }

        ativa.finalizar();
        System.out.println("Devolução registrada com sucesso!");
        System.out.println("Veículo: " + ativa.getVeiculo().getMarca()
                + " " + ativa.getVeiculo().getModelo()
                + " (Placa: " + ativa.getVeiculo().getPlaca() + ")");
        System.out.println("Valor total da locação: R$ " + String.format("%.2f", ativa.getValorTotal()));
    }

    public static void consultarLocacoes() {
        if (listaLocacoes.isEmpty()) {
            System.out.println("Nenhuma locação registrada.");
            return;
        }

        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu");
        for (int i = 0; i < listaLocacoes.size(); i++) {
            locacao aluguel = listaLocacoes.get(i);
            System.out.println("-------------------------");
            System.out.println("Locação " + (i + 1) + (aluguel.isAtiva() ? " (ativa)" : " (finalizada)"));
            System.out.println("Motorista: " + aluguel.getMotorista().getNome()
                    + " (CNH: " + aluguel.getMotorista().getCNH() + ")");
            System.out.println("Veículo: " + aluguel.getVeiculo().getMarca()
                    + " " + aluguel.getVeiculo().getModelo()
                    + " (Placa: " + aluguel.getVeiculo().getPlaca() + ")");
            System.out.println("Período: " + aluguel.getDataInicio().format(formato)
                    + " a " + aluguel.getDataFim().format(formato));
            System.out.println("Diária: R$ " + String.format("%.2f", aluguel.getValorDiaria())
                    + " | Valor total: R$ " + String.format("%.2f", aluguel.getValorTotal()));
        }
    }

    public static boolean veiculoDisponivel(veiculo veiculo) {
        if (veiculo == null || veiculo.getPlaca() == null) {
            return false;
        }
        for (locacao aluguel : listaLocacoes) {
            if (aluguel.isAtiva() && aluguel.getVeiculo().getPlaca().equalsIgnoreCase(veiculo.getPlaca())) {
                return false;
            }
        }
        return true;
    }

    public static boolean motoristaTemLocacaoAtiva(Motorista motorista) {
        if (motorista == null) {
            return false;
        }
        for (locacao aluguel : listaLocacoes) {
            if (aluguel.isAtiva() && aluguel.getMotorista().getCNH().equals(motorista.getCNH())) {
                return true;
            }
        }
        return false;
    }

    private static ArrayList<veiculo> veiculosDisponiveis() {
        ArrayList<veiculo> disponiveis = todosVeiculos();
        disponiveis.removeIf(veiculo -> !veiculoDisponivel(veiculo));
        return disponiveis;
    }

    private static ArrayList<veiculo> todosVeiculos() {
        ArrayList<veiculo> veiculos = new ArrayList<>();
        veiculos.addAll(veiculo.carList);
        veiculos.addAll(veiculo.caminhaoList);
        veiculos.addAll(veiculo.motoList);
        return veiculos;
    }

    private static locacao buscarLocacaoAtiva(String placa) {
        if (placa == null) {
            return null;
        }
        for (locacao aluguel : listaLocacoes) {
            if (aluguel.isAtiva() && aluguel.getVeiculo().getPlaca().equalsIgnoreCase(placa.trim())) {
                return aluguel;
            }
        }
        return null;
    }

    private static Motorista buscarMotorista(String cnh) {
        if (cnh == null) {
            return null;
        }
        for (Motorista motorista : Motorista.listaMotoristas) {
            if (motorista.getCNH().equals(cnh.trim())) {
                return motorista;
            }
        }
        return null;
    }

    private static boolean validarSenha(Scanner sc, Motorista motorista) {
        for (int tentativa = 1; tentativa <= 3; tentativa++) {
            System.out.print("Digite a senha do motorista: ");
            if (!sc.hasNextLine()) {
                return false;
            }
            if (motorista.getSenha().equals(sc.nextLine().trim())) {
                return true;
            }
            System.out.println("Senha incorreta. Tentativa " + tentativa + " de 3.");
        }
        return false;
    }

    private static boolean confirmarLocacaoComMultas(Scanner sc, Motorista motorista, ArrayList<Multa> multas) {
        int quantidade = 0;
        int pontos = 0;
        double valor = 0;
        for (Multa multa : multas) {
            if (multa.getaMotorista().getCNH().equals(motorista.getCNH())) {
                quantidade++;
                pontos += multa.getaPontuacao();
                valor += multa.getaValor();
            }
        }
        if (quantidade == 0) {
            return true;
        }

        System.out.println("ATENÇÃO: este motorista já possui " + quantidade + " multa(s), totalizando "
                + pontos + " pontos e R$ " + String.format("%.2f", valor) + ".");
        System.out.print("Deseja continuar com a locação? (s/n): ");
        return sc.hasNextLine() && sc.nextLine().trim().equalsIgnoreCase("s");
    }

    private static veiculo escolherVeiculo(Scanner sc) {
        ArrayList<veiculo> disponiveis = veiculosDisponiveis();
        if (disponiveis.isEmpty()) {
            System.out.println("Nenhum veículo disponível para locação.");
            return null;
        }

        System.out.println("Veículos disponíveis:");
        for (veiculo veiculo : disponiveis) {
            System.out.println("- " + veiculo.getMarca() + " " + veiculo.getModelo()
                    + " (Placa: " + veiculo.getPlaca() + ")");
        }
        System.out.print("Digite a placa do veículo: ");
        if (!sc.hasNextLine()) {
            return null;
        }
        String placa = sc.nextLine().trim();

        for (veiculo veiculo : disponiveis) {
            if (veiculo.getPlaca().equalsIgnoreCase(placa)) {
                return veiculo;
            }
        }
        System.out.println("Veículo não encontrado ou indisponível. Locação não realizada.");
        return null;
    }

    private static LocalDate lerDataInicio(Scanner sc) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        while (true) {
            System.out.print("Data de início da locação (dd/MM/uuuu): ");
            try {
                LocalDate data = LocalDate.parse(sc.nextLine(), formato);
                if (!data.isBefore(LocalDate.now())) {
                    return data;
                }
                System.out.println("A data de início não pode estar no passado.");
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Digite novamente.");
            }
        }
    }

    private static LocalDate lerDataFim(Scanner sc, LocalDate dataInicio) {
        DateTimeFormatter formato = DateTimeFormatter.ofPattern("dd/MM/uuuu")
                .withResolverStyle(ResolverStyle.STRICT);
        while (true) {
            System.out.print("Data de término da locação (dd/MM/uuuu): ");
            try {
                LocalDate data = LocalDate.parse(sc.nextLine(), formato);
                if (!data.isBefore(dataInicio)) {
                    return data;
                }
                System.out.println("A data de término não pode ser anterior ao início.");
            } catch (DateTimeParseException e) {
                System.out.println("Data inválida. Digite novamente.");
            }
        }
    }

    private static double lerValorDiaria(Scanner sc) {
        while (true) {
            System.out.print("Valor da diária: ");
            try {
                double valor = Double.parseDouble(sc.nextLine().replace(',', '.'));
                if (Double.isFinite(valor) && valor > 0) {
                    return valor;
                }
            } catch (NumberFormatException e) {
                System.out.println("Valor inválido. Digite novamente.");
                continue;
            }
            System.out.println("Valor inválido. Digite novamente.");
        }
    }
}
