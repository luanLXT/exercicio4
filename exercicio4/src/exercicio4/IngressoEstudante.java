package exercicio4;

public class IngressoEstudante extends Ingresso {
    private String instituicaoEnsino;

    public String getInstituicaoEnsino() {
        return instituicaoEnsino;
    }

    public void setInstituicaoEnsino(String instituicaoEnsino) {
        this.instituicaoEnsino = instituicaoEnsino;
    }

    @Override
    public double calcularValorFinal() {
        double valoBase = getValor();
        return valoBase - (valoBase / 2);
    }
}