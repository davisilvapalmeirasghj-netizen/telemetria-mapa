package telemetria;

public class BicicletaEletrica extends Veiculo {

    private double limiteVelocidadeAssistida;

    public BicicletaEletrica(int idVeiculo, String modelo,
                             double capacidadeCarga, double autonomiaBateria,
                             double limiteVelocidadeAssistida) {
        this.idVeiculo = idVeiculo;
        this.modelo = modelo;
        this.capacidadeCarga = capacidadeCarga;
        this.limiteVelocidadeAssistida = limiteVelocidadeAssistida;
        setAutonomiaBateria(autonomiaBateria);
    }

    // bicicleta: 0.2 ponto percentual de bateria por km
    @Override
    public void registrarViagem(double distancia) {
        double novaBateria = getAutonomiaBateria() - (distancia * 0.2);
        setAutonomiaBateria(novaBateria);
        System.out.println("Bicicleta " + modelo + " (assistencia ate "
                + limiteVelocidadeAssistida + " km/h) percorreu " + distancia
                + " km. Bateria restante: " + getAutonomiaBateria() + "%");
    }
}
