//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        String nomePessoa = "fulano";
        int idadePessoa = 20;
        double salarioMensal = 4500.25;
        double mesesTrabalhados = 12.0;
        int produtosComprados = 5;
        double salarioAnualBruto = mesesTrabalhados * salarioMensal;
        double salarioAnualLiquido = salarioAnualBruto - 2000.0;
        double valorMedioGastoEmProdutos = (250 + 100 + 800 + 2000 + 900) / produtosComprados;
        String nomeESalarioLiquido = "Olá " + nomePessoa + " seu salario desse ano é " + salarioAnualLiquido;
        System.out.println("nome"+ nomePessoa);
        System.out.println("idade " + idadePessoa);
        System.out.println("salario mensal " + salarioMensal);
        System.out.println("meses que trabalhou " + mesesTrabalhados);
        System.out.println("quantidade que comprou " + produtosComprados);
        System.out.println("salario anual bruto " + salarioAnualBruto);
        System.out.println("salario anual liquido " + salarioAnualLiquido);
        System.out.println("valor medio dos produtos comprados " + valorMedioGastoEmProdutos);
        System.out.println("mensagem personalizada " + nomeESalarioLiquido);


    }
}