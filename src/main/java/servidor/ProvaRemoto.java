package servidor;

import dao.ProvaDAO;
import entidade.ProvaUsuario;
import middleware.ProvaInterface;

import java.io.*;
import java.rmi.server.UnicastRemoteObject;
import java.rmi.RemoteException;
import java.util.Arrays;
import java.util.Map;

public class ProvaRemoto extends UnicastRemoteObject implements ProvaInterface {

    public ProvaRemoto() throws RemoteException {
        super();
    }

    @Override
    public int corrigirProva(String nomeArquivo, String nomeUsuario) throws RemoteException {
        StringBuilder conteudo = new StringBuilder();
        try (BufferedReader br = new BufferedReader(new FileReader(nomeArquivo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                conteudo.append(linha).append("\n");
            }
        } catch (IOException e) {
            System.out.println("Erro lendo arquivo de prova: " + e.getMessage());
            e.printStackTrace();
            return -1;
        }
        return corrigirProvaComConteudo(conteudo.toString(), nomeUsuario);
    }

    @Override
    public int corrigirProvaComConteudo(String conteudo, String nomeUsuario) throws RemoteException {
        String[] respostasUsuario = new String[5];

        try (BufferedReader br = new BufferedReader(new StringReader(conteudo))) {
            String linha;
            while ((linha = br.readLine()) != null) {
                String[] partes = linha.split("-");
                if (partes.length < 2) continue;
                try {
                    int questao = Integer.parseInt(partes[0].trim());
                    if (questao >= 1 && questao <= 5) {
                        respostasUsuario[questao - 1] = partes[1].trim();
                    }
                } catch (NumberFormatException ignored) {
                }
            }
        } catch (IOException e) {
            System.out.println("Erro ao processar conteúdo da prova: " + e.getMessage());
            e.printStackTrace();
            return -1;
        }

        System.out.println("Corrigindo prova de: " + nomeUsuario);
        System.out.println("Conteúdo recebido:\n" + conteudo);
        System.out.println("Respostas do usuário: " + Arrays.toString(respostasUsuario));

        ProvaDAO dao = new ProvaDAO();
        Map<Integer, String> gabarito = dao.buscarGabarito();

        if (gabarito.isEmpty()) {
            System.out.println("Gabarito vazio. Verifique se a tabela foi populada.");
        }

        int nota = 0;
        for (int i = 0; i < 5; i++) {
            String correta = gabarito.get(i + 1);
            String resposta = respostasUsuario[i];
            if (resposta != null && correta != null &&
                resposta.equalsIgnoreCase(correta)) {
                nota++;
            }
        }

        ProvaUsuario usuario = new ProvaUsuario(nomeUsuario, respostasUsuario);
        usuario.setNota(nota);

        System.out.println("Nota calculada para " + nomeUsuario + ": " + nota);

        dao.salvarRespostas(usuario.getNome(), usuario.getRespostas(), usuario.getNota());

        StringBuilder resultadoTexto = new StringBuilder();
        resultadoTexto.append("Nome: ").append(usuario.getNome()).append("\n");
        resultadoTexto.append("Nota: ").append(usuario.getNota()).append(" / 5\n");
        resultadoTexto.append("Respostas:\n");
        String[] respostas = usuario.getRespostas();
        for (int i = 0; i < respostas.length; i++) {
            resultadoTexto.append("Q").append(i + 1).append(": ")
                          .append(respostas[i] == null ? "" : respostas[i]).append("\n");
        }

        try {
            File resultadoArquivo = new File("resultado_" + nomeUsuario + ".txt");
            try (BufferedWriter writer = new BufferedWriter(new FileWriter(resultadoArquivo))) {
                writer.write(resultadoTexto.toString());
            }
            System.out.println("Arquivo de resultado salvo: " + resultadoArquivo.getAbsolutePath());
        } catch (IOException e) {
            System.out.println("Erro ao salvar arquivo de resultado: " + e.getMessage());
            e.printStackTrace();
        }

        return nota;
    }
}
