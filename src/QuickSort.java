import java.util.List;

public class QuickSort {

    public static void ordenar(List<Predio> lista, int campo) {

        if (lista == null || lista.size() <= 1) {
            return;
        }

        quickSort(lista, 0, lista.size() - 1, campo);
    }

    private static void quickSort(
            List<Predio> lista,
            int izquierda,
            int derecha,
            int campo) {

        int i = izquierda;
        int j = derecha;

        String pivote =
                lista.get((izquierda + derecha) / 2)
                        .getValorPorCampo(campo)
                        .toLowerCase();

        while (i <= j) {

            while (lista.get(i)
                    .getValorPorCampo(campo)
                    .toLowerCase()
                    .compareTo(pivote) < 0) {

                i++;
            }

            while (lista.get(j)
                    .getValorPorCampo(campo)
                    .toLowerCase()
                    .compareTo(pivote) > 0) {

                j--;
            }

            if (i <= j) {

                Predio temp = lista.get(i);
                lista.set(i, lista.get(j));
                lista.set(j, temp);

                i++;
                j--;
            }
        }

        if (izquierda < j) {

            quickSort(
                    lista,
                    izquierda,
                    j,
                    campo
            );
        }

        if (i < derecha) {

            quickSort(
                    lista,
                    i,
                    derecha,
                    campo
            );
        }
    }
}