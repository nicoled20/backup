package arquivo;

import model.Prateleira;
import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoPrateleira {

    private static final String ARQUIVO = "prateleiras.txt";

    // Salva uma nova prateleira no fim do arquivo TXT
    public static void salvarPrateleira(Prateleira prateleira) {
        try {
            FileWriter fw = new FileWriter(ARQUIVO, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(prateleira.toString());
            bw.newLine();

            bw.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Lê todas as prateleiras salvas no TXT
    public static List<Prateleira> listarPrateleiras() {
        List<Prateleira> prateleiras = new ArrayList<>();
        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            return prateleiras;
        }

        try {
            BufferedReader br = new BufferedReader(new FileReader(arquivo));
            String linha;

            while ((linha = br.readLine()) != null) {
                linha = linha.trim();
                if (!linha.isEmpty()) {
                    prateleiras.add(new Prateleira(linha));
                }
            }

            br.close();
        } catch (Exception e) {
            e.printStackTrace();
        }

        return prateleiras;
    }
}