package exercicioVeiculos;

public class Carro extends Veiculo {

    public Carro(String cor, String marca, String modelo) {
        super(cor, marca, modelo);
    }

    @Override
    public void iniciar() {
        super.iniciar();
        System.out.println("Vrum STUTUTUTUTU STUTUTTUTU");
    }


}
