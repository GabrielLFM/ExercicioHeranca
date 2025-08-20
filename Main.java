package exercicioVeiculos;

public class Main {
    public static void main(String[] args) {

        Carro car = new Carro("Laranja","Toyota","Supra MK4");

        System.out.println("Carro: " + car.getModelo() +", Marca: " + car.getMarca() +", Cor: " + car.getCor());
        car.iniciar();

    }
}
