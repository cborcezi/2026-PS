
/*
 * Disciplina: 2026-PS
 * Projeto   : bibliotech
 * Arquivo   : TelaLeitores.java
 * Autor     : Cauã Borcezi Ferreira
 * Descricao : a janela de leitores: cadastra e lista (Aula 48).
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class TelaLeitores extends JFrame {

    private final LeitorDAO dao = new LeitorDAO();

    private final Color verde = new Color(0, 120, 45);
    private final Color fundo = new Color(35, 39, 42);
    private final Color grafite = new Color(55, 60, 65);
    private final Color branco = new Color(255, 255, 255);
    private final Color corCampo = new Color(75, 82, 87);

    private final Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 15);

    private final Font fonteNegrito = new Font("Segoe UI", Font.BOLD, 14);

    private final DefaultTableModel modelo;

    private final JTextField campoNome = new JTextField(18);
    private final JTextField campoMatricula = new JTextField(10);
    private final JTextField campoLimite = new JTextField("3", 3);

    private final JLabel status = new JLabel("Pronto.", JLabel.CENTER);

    public TelaLeitores() {

        setTitle("BiblioTech - Leitores");
        setSize(820, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(fundo);

        ((JPanel) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(
                        10, 10, 10, 10));

        modelo = new DefaultTableModel(
                new Object[] { "ID", "Nome", "Matrícula", "Limite" }, 0) {
            @Override
            public boolean isCellEditable(int linha, int coluna) {
                return false;
            }
        };

        JTable tabela = new JTable(modelo);

        tabela.setFont(fontePadrao);
        tabela.setBackground(grafite);
        tabela.setForeground(branco);
        tabela.setGridColor(new Color(80, 85, 90));
        tabela.setRowHeight(26);
        tabela.setSelectionBackground(verde);
        tabela.setSelectionForeground(branco);

        tabela.getTableHeader().setFont(fonteNegrito);
        tabela.getTableHeader().setBackground(verde);
        tabela.getTableHeader().setForeground(branco);
        tabela.getTableHeader().setPreferredSize(
                new Dimension(0, 32));

        DefaultTableCellRenderer centralizador = new DefaultTableCellRenderer();

        centralizador.setHorizontalAlignment(
                SwingConstants.CENTER);

        tabela.setDefaultRenderer(Object.class, centralizador);

        JScrollPane scroll = new JScrollPane(tabela);
        scroll.getViewport().setBackground(grafite);
        scroll.setBorder(
                BorderFactory.createLineBorder(
                        new Color(0, 90, 35)));

        add(scroll, BorderLayout.CENTER);

        JPanel formulario = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 10));

        formulario.setBackground(fundo);

        JButton botaoCadastrar = new JButton("Cadastrar leitor");

        JLabel labelNome = new JLabel("Nome:");
        JLabel labelMatricula = new JLabel("Matrícula:");
        JLabel labelLimite = new JLabel("Limite:");

        JLabel[] labels = {
                labelNome, labelMatricula, labelLimite
        };

        for (JLabel label : labels) {
            label.setFont(fonteNegrito);
            label.setForeground(branco);
        }

        JTextField[] campos = {
                campoNome, campoMatricula, campoLimite
        };

        for (JTextField campo : campos) {
            campo.setFont(fontePadrao);
            campo.setHorizontalAlignment(
                    JTextField.CENTER);
            campo.setBackground(corCampo);
            campo.setForeground(branco);
            campo.setCaretColor(branco);
        }

        botaoCadastrar.setFont(fonteNegrito);
        botaoCadastrar.setBackground(verde);
        botaoCadastrar.setForeground(branco);
        botaoCadastrar.setFocusPainted(false);
        botaoCadastrar.setOpaque(true);
        botaoCadastrar.setContentAreaFilled(true);

        botaoCadastrar.setBorder(
                BorderFactory.createCompoundBorder(
                        BorderFactory.createLineBorder(
                                new Color(0, 90, 35)),
                        BorderFactory.createEmptyBorder(
                                7, 12, 7, 12)));

        botaoCadastrar.setCursor(
                new Cursor(Cursor.HAND_CURSOR));

        formulario.add(labelNome);
        formulario.add(campoNome);
        formulario.add(labelMatricula);
        formulario.add(campoMatricula);
        formulario.add(labelLimite);
        formulario.add(campoLimite);
        formulario.add(botaoCadastrar);

        add(formulario, BorderLayout.NORTH);

        status.setFont(fontePadrao);
        status.setForeground(branco);
        status.setBackground(fundo);
        status.setOpaque(true);
        status.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 10, 8, 10));

        add(status, BorderLayout.SOUTH);

        botaoCadastrar.addActionListener(e -> cadastrar());

        carregarLeitores();
    }

    private void carregarLeitores() {

        try {

            List<Leitor> leitores = dao.listarLeitores();

            modelo.setRowCount(0);

            for (Leitor leitor : leitores) {
                modelo.addRow(new Object[] {
                        leitor.getId(),
                        leitor.getNome(),
                        leitor.getMatricula(),
                        leitor.getLimiteEmprestimos()
                });
            }

            status.setText("Leitores cadastrados: " + leitores.size());

        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    private void cadastrar() {

        status.setText("Pronto.");

        try {

            String nome = campoNome.getText().trim();
            String matricula = campoMatricula.getText().trim();
            int limite = Integer.parseInt(campoLimite.getText().trim());

            ValidadorLeitor.validar(
                    nome, matricula, limite);

            boolean salvou = dao.adicionarLeitor(nome, matricula, limite);

            if (salvou) {

                campoNome.setText("");
                campoMatricula.setText("");
                carregarLeitores();
                status.setText("Leitor cadastrado: " + nome);

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Já existe um leitor com a matrícula " + matricula + ".");
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "O limite deve ser um número inteiro.");

        } catch (LeitorInvalidoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    private void avisarBancoFora() {

        status.setText("Erro ao consultar o banco.");

        JOptionPane.showMessageDialog(
                this,
                "Não foi possível falar com o banco. " +
                        "Verifique a conexão com o MariaDB.",
                "Erro de conexão",
                JOptionPane.ERROR_MESSAGE);
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaLeitores().setVisible(true);
        });
    }
}