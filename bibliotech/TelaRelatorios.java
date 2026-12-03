
/*
 * Disciplina: 2026-PS
 * Projeto   : bibliotech
 * Arquivo   : TelaRelatorios.java
 * Autor     : Cauã Borcezi Ferreira
 * Descricao : a janela dos relatorios: quatro perguntas, uma tabela (Aula 50).
 */
import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;
import java.util.List;

public class TelaRelatorios extends JFrame {

    private final RelatorioDAO dao = new RelatorioDAO();

    private final Color verde = new Color(0, 120, 45);
    private final Color fundo = new Color(35, 39, 42);
    private final Color grafite = new Color(55, 60, 65);
    private final Color branco = new Color(255, 255, 255);
    private final Color corCampo = new Color(75, 82, 87);

    private final Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 15);

    private final Font fonteNegrito = new Font("Segoe UI", Font.BOLD, 14);

    private final Font fonteTitulo = new Font("Segoe UI", Font.BOLD, 26);

    private final DefaultTableModel modelo = new DefaultTableModel() {
        @Override
        public boolean isCellEditable(int linha, int coluna) {
            return false;
        }
    };

    private final JLabel status = new JLabel(
            "Escolha um relatório.", JLabel.CENTER);

    public TelaRelatorios() {

        setTitle("BiblioTech - Relatórios");
        setSize(860, 420);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        getContentPane().setBackground(fundo);

        UIManager.put("Table.font", fontePadrao);
        UIManager.put("TableHeader.font", fonteNegrito);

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

        JPanel botoes = new JPanel(
                new FlowLayout(FlowLayout.CENTER, 10, 10));

        botoes.setBackground(fundo);

        JButton botaoAcervo = new JButton("Acervo e situação");

        JButton botaoEmAberto = new JButton("Emprestados agora");

        JButton botaoAtrasados = new JButton("Atrasados");

        JButton botaoPorLeitor = new JButton("Por leitor");

        JButton[] listaBotoes = {
                botaoAcervo,
                botaoEmAberto,
                botaoAtrasados,
                botaoPorLeitor
        };

        for (JButton botao : listaBotoes) {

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

        botoes.add(botaoAcervo);
        botoes.add(botaoEmAberto);
        botoes.add(botaoAtrasados);
        botoes.add(botaoPorLeitor);

        add(botoes, BorderLayout.NORTH);

        status.setFont(fontePadrao);
        status.setForeground(branco);
        status.setBackground(fundo);
        status.setOpaque(true);
        status.setBorder(
                BorderFactory.createEmptyBorder(
                        8, 10, 8, 10));

        add(status, BorderLayout.SOUTH);

        botaoAcervo.addActionListener(e -> acervo());
        botaoEmAberto.addActionListener(e -> emAberto());
        botaoAtrasados.addActionListener(e -> atrasados());
        botaoPorLeitor.addActionListener(e -> porLeitor());
    }

    private void acervo() {
        try {
            mostrar("Acervo e situação",
                    RelatorioDAO.COLUNAS_ACERVO, dao.acervoComSituacao());
        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    private void emAberto() {
        try {
            mostrar("Emprestados agora",
                    RelatorioDAO.COLUNAS_EM_ABERTO, dao.emprestimosEmAberto());
        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    private void atrasados() {
        try {
            mostrar("Atrasados",
                    RelatorioDAO.COLUNAS_ATRASADOS, dao.emprestimosAtrasados());
        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    private void porLeitor() {
        try {
            mostrar("Por leitor",
                    RelatorioDAO.COLUNAS_POR_LEITOR, dao.emprestimosPorLeitor());
        } catch (PersistenciaException e) {
            avisarBancoFora();
        }
    }

    // Troca as colunas e as linhas da tabela pelas do relatorio pedido.
    private void mostrar(String titulo, String[] colunas, List<Object[]> linhas) {

        modelo.setColumnIdentifiers(colunas);
        modelo.setRowCount(0);

        for (Object[] linha : linhas) {
            modelo.addRow(linha);
        }

        status.setText(titulo + ": " + linhas.size() + " linha(s).");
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
            new TelaRelatorios().setVisible(true);
        });
    }
}