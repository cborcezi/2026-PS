import javax.swing.*;
import java.awt.*;

public class TelaCadastroLivro extends JDialog {

    private final LivroDAO dao = new LivroDAO();

    private final Color verde = new Color(0, 120, 45);
    private final Color fundo = new Color(35, 39, 42);
    private final Color branco = new Color(255, 255, 255);
    private final Color corCampo = new Color(75, 82, 87);

    private final Font fontePadrao = new Font("Segoe UI", Font.PLAIN, 15);

    private final Font fonteNegrito = new Font("Segoe UI", Font.BOLD, 14);

    private final JTextField campoTitulo = new JTextField(24);
    private final JTextField campoAutor = new JTextField(24);
    private final JTextField campoAno = new JTextField(6);

    public TelaCadastroLivro(Frame dona) {

        // true = janela modal: a tela de livros espera esta fechar.
        super(dona, "BiblioTech - Novo Livro", true);

        setLayout(new GridLayout(4, 2, 10, 10));

        getContentPane().setBackground(fundo);

        ((JPanel) getContentPane()).setBorder(
                BorderFactory.createEmptyBorder(
                        18, 18, 18, 18));

        JLabel labelTitulo = new JLabel("Título:", JLabel.CENTER);
        JLabel labelAutor = new JLabel("Autor:", JLabel.CENTER);
        JLabel labelAno = new JLabel("Ano:", JLabel.CENTER);

        JLabel[] labels = {
                labelTitulo, labelAutor, labelAno
        };

        for (JLabel label : labels) {
            label.setFont(fonteNegrito);
            label.setForeground(branco);
        }

        JTextField[] campos = {
                campoTitulo, campoAutor, campoAno
        };

        for (JTextField campo : campos) {
            campo.setFont(fontePadrao);
            campo.setHorizontalAlignment(
                    JTextField.CENTER);
            campo.setBackground(corCampo);
            campo.setForeground(branco);
            campo.setCaretColor(branco);
        }

        add(labelTitulo);
        add(campoTitulo);

        add(labelAutor);
        add(campoAutor);

        add(labelAno);
        add(campoAno);

        JButton botaoSalvar = new JButton("Salvar");
        JButton botaoCancelar = new JButton("Cancelar");

        JButton[] botoes = {
                botaoSalvar, botaoCancelar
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

        add(botaoSalvar);
        add(botaoCancelar);

        botaoSalvar.addActionListener(e -> salvar());
        botaoCancelar.addActionListener(e -> dispose());

        setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
        pack();
        setLocationRelativeTo(dona);
    }

    private void salvar() {

        try {

            String titulo = campoTitulo.getText().trim();
            String autor = campoAutor.getText().trim();

            int ano = Integer.parseInt(
                    campoAno.getText().trim());

            ValidadorLivro.validar(
                    titulo, autor, ano);

            boolean salvou = dao.adicionarLivro(
                    titulo, autor, ano);

            if (salvou) {

                JOptionPane.showMessageDialog(
                        this,
                        "Livro cadastrado.");

                dispose();

            } else {

                JOptionPane.showMessageDialog(
                        this,
                        "Não foi possível salvar o livro.",
                        "Erro",
                        JOptionPane.ERROR_MESSAGE);
            }

        } catch (NumberFormatException e) {

            JOptionPane.showMessageDialog(
                    this,
                    "O ano deve ser um número inteiro.");

        } catch (LivroInvalidoException e) {

            JOptionPane.showMessageDialog(
                    this,
                    e.getMessage());
        }
    }
}