import java.util.ArrayList;
import java.util.List;

public class BusquedaBinaria {

    public static List<Predio> buscar(
            List<Predio> lista,
            String criterio,
            int campo) {

        List<Predio> resultados =
                new ArrayList<>();

        criterio = criterio.toLowerCase();

        int inicio = 0;
        int fin = lista.size() - 1;
        int encontrado = -1;

        while (inicio <= fin) {

            int medio = (inicio + fin) / 2;

            String valor =
                    lista.get(medio)
                            .getValorPorCampo(campo)
                            .toLowerCase();

            if (valor.startsWith(criterio)) {

                encontrado = medio;
                break;
            }

            if (valor.compareTo(criterio) < 0) {

                inicio = medio + 1;

            } else {

                fin = medio - 1;
            }
        }

        if (encontrado == -1) {

            return resultados;
        }

        int i = encontrado;

        while (i >= 0 &&
                lista.get(i)
                        .getValorPorCampo(campo)
                        .toLowerCase()
                        .startsWith(criterio)) {

            i--;
        }

        i++;

        while (i < lista.size() &&
                lista.get(i)
                        .getValorPorCampo(campo)
                        .toLowerCase()
                        .startsWith(criterio)) {

            resultados.add(
                    lista.get(i)
            );

            i++;
        }

        return resultados;
    }
}