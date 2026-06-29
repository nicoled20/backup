package view;

import arquivo.ArquivoPrateleira;
import model.Prateleira;
import javax.swing.*;
import java.awt.*;

public class DialogNovaPrateleira extends JDialog {

    private JTextField txtNome;
    private JButton btnSalvar;
    private JButton btnCancelar;
    private JFrame telaPai;

    // Cores em harmonia com o seu sistema
    private final Color COR_CANCELAR = new Color(163, 163, 163);
    private final Color COR_SALVAR = new Color(201, 144, 144); // Rosa padrão do seu menu

    public DialogNovaPrateleira(JFrame telaPai) {
        super(telaPai, "Nova Prateleira", true);
        this.telaPai = telaPai;

        setTitle("Adicionando nova prateleira...");
        setSize(400, 250);
        setLocationRelativeTo(telaPai);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        inicializarComponentes();
        configurarEventos();
    }

    private void inicializarComponentes() {
        JLabel lblInstrucao = new JLabel("Insira um nome");
        lblInstrucao.setFont(new Font("Segoe UI", Font.BOLD, 16));
        lblInstrucao.setBounds(40, 30, 320, 30);
        add(lblInstrucao);

        txtNome = new JTextField();
        txtNome.setBounds(40, 70, 310, 40);
        txtNome.setBackground(new Color(230, 230, 230));
        txtNome.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
        add(txtNome);

        btnCancelar = new JButton("Cancelar");
        btnCancelar.setBounds(60, 140, 120, 40);
        btnCancelar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCancelar.setBackground(COR_CANCELAR);
        btnCancelar.setFocusPainted(false);
        add(btnCancelar);

        btnSalvar = new JButton("Salvar");
        btnSalvar.setBounds(210, 140, 120, 40);
        btnSalvar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnSalvar.setBackground(COR_SALVAR);
        btnSalvar.setFocusPainted(false);
        add(btnSalvar);
    }

    private void configurarEventos() {
        btnCancelar.addActionListener(e -> dispose());

        btnSalvar.addActionListener(e -> {
            String nome = txtNome.getText().trim();

            if (nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Por favor, digite um nome para a prateleira.");
                return;
            }

            // Salva no arquivo TXT usando a classe nova
            ArquivoPrateleira.salvarPrateleira(new Prateleira(nome));

            JOptionPane.showMessageDialog(this, "Prateleira criada com sucesso!");
            
            // Note: A atualização visual na barra lateral será feita na próxima Fase (Fase 3)!
            
            dispose();
        });
    }
}