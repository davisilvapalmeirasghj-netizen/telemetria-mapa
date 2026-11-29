package telemetria;

public class VanEletrica extends Veiculo {

    private String placaIdentificacao;

    public VanEletrica(int idVeiculo, String modelo, double capacidadeCarga,
                       double autonomiaBateria, String placaIdentificacao) {
        this.idVeiculo = idVeiculo;
        this.modelo = modelo;
        this.capacidadeCarga = capacidadeCarga;
        this.placaIdentificacao = placaIdentificacao;
        setAutonomiaBateria(autonomiaBateria);
    }

    // van: 0.5 ponto percentual de bateria por km
    @Override
    public void registrarViagem(double distancia) {
        double novaBateria = getAutonomiaBateria() - (distancia * 0.5);
        setAutonomiaBateria(novaBateria);
        System.out.println("Van " + modelo + " (placa " + placaIdentificacao
                + ") percorreu " + distancia + " km. Bateria restante: "
                + getAutonomiaBateria() + "%");
    }
}
