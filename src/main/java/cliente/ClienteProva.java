package cliente;

import middleware.ProvaInterface;

import javax.swing.*;
import java.awt.*;
import java.io.IOException;
import java.rmi.Naming;

public class ClienteProva {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(ClienteProva::mostrarInterface);
    }

    public static void mostrarInterface() {
        JFrame frame = new JFrame("Correção de Prova");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(400, 350);
        frame.setLayout(new GridBagLayout());

        GridBagConstraints c = new GridBagConstraints();
        c.insets = new Insets(6, 6, 6, 6);
        c.fill = GridBagConstraints.HORIZONTAL;
        c.gridx = 0;
        c.gridy = 0;
        frame.add(new JLabel("Nome do usuário:"), c);
        c.gridx = 1;
        JTextField nomeField = new JTextField(15);
        frame.add(nomeField, c);

        JTextField[] campos = new JTextField[5];
        for (int i = 0; i < 5; i++) {
            c.gridx = 0;
            c.gridy = i + 1;
            frame.add(new JLabel("Questão " + (i + 1) + ":"), c);
            c.gridx = 1;
            campos[i] = new JTextField(2);
            frame.add(campos[i], c);
        }

        c.gridx = 0;
        c.gridy = 6;
        c.gridwidth = 2;
        JButton enviar = new JButton("Enviar e Corrigir");
        frame.add(enviar, c);

        JTextArea resultadoArea = new JTextArea(4, 30);
        resultadoArea.setEditable(false);
        JScrollPane scroll = new JScrollPane(resultadoArea);
        c.gridy = 7;
        frame.add(scroll, c);

        enviar.addActionListener(e -> {
            String nome = nomeField.getText().trim();
            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Informe o nome do usuário.", "Erro", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String[] respostas = new String[5];
            for (int i = 0; i < 5; i++) {
                String r = campos[i].getText().trim();
                if (!r.isEmpty()) {
                    if (!r.matches("(?i)[A-E]")) {
                        JOptionPane.showMessageDialog(frame,
                                "Resposta da questão " + (i + 1) + " inválida. Use A, B, C, D ou E.",
                                "Erro", JOptionPane.ERROR_MESSAGE);
                        return;
                    }
                    respostas[i] = r.toUpperCase();
                } else {
                    respostas[i] = "";
                }
            }

            String conteudo = ClienteUtils.montarConteudoProva(respostas);
            try {
                String nomeArquivo = "respostas_" + nome + ".txt";
                ClienteUtils.salvarEmArquivo(nomeArquivo, conteudo);
                System.out.println("Arquivo com respostas salvo no cliente: " + nomeArquivo);
            } catch (IOException ex) {
                ex.printStackTrace();
                resultadoArea.setText("Erro ao salvar respostas em arquivo: " + ex.getMessage());
                return;
            }

            try {
                ProvaInterface stub = (ProvaInterface) Naming.lookup("rmi://localhost/ProvaService");
                int nota = stub.corrigirProvaComConteudo(conteudo, nome);
                resultadoArea.setText("Usuário: " + nome + "\nNota: " + nota + " / 5");
            } catch (Exception ex) {
                ex.printStackTrace();
                resultadoArea.setText("Erro ao conectar com o servidor: " + ex.getMessage());
            }
        });

        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}
