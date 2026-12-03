package Model;

public class carro extends veiculo {

    private String aQnt_Portas;
    private String aQnt_Passageiros;
    private String aCategoria_Carro;

    //-------------------------------------------------------------------------------

    public carro(String pQnt_Portas, String pCategoria_Carro, String pQnt_Passageiros, String pMarca, String pModelo, String pPlaca, String pAno, String pCambio, String pCombustivel, String pCor){
        super(pMarca, pModelo, pPlaca, pAno, pCambio, pCombustivel, pCor);
        this.aQnt_Portas = pQnt_Portas;
        this.aCategoria_Carro = pCategoria_Carro;
        this.aQnt_Passageiros = pQnt_Passageiros;
    }

    public String getQnt_Portas() {
        return aQnt_Portas;
    }

    public void setQnt_Portas(String pQnt_Portas) {
        this.aQnt_Portas = pQnt_Portas;
    }

    public String getQnt_Passageiros() {
        return aQnt_Passageiros;
    }

    public void setQnt_Passageiros(String pQnt_Passageiros) {
        this.aQnt_Passageiros = pQnt_Passageiros;
    }

    public String getCategoria_Carro() {
        return aCategoria_Carro;
    }

    public void setCategoria_Carro(String pCategoria_Carro) {
        this.aCategoria_Carro = pCategoria_Carro;
    }
    
    public String ShowPortas(){
        return aQnt_Portas;
    }

    public String ShowPassageiros(){
        return aQnt_Passageiros;
    }

    public String ShowCarro_Categoria(){
        return aCategoria_Carro;
    }

    public String ShowCarro(){
        String msg;
        msg = "";
        for(int i = 1; i <= veiculo.carList.size(); i++){
            msg += i + "\nMarca: " + ShowMarca() + "\nModelo: " + ShowModelo() + "\nPlaca: " + ShowPlaca() + "\nAno: " + ShowAno() + "\nCambio: " + ShowCambio() + "\nCombustivel: " + ShowCombustivel() + "\nCor: " + ShowCor() + "\nNumero de Portas: " + ShowPortas() + "\nQuantidade de Passageiros: " + ShowPassageiros() + "\nCategoria do Carro: " + ShowCarro_Categoria() + "\n\n";
        }
        return msg;
    }
    
}