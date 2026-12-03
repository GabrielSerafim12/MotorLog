package Model;

public class caminhao extends veiculo{

    private String aClassCaminhao;
    private String aQntEixos;
    private String aQntCarga;

    //-------------------------------------------------------------------------------

    public caminhao(String pClassCaminhao, String pQntEixos, String pQntCarga, String pMarca, String pModelo, String pPlaca, String pAno, String pCambio, String pCombustivel, String pCor) {
        super(pMarca, pModelo, pPlaca, pAno, pCambio, pCombustivel, pCor);
        this.aClassCaminhao = pClassCaminhao;
        this.aQntEixos = pQntEixos;
        this.aQntCarga = pQntCarga;
    }

    public String getClassCaminhao() {
        return aClassCaminhao;
    }

    public void setClassCaminhao(String pClassCaminhao) {
        this.aClassCaminhao = pClassCaminhao;
    }

    public String getQntEixos() {
        return aQntEixos;
    }

    public void setQntEixos(String pQntEixos) {
        this.aQntEixos = pQntEixos;
    }

    public String getQntCarga() {
        return aQntCarga;
    }

    public void setQntCarga(String pQntCarga) {
        this.aQntCarga = pQntCarga;
    }

    public String ShowClassCaminhao(){
        return aClassCaminhao;
    }

    public String ShowEixos(){
        return aQntEixos;
    }

    public String ShowCarga(){
        return aQntCarga;
    }

    public String ShowCaminhao(){
        String msg;

        msg = "";
        for(int i = 1; i <= veiculo.carList.size(); i++){
            msg += i + "\nMarca: " + ShowMarca() + "\nModelo: " + ShowModelo() + "\nPlaca: " + ShowPlaca() + "\nAno: " + ShowAno() + "\nCambio: " + ShowCambio() + "\nCombustivel: " + ShowCombustivel() + "\nCor: " + ShowCor() + "\nClassificação: " + ShowClassCaminhao() + "\nEixos" + ShowEixos() + "\nCarga:" + ShowCarga() + "\n\n";
        }
        return msg;
    }

}