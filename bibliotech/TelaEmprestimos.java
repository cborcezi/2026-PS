
/*
 * Disciplina: 2026-PS
 * Projeto   : bibliotech
 * Arquivo   : TelaEmprestimos.java
 * Autor     : Cauã Borcezi Ferreira
 * Descricao : a janela do balcao: emprestar e devolver (Aula 49).
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class TelaEmprestimos extends JFrame {

    private final EmprestimoDAO dao = new EmprestimoDAO();

    private final Color verde = new Color(0, 120, 45);
    private final Color fundo = new Color(35, 39, 42);
    private final Color grafite = new Color(55, 60, 65);
    private final Color branco = new Color(255, 255, 255);
    private final Color corCampo = new Color(75, 82, 87);

    private final Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 15);

    private final Font fonteNegrito = new Font("Segoe UI", Font.BOLD, 14);

    private final DefaultTableModel modelo;

    private final JTextField campoLivro = new JTextField(5);
    private final JTextField campoMatricula = new JTextField(10);

    private final JLabel status = new JLabel("Pronto.", JLabel.CENTER);

    public TelaEmprestimos() {

        setTitle("BiblioTech - Empréstimos");
        setSize(860, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(fundo);

        ((JPanel) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(
                        10, 10, 10, 10));

        modelo = new DefaultTableModel(
                new Object[] {
                        "ID do livro", "Livro", "Leitor", "Matrícula",
                        "Retirada", "Devolver até"
                }, 0) {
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

        JPanel balcao = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 8, 10));

        balcao.setBackground(fundo);

        JButton botaoEmprestar = new JButton("Emprestar");
        JButton botaoDevolver = new JButton("Devolver");
        JButton botaoAtualizar = new JButton("Atualizar");

        JLabel labelLivro = new JLabel("ID do livro:");
        JLabel labelMatricula = new JLabel("Matrícula do leitor:");

        JLabel[] labels = {
                labelLivro, labelMatricula
        };

        for (JLabel label : labels) {
            label.setFont(fonteNegrito);
            label.setForeground(branco);
        }

        JTextField[] campos = {
                campoLivro, campoMatricula
        };

        for (JTextField campo : campos) {
            campo.setFont(fontePadrao);
            campo.setHorizontalAlignment(
                    JTextField.CENTER);
            campo.setBackground(corCampo);
            campo.setForeground(branco);
            campo.setCaretColor(branco);
        }

        JButton[] botoes = {
                botaoEmprestar,
                botaoDevolver,
                botaoAtualizar
        };

        for (JButton botao : botoes) {

            botao.setFont(fonteNegrito);
            botao.setBackground(verde);
            botao.setForeground(branco);
            botao.setFocusPainted(false);
            botao.setOpaque(true);
            botao.setContentAreaFilled(true);

            botao.setBorder(
                    BorderFactory.createCompoundBorder(
                            BorderFactory.createLineBorder(
                                    new Color(0, 90, 35)),
                            BorderFactory.createEmptyBorder(
                                    7, 12, 7, 12)));

            botao.setCursor(
                    new Cursor(Cursor.HAND_CURSOR));
        }

        balcao.add(labelLivro);
        balcao.add(campoLivro);
        balcao.add(labelMatricula);
        balcao.add(campoMatricula);
        balcao.add(botaoEmprestar);
        balcao.add(botaoDevolver);
        balcao.add(botaoAtualizar);

        add(balcao, BorderLayout.NORTH);

        status.setFont(fontePadrao);
        status.setForeground(branco);
        status.setBackground(fundo);
        status.setOpaque(true);
        status.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 10, 8, 10));

        add(status, BorderLayout.SOUTH);

        botaoEmprestar.addActionListener(e -> emprestar());
        botaoDevolver.addActionListener(e -> devolver());
        botaoAtualizar.addActionListener(e -> carregarEmprestimos());

        carregarEmprestimos();
    }

    private void carregarEmprestimos() {

        try {

            List<Object[]> linhas = dao.listarEmAberto();

            modelo.setRowCount(0);

            for (Object[] linha : linhas) {
                modelo.addRow(linha);
            }

            status.setText("Livros emprestados agora: " + linhas.size());

        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    // Devolve o numero digitado, ou -1 depois de avisar que nao e um numero.
    private int lerIdDoLivro() {

        try {
            return Integer.parseInt(campoLivro.getText().trim());

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "O ID do livro deve ser um número inteiro.");

            return -1;
        }
    }

    private void emprestar() {

        status.setText("Pronto.");

        int livroId = lerIdDoLivro();

        if (livroId == -1) {
            return;
        }

        String matricula = campoMatricula.getText().trim();

        try {

            dao.registrarEmprestimo(livroId, matricula);

            carregarEmprestimos();
            status.setText(
                    "Empréstimo registrado. Prazo: " +
                            EmprestimoDAO.PRAZO_DIAS + " dias.");

        } catch (EmprestimoInvalidoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());

        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    private void devolver() {

        status.setText("Pronto.");

        int livroId = lerIdDoLivro();

        if (livroId == -1) {
            return;
        }

        try {

            boolean devolveu = dao.registrarDevolucao(livroId);

            if (devolveu) {

                carregarEmprestimos();
                status.setText("Devolução registrada.");

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Este livro não está emprestado.");
            }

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
            new TelaEmprestimos().setVisible(true);
        });
    }
}