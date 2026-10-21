import model.CompanhiaEstadual;
import model.EmpresaPrivada;
import model.CooperativaComunitaria;
import model.IFornecedorAgua;

public class Main {

    public static void main(String[] args) {

        IFornecedorAgua[] fornecedores = {
                new CompanhiaEstadual(
                        "Companhia Estadual de Agua",
                        "12345678000195",
                        "81999999999",
                        "Recife - Pernambuco"
                ),

                new EmpresaPrivada(
                        "Agua Privada PE",
                        "12345678000196",
                        "81333333333",
                        "Olinda - Pernambuco"
                ),

                new CooperativaComunitaria(
                        "Cooperativa Agua Comunitaria",
                        "12345678000197",
                        "81777777777",
                        "Caruaru - Pernambuco"
                )
        };

        for (IFornecedorAgua fornecedor : fornecedores) {
            System.out.println("\n==============================");

            fornecedor.captar(1000);
            fornecedor.reservar(500);
            fornecedor.distribuir(200);

            System.out.println(fornecedor.avaliar());
        }


    }
}
