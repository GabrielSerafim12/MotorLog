package Model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Scanner;

public final class Multa{

    private static ArrayList<Multa> listaMultas = new ArrayList<>();

    //atributos
    
    private int aPontuacao;
    private String aGravidade;
    private String aDescricao;
    private LocalDate aData;
    private double aValor;
    private Motorista aMotorista;
    private veiculo aVeiculos;

    //construtor

    public Multa(String pGravidade, String pDescricao, 
        LocalDate pData, double pValor, Motorista pMotorista,
        veiculo pVeiculos){

            setaGravidade(pGravidade);
            setaDescricao(pDescricao, new Scanner(System.in));
            setaData(pData, new Scanner(System.in));
            setaValor(pValor, new Scanner(System.in));

            if(pMotorista == null || pVeiculos == null){
                throw new IllegalArgumentException("Motorista e Veículo não podem ser nulos.");
            }

            this.aMotorista = pMotorista;
            this.aVeiculos = pVeiculos;
        }
        
        //getters e setters

    public int getaPontuacao() {
        return aPontuacao;
    }

    public String getaGravidade() {
        return aGravidade;
    }

    public void setaGravidade(String pGravidade) {

        if (pGravidade != null &&(
            pGravidade.equalsIgnoreCase("leve")  
            || pGravidade.equalsIgnoreCase("media")
            || pGravidade.equalsIgnoreCase("grave")
            || pGravidade.equalsIgnoreCase("gravissima"))) {

                //Atualizar a gravidade
                this.aGravidade = pGravidade;

                // Recalcular a pontuação com base na nova gravidade
                pontosPorGravidade(pGravidade);

            } else {
                throw new IllegalArgumentException("Gravidade inválida. Deve ser 'leve', 'media', 'grave' ou 'gravissima'.");
            }
    }
    public String getaDescricao() {
        return aDescricao;
    }

    public void setaDescricao(String pDescricao, Scanner sc) {

        while (pDescricao == null || pDescricao.isBlank()) {
            //isBlank() verifica se a string é nula ou vazia
            System.out.println("Descrição inválida. insira uma descrição válida.");
            
            System.out.print("Digite novamente a descrição da multa: ");

            pDescricao = sc.nextLine();
        }

        this.aDescricao = pDescricao.trim(); // Remove espaços em branco no início e no fim
    }

    public LocalDate getaData() {
        return aData;
    }

    public void setaData(LocalDate pData, Scanner sc) {

    while (pData == null || pData.isAfter(LocalDate.now())) {

            System.out.println("Data inválida. A data não pode ser nula ou futura.");
            System.out.println("Digite novamente a data da multa (DD-MM-AAAA): ");

            try {
                pData = LocalDate.parse(sc.nextLine());
            } catch (Exception e) {
                System.out.println("Entrada inválida para a data da multa.");
            }
        }

        this.aData = pData;
}

    public double getaValor() {
        return aValor;
    }

    public void setaValor(double pValor, Scanner sc) {

        while (!Double.isFinite(pValor) || pValor < 0) {

            System.out.println("Valor inválido. O valor da multa não pode ser negativo.");
            System.out.print("Digite novamente o valor da multa: ");

            try {

                pValor = Double.parseDouble(sc.nextLine());

            } catch (NumberFormatException e) {
                System.out.println("Entrada inválida para o valor da multa.");
            }
        }

        this.aValor = pValor;

    }

    public Motorista getaMotorista() {
        return aMotorista;
    }

    public veiculo getaVeiculos() {
        return aVeiculos;
    }


    //metodos especificos

    private void pontosPorGravidade(String pGravidade) {

    if (pGravidade.equalsIgnoreCase("leve")) {
        this.aPontuacao = 3;

    } else if (pGravidade.equalsIgnoreCase("media")) {
        this.aPontuacao = 4;

    } else if (pGravidade.equalsIgnoreCase("grave")) {
        this.aPontuacao = 5;

    } else if (pGravidade.equalsIgnoreCase("gravissima")) {
        this.aPontuacao = 7;
    }
}

    //Buscar Motorista pela CNH

    private static int buscarMotorista(ArrayList<Motorista> motoristas, String pCNH) {
        
        for (int i = 0; i < motoristas.size(); i++) { 
            //Metodo size() informa quantos elementos existem na lista
            
            if (motoristas.get(i).getCNH().equals(pCNH)) { 
                return i;
            }
        }
        return -1;//Retorna -1 se não encontrar o motorista
    }

    //Buscar Veiculo pela Placa

    private static int buscarVeiculos(ArrayList<veiculo> veiculos, String pPlaca) {

        for (int i = 0; i < veiculos.size(); i++) {
            
            if (veiculos.get(i).getPlaca().equals(pPlaca)) {
                return i;
            }
        }
        return -1;//Retorna -1 se não encontrar o veículo
    }

    //Consultar Multas

    public static void consultarQuantidadeMultas(

        ArrayList<Motorista> motoristas, 
        ArrayList<veiculo> veiculos, 
        int[][] matrizMultas) {

            for (int i = 0; i < matrizMultas.length; i++) {

                for (int j = 0; j < matrizMultas[i].length; j++) {
                    
                    if (matrizMultas[i][j] > 0) {
                        System.out.println("Motorista: " + motoristas.get(i).getCNH() 
                        + ", Veículo: " 
                        + veiculos.get(j).getPlaca() 
                        + ", Multas: " 
                        + matrizMultas[i][j]);
                    }
                }
            }
        }

        //Consultar dados das multas

        public static void consultarMultas(
        ArrayList<Multa> multas) {

        if (multas.isEmpty()) {
            System.out.println("Nenhuma multa cadastrada.");
            return;
        }

        // Percorre cada multa cadastrada na lista
        for (Multa multa : multas) {

        System.out.println("\n================================");
        System.out.println("        REGISTRO DE MULTA");
        System.out.println("================================");

        System.out.println("CNH: " + multa.getaMotorista().getCNH());

        System.out.println("Placa: " + multa.getaVeiculos().getPlaca());

        System.out.println("Gravidade: " + multa.getaGravidade().toUpperCase());

        System.out.println("Descrição: " + multa.getaDescricao());

        System.out.println("Data: " + multa.getaData().format(
        DateTimeFormatter.ofPattern("dd/MM/yyyy")
            ));

        System.out.printf("Valor: R$ %.2f%n", multa.getaValor());

        System.out.println("Pontuação: " + multa.getaPontuacao());

        System.out.println("================================");

        }
    }
    
    public static void excluirMulta(Scanner sc) {

        if (listaMultas.isEmpty()) {
            System.out.println("Nenhuma multa cadastrada.");
        }
    }

        //Cadastrar Multa

        public static void cadastrarMulta(
            ArrayList<Motorista> motoristas,
            ArrayList<veiculo> veiculos,
            ArrayList<Multa> multas,
            int[][] matrizMultas,
            String pCNH,
            String pPlaca,
            String pGravidade,
            String pDescricao,
            LocalDate pData,
            double pValor) {

            // Busca a posição do motorista e do veículo
            int indiceMotorista = buscarMotorista(motoristas, pCNH);
            int indiceVeiculo = buscarVeiculos(veiculos, pPlaca);

            // Verifica se ambos foram encontrados
            if (indiceMotorista != -1 && indiceVeiculo != -1) {

            // Verifica se a matriz comporta os índices
            if (indiceMotorista >= matrizMultas.length ||
            indiceVeiculo >= matrizMultas[indiceMotorista].length) {

            System.out.println(
                "Erro: Índices fora do tamanho da matriz de multas."
            );
            return;
        }

            // Cria uma multa com os dados informados
        Multa multa = new Multa(
            pGravidade,
            pDescricao,
            pData,
            pValor,
            motoristas.get(indiceMotorista),
            veiculos.get(indiceVeiculo)
        );

        // Adiciona a multa na lista
        multas.add(multa);

        // Incrementa a quantidade de multas na matriz
        matrizMultas[indiceMotorista][indiceVeiculo]++;

        System.out.println("Multa cadastrada com sucesso!");

    } else {
        System.out.println("Motorista ou veículo não encontrado.");
    }
        }
}