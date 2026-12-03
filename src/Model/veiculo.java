package Model;

import java.util.ArrayList;
import java.util.Scanner;

public class veiculo {

    public static ArrayList<carro> carList = new ArrayList<>();

    public static ArrayList<caminhao> caminhaoList = new ArrayList<>();

    public static ArrayList<moto> motoList = new ArrayList<>();

    private String aMarca;
    private String aModelo;
    private String aPlaca;
    private String aAno;
    private String aCambio;
    private String aCombustivel;
    private String aCor;

    // -------------------------------------------------------------------------------

    public veiculo(String pMarca, String pModelo, String pPlaca, String pAno, String pCambio, String pCombustivel,
            String pCor) {
        this.aMarca = pMarca;
        this.aModelo = pModelo;
        this.aPlaca = pPlaca;
        this.aAno = pAno;
        this.aCambio = pCambio;
        this.aCombustivel = pCombustivel;
        this.aCor = pCor;
    }

    public String getMarca() {
        return aMarca;
    }

    public void setMarca(String pMarca) {
        this.aMarca = pMarca;
    }

    public String getModelo() {
        return aModelo;
    }

    public void setModelo(String pModelo) {
        this.aModelo = pModelo;
    }

    public String getPlaca() {
        return aPlaca;
    }

    public void setPlaca(String pPlaca) {
        this.aPlaca = pPlaca;
    }

    public String getAno() {
        return aAno;
    }

    public void setAno(String pAno) {
        this.aAno = pAno;
    }

    public String getCambio() {
        return aCambio;
    }

    public void setCambio(String pCambio) {
        this.aCambio = pCambio;
    }

    public String getCombustivel() {
        return aCombustivel;
    }

    public void setCombustivel(String pCombustivel) {
        this.aCombustivel = pCombustivel;
    }

    public String getCor() {
        return aCor;
    }

    public void setCor(String pCor) {
        this.aCor = pCor;
    }

    public String ShowMarca() {
        return aMarca;
    }

    public String ShowModelo() {
        return aModelo;
    }

    public String ShowPlaca() {
        return aPlaca;
    }

    public String ShowAno() {
        String msg;
        msg = "" + aAno;
        return msg;
    }

    public String ShowCambio() {
        return aCambio;
    }

    public String ShowCombustivel() {
        return aCombustivel;
    }

    public String ShowCor() {
        return aCor;
    }

    public static void AdicionarVeiculo(Scanner scan) {
        try {
            System.out.print("|--------------------------------------|\n" +
                    "| Qual veiculo você deseja cadastrar ? |\n" +
                    "|                                      |\n" +
                    "| 1 - Carro                            |\n" +
                    "| 2 - Caminhão                         |\n" +
                    "| 3 - Moto                             |\n" +
                    "|                                      |\n" +
                    "|--------------------------------------|\n\n" +

                    "Digite a opção desejada: ");

            int escolhaVeiculo = scan.nextInt();

            System.out.println();

            switch (escolhaVeiculo) {
                case 1:
                    scan.nextLine();
                    System.out.print("Marca: ");
                    String marcaCarro = scan.nextLine();
                    System.out.print("Modelo: ");
                    String modeloCarro = scan.nextLine();
                    System.out.print("Placa: ");
                    String placaCarro = scan.nextLine();
                    System.out.print("Ano: ");
                    String anoCarro = scan.nextLine();
                    System.out.print("Cambio: ");
                    String cambioCarro = scan.nextLine();
                    System.out.print("Combustivel: ");
                    String combustivelCarro = scan.nextLine();
                    System.out.print("Cor: ");
                    String corCarro = scan.nextLine();
                    System.out.print("Quantidade de Portas: ");
                    String qntPortasCarro = scan.nextLine();
                    System.out.print("Quantidade de Passageiros: ");
                    String qntPassageirosCarro = scan.nextLine();
                    System.out.print("Categoria do Carro: ");
                    String catCarro = scan.nextLine();
                    carro novoCarro = new carro(
                            qntPortasCarro,
                            catCarro,
                            qntPassageirosCarro,
                            marcaCarro,
                            modeloCarro,
                            placaCarro,
                            anoCarro,
                            cambioCarro,
                            combustivelCarro,
                            corCarro);
                    carList.add(novoCarro);
                    break;
                case 2:
                    scan.nextLine();
                    System.out.print("Marca: ");
                    String marcaCaminhao = scan.nextLine();
                    System.out.print("Modelo: ");
                    String modeloCaminhao = scan.nextLine();
                    System.out.print("Placa: ");
                    String placaCaminhao = scan.nextLine();
                    System.out.print("Ano: ");
                    String anoCaminhao = scan.nextLine();
                    System.out.print("Cambio: ");
                    String cambioCaminhao = scan.nextLine();
                    System.out.print("Combustivel: ");
                    String combustivelCaminhao = scan.nextLine();
                    System.out.print("Cor: ");
                    String corCaminhao = scan.nextLine();
                    System.out.print("Classificação do Caminhão: ");
                    String classCaminhao = scan.nextLine();
                    System.out.print("Quantidade de Eixos: ");
                    String qntEixos = scan.nextLine();
                    System.out.print("Quantidade de Carga: ");
                    String qntCarga = scan.nextLine();
                    caminhao novoCaminhao = new caminhao(
                            classCaminhao,
                            qntEixos,
                            qntCarga,
                            marcaCaminhao,
                            modeloCaminhao,
                            placaCaminhao,
                            anoCaminhao,
                            cambioCaminhao,
                            combustivelCaminhao,
                            corCaminhao);
                    caminhaoList.add(novoCaminhao);
                    break;
                case 3:
                    scan.nextLine();
                    System.out.print("Marca: ");
                    String marcaMoto = scan.nextLine();
                    System.out.print("Modelo: ");
                    String modeloMoto = scan.nextLine();
                    System.out.print("Placa: ");
                    String placaMoto = scan.nextLine();
                    System.out.print("Ano: ");
                    String anoMoto = scan.nextLine();
                    System.out.print("Cambio: ");
                    String cambioMoto = scan.nextLine();
                    System.out.print("Combustivel: ");
                    String combustivelMoto = scan.nextLine();
                    System.out.print("Cor: ");
                    String corMoto = scan.nextLine();
                    System.out.print("Cilindradas: ");
                    String motoCilindradas = scan.nextLine();
                    System.out.print("Categoria: ");
                    String catMoto = scan.nextLine();
                    System.out.print("Partida Eletrica: ");
                    String partidaEletrica = scan.nextLine();
                    moto novaMoto = new moto(
                            motoCilindradas,
                            catMoto,
                            partidaEletrica,
                            marcaMoto,
                            modeloMoto,
                            placaMoto,
                            anoMoto,
                            cambioMoto,
                            combustivelMoto,
                            corMoto);
                    motoList.add(novaMoto);
                    break;
                default:
                    System.out.print("");
            }
        } catch (Exception e) {

            System.out.println("Erro: " + e.getMessage());

        }
    }
}