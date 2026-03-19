package br.feevale;


import java.awt.*;
import javax.swing.*;

public class Somadora extends JFrame {

    // Componentes da interface
    private JTextField txtNumero1;
    private JTextField txtNumero2;
    private JTextField txtSoma;
    private JLabel lblNumero1;
    private JLabel lblNumero2;
    private JLabel lblSoma;
    private JButton btnSomar;

    public Somadora() {
        // Configurações básicas da janela (JFrame)
        setTitle("Somadora Java 1.8");
        setSize(300, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        // Usando o FlowLayout para organizar os itens em linha
        setLayout(new FlowLayout(FlowLayout.CENTER, 10, 10));

        // Inicialização dos componentes
        lblNumero1 = new JLabel("Número 1:");
        txtNumero1 = new JTextField(10);

        lblNumero2 = new JLabel("Número 2:");
        txtNumero2 = new JTextField(10);

        lblSoma = new JLabel("Soma:");
        txtSoma = new JTextField(10);
        txtSoma.setEditable(false); // O usuário não pode digitar no resultado

        btnSomar = new JButton("Somar");

        // Adicionando os componentes ao JFrame
        add(lblNumero1);
        add(txtNumero1);
        add(lblNumero2);
        add(txtNumero2);
        add(lblSoma);
        add(txtSoma);
        add(btnSomar);

        // Ação do botão usando Lambda (Recurso do Java 1.8)
        btnSomar.addActionListener(e -> {
            try {
                // Obter e converter de String para int
                int n1 = Integer.parseInt(txtNumero1.getText());
                int n2 = Integer.parseInt(txtNumero2.getText());

                int resultado = n1 + n2;

                // Preencher convertendo int para String somando com ""
                txtSoma.setText(resultado + "");
                
            } catch (NumberFormatException ex) {
                // Caso o usuário digite algo que não seja número
                JOptionPane.showMessageDialog(this, "Erro: Digite apenas números inteiros!");
            }
        });

        // Centralizar na tela e mostrar
        setLocationRelativeTo(null);
        setVisible(true);
    }

    public static void main(String[] args) {
        // No Java 8, é recomendado iniciar a UI desta forma:
        SwingUtilities.invokeLater(() -> new Somadora());
    }
}