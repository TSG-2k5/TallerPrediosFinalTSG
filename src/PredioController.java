import java.io.BufferedReader;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.List;
import javax.swing.JOptionPane;

public class PredioController {

    private List<Predio> predios;

    public PredioController() {

        predios = new ArrayList<>();
    }

    public void cargarArchivo(String ruta) {

        try {

            BufferedReader br =
                    new BufferedReader(
                            new FileReader(ruta));

            String linea;

            br.readLine();

            while ((linea = br.readLine()) != null) {

                String[] datos = linea.split(",");

                if (datos.length >= 4) {

                    predios.add(
                            new Predio(
                                    datos[0].trim(),
                                    datos[1].trim(),
                                    datos[2].trim(),
                                    datos[3].trim()
                            )
                    );
                }
            }

            br.close();

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                    null,
                    "Error cargando archivo:\n"
                            + e.getMessage()
            );
        }
    }

    public List<Predio> buscar(
            int campo,
            String criterio) {

        QuickSort.ordenar(
                predios,
                campo
        );

        return BusquedaBinaria.buscar(
                predios,
                criterio,
                campo
        );
    }

    public int cantidadRegistros() {

        return predios.size();
    }

    public List<Predio> getPredios() {

        return predios;
    }
}