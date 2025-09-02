package exercicio4;

public class Principal {

	public static void main(String[] args) {

        IngressoCortesia i1 = new IngressoCortesia();
        i1.setPatrocinador("CEUB");
        i1.setData("15/09/2025");
        i1.setLocal("CEUB Taguatinga Norte");
        i1.setValor(150);

        System.out.printf("Data: " + i1.getData() + "\nLocal: " + i1.getLocal() + "\nValor: " + i1.getValor() + "\nPreço Final: " + i1.calcularValorFinal() + "\nPatrocinador: " + i1.getPatrocinador() + "\n\n");

        IngressoVIP i2 = new IngressoVIP();
        i2.setAreaVIP("CEUB - Passarela");
        i2.setData("15/09/2025");
        i2.setLocal("CEUB Taguatinga Norte");
        i2.setValor(150);

        System.out.printf("Data: " + i2.getData() + "\nLocal: " + i2.getLocal() + "\nValor: " + i2.getValor() + "\nPreço Final: " + i2.calcularValorFinal() + "\nArea VIP" + i2.getAreaVIP() + "\n\n" );

        IngressoEstudante i3 = new IngressoEstudante();
        i3.setInstituicaoEnsino("UniCEUB");
        i3.setData("15/09/2025");
        i3.setLocal("CEUB Taguatinga Norte");
        i3.setValor(150);

        System.out.printf("Data: " + i3.getData() + "\nLocal: " + i3.getLocal() + "\nValor: " + i3.getValor() + "\nPreço Final: " + i3.calcularValorFinal() + "\nInstituição de Ensino: " + i3.getInstituicaoEnsino() + "\n\n" );

    }

}
