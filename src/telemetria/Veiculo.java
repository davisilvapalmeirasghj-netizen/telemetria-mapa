package telemetria;

public abstract class Veiculo {

    protected int idVeiculo;
    protected String modelo;
    protected double capacidadeCarga;

    // so pode ser alterado pelo setter, que faz a validacao
    private double autonomiaBateria;

    public Veiculo() {
        idVeiculo = 0;
        modelo = "";
        capacidadeCarga = 0.0;
        autonomiaBateria = 0.0;
    }

    public double getAutonomiaBateria() {
        return autonomiaBateria;
    }

    public void setAutonomiaBateria(double bateria) {
        if (bateria < 0.0 || bateria > 100.0) {
            autonomiaBateria = 0.0;
        } else {
            autonomiaBateria = bateria;
        }
    }

    public abstract void registrarViagem(double distancia);
}
