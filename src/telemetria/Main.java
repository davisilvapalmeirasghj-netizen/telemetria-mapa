package telemetria;

public class Main {

    public static void main(String[] args) {
        VanEletrica van = new VanEletrica(101, "Cargo EV 1200", 1200.0,
                100.0, "ECO2A26");
        BicicletaEletrica bicicleta = new BicicletaEletrica(201,
                "Entrega E25", 40.0, 100.0, 25.0);

        van.registrarViagem(50.0);
        bicicleta.registrarViagem(50.0);

        System.out.println();
        System.out.println("Nivel final de bateria da van: "
                + van.getAutonomiaBateria() + "%");
        System.out.println("Nivel final de bateria da bicicleta: "
                + bicicleta.getAutonomiaBateria() + "%");
    }
}
