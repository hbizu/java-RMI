package cliente;

import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

public class ClienteUtils {

    public static String montarConteudoProva(String[] respostas) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < respostas.length; i++) {
            String resp = respostas[i];
            if (resp == null || resp.isBlank()) {
                continue;
            }
            sb.append((i + 1)).append("-").append(resp.toUpperCase().trim()).append("\n");
        }
        return sb.toString();
    }

    public static File salvarEmArquivo(String nomeArquivo, String conteudo) throws IOException {
        File file = new File(nomeArquivo);
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(file))) {
            bw.write(conteudo);
        }
        return file;
    }
}
