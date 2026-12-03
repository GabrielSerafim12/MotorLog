package Model;

public class moto extends veiculo {

    private String aCilindrada;
    private String aCategoria_Moto;
    private String aPartida_Eletrica;

    //-------------------------------------------------------------------------------

    public moto(String pCilindrada, String pCategoria_Moto, String pPartida_Eletrica, String pMarca, String pModelo, String pPlaca, String pAno, String pCambio, String pCombustivel, String pCor) {
        super(pMarca, pModelo, pPlaca, pAno, pCambio, pCombustivel, pCor);
        this.aCilindrada = pCilindrada;
        this.aCategoria_Moto = pCategoria_Moto;
        this.aPartida_Eletrica = pPartida_Eletrica;
    }

    public String getCilindrada() {
        return aCilindrada;
    }

    public void setCilindrada(String pCilindrada) {
        this.aCilindrada = pCilindrada;
    }

    public String getCategoria_Moto() {
        return aCategoria_Moto;
    }

    public void setCategoria_Moto(String pCategoria_Moto) {
        this.aCategoria_Moto = pCategoria_Moto;
    }

    public String getPartida_Eletrica() {
        return aPartida_Eletrica;
    }

    public void setPartida_Eletrica(String pPartida_Eletrica) {
        this.aPartida_Eletrica = pPartida_Eletrica;
    }

    public String ShowCilindrada(){
        return aCilindrada;
    }

    public String ShowMoto_Categoria(){
        return aCategoria_Moto;
    }

    public String ShowPartida_Eletrica(){
        return aPartida_Eletrica;
    }

    public String ShowMoto(){
        String msg;
        msg = "";
        for(int i = 1; i <= veiculo.carList.size(); i++){
            msg += i + "\nMarca: " + ShowMarca() + "\nModelo: " + ShowModelo() + "\nPlaca: " + ShowPlaca() + "\nAno: " + ShowAno() + "\nCambio: " + ShowCambio() + "\nCombustivel: " + ShowCombustivel() + "\nCor: " + ShowCor() + "\nCilindrada: " + ShowCilindrada() + "\nCategoria da Moto: " + ShowMoto_Categoria() + "\nPartida Eletrica: " + ShowPartida_Eletrica() + "\n\n";
        }
        return msg;
    }

}
