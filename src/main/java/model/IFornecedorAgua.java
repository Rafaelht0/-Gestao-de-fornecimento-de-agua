package model;

public interface IFornecedorAgua {
    void captar(double volume);
    void reservar(double volume);
    void distribuir(double volume);
    String avaliar();
}