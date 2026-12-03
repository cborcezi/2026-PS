
/*
 * Disciplina: 2026-PS
 * Projeto   : bibliotech
 * Arquivo   : TelaPrincipal.java
 * Autor     : Cauã Borcezi Ferreira
 * Descricao : a porta de entrada do BiblioTech: uma janela, quatro botoes.
 */
import javax.swing.*;
import java.awt.*;

public class TelaPrincipal extends JFrame {

    private final Color verde = new Color(0, 120, 45);
    private final Color verdeClaro = new Color(0, 150, 55);
    private final Color fundo = new Color(35, 39, 42);
    private final Color grafite = new Color(55, 60, 65);
    private final Color branco = new Color(255, 255, 255);

    private final Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 15);

    private final Font fonteNegrito = new Font("Segoe UI", Font.BOLD, 14);

    private final Font fonteTitulo = new Font("Segoe UI", Font.BOLD, 26);

    public TelaPrincipal() {

        setTitle("BiblioTech");
        setSize(420, 390);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        getContentPane().setBackground(fundo);
        setLayout(new GridLayout(5, 1, 10, 10));

        ((JPanel) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(20, 25, 20, 25));

        JLabel titulo = new JLabel(
                "O que você quer fazer?",
                JLabel.CENTER);

        titulo.setFont(fonteTitulo);
        titulo.setForeground(branco);

        JButton botaoLivros = new JButton("Livros");
        JButton botaoLeitores = new JButton("Leitores");
        JButton botaoEmprestimos = new JButton("Empréstimos");
        JButton botaoRelatorios = new JButton("Relatórios");

        JButton[] botoes = {
                botaoLivros,
                botaoLeitores,
                botaoEmprestimos,
                botaoRelatorios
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

        add(titulo);
        add(botaoLivros);
        add(botaoLeitores);
        add(botaoEmprestimos);
        add(botaoRelatorios);

        botaoLivros.addActionListener(
                e -> new TelaLivros().setVisible(true));

        botaoLeitores.addActionListener(
                e -> new TelaLeitores().setVisible(true));

        botaoEmprestimos.addActionListener(
                e -> new TelaEmprestimos().setVisible(true));

        botaoRelatorios.addActionListener(
                e -> new TelaRelatorios().setVisible(true));
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new TelaPrincipal().setVisible(true);
        });
    }
}