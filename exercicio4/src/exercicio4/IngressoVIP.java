package exercicio4;

public class IngressoVIP extends Ingresso{
    private String areaVIP;

    public String getAreaVIP() {
        return areaVIP;
    }

    public void setAreaVIP(String areaVIP) {
        this.areaVIP = areaVIP;
    }

    @Override
    public double calcularValorFinal() {
        double valorBase = getValor();
        return  valorBase + 100;
    }
}
