package view;

import arquivo.ArquivoLivro;
import model.Livro;
import javax.swing.*;
import java.awt.*;

public class TelaLivro extends JDialog {

    private Livro livro;
    private JFrame telaPai;

    // Componentes da Interface
    private JTextField txtTitulo;
    private JTextField txtAutor;
    private JTextField txtPaginas;
    private JTextArea txtResenha; 
    private JComboBox<String> cbStatus;
    private JLabel lblCapa;

    // Cores padrão do seu sistema
    private final Color ROSA = new Color(201, 144, 144);
    private final Color BEGE = new Color(220, 190, 170);

    public TelaLivro(JFrame telaPai, Livro livro) {
        super(telaPai, "Detalhes do Livro", true);
        this.telaPai = telaPai;
        this.livro = livro;

        setTitle("Detalhes do Livro - " + (livro != null ? livro.getTitulo() : ""));
        setSize(700, 550);
        setLocationRelativeTo(telaPai);
        setLayout(null);
        getContentPane().setBackground(Color.WHITE);

        inicializarComponentes();
        preencherDados();

        setVisible(true);
    }

    private void inicializarComponentes() {
        // 1. ÁREA DA CAPA (Esquerda)
        JPanel painelCapa = new JPanel();
        painelCapa.setBounds(30, 30, 200, 280);
        painelCapa.setBorder(BorderFactory.createLineBorder(new Color(220, 220, 220)));
        painelCapa.setLayout(new BorderLayout());
        
        lblCapa = new JLabel("Sem capa");
        lblCapa.setHorizontalAlignment(SwingConstants.CENTER);
        painelCapa.add(lblCapa, BorderLayout.CENTER);
        add(painelCapa);

        // 2. FORMULÁRIO DE DETALHES (Direita)
        JLabel lblTitulo = new JLabel("Título");
        lblTitulo.setBounds(260, 20, 100, 25);
        lblTitulo.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(lblTitulo);

        txtTitulo = new JTextField();
        txtTitulo.setBounds(260, 45, 380, 35);
        add(txtTitulo);

        JLabel lblAutor = new JLabel("Autor");
        lblAutor.setBounds(260, 95, 100, 25);
        lblAutor.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(lblAutor);

        txtAutor = new JTextField();
        txtAutor.setBounds(260, 120, 380, 35);
        add(txtAutor);

        JLabel lblPaginas = new JLabel("Páginas");
        lblPaginas.setBounds(260, 170, 100, 25);
        lblPaginas.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(lblPaginas);

        txtPaginas = new JTextField();
        txtPaginas.setBounds(260, 195, 110, 35);
        add(txtPaginas);

        JLabel lblStatus = new JLabel("Status");
        lblStatus.setBounds(390, 170, 100, 25);
        lblStatus.setFont(new Font("Segoe UI", Font.BOLD, 12));
        add(lblStatus);

        cbStatus = new JComboBox<>(new String[]{"LENDO", "LIDO", "ABANDONADO"});
        cbStatus.setBounds(390, 195, 250, 35);
        cbStatus.setBackground(Color.WHITE);
        add(cbStatus);

        // 3. CAMPO DE RESENHA / ANOTAÇÕES (Abaixo)
        JLabel lblResenha = new JLabel("Minhas Notas / Resenha");
        lblResenha.setFont(new Font("Segoe UI", Font.BOLD, 14));
        lblResenha.setBounds(30, 330, 200, 25);
        add(lblResenha);

        txtResenha = new JTextArea();
        txtResenha.setLineWrap(true);
        txtResenha.setWrapStyleWord(true);
        
        JScrollPane scrollResenha = new JScrollPane(txtResenha);
        scrollResenha.setBounds(30, 360, 610, 110);
        add(scrollResenha);

        // 4. BOTÕES DE AÇÃO
        JButton btnExcluir = new JButton("Excluir Livro");
        btnExcluir.setBounds(30, 485, 140, 40);
        btnExcluir.setBackground(new Color(255, 100, 100));
        btnExcluir.setForeground(Color.WHITE);
        btnExcluir.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnExcluir.setFocusPainted(false);
        add(btnExcluir);

        JButton btnSalvar = new JButton("Salvar Alterações");
        btnSalvar.setBounds(480, 485, 160, 40);
        btnSalvar.setBackground(ROSA);
        btnSalvar.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btnSalvar.setFocusPainted(false);
        add(btnSalvar);

        // --- CONFIGURAÇÃO DOS EVENTOS ---

        // Ação: Salvar Alterações
        btnSalvar.addActionListener(e -> {
            try {
                String novoTitulo = txtTitulo.getText().trim();
                String novoAutor = txtAutor.getText().trim();
                
                if (novoTitulo.isEmpty() || novoAutor.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Título e Autor não podem ficar vazios.");
                    return;
                }

                int novasPaginas = Integer.parseInt(txtPaginas.getText().trim());
                String novoStatus = cbStatus.getSelectedItem().toString();

                // Recupera o caminho de capa original do objeto antigo
                String capaAtual = (livro != null) ? livro.getCaminhoCapa() : "";

                // Cria o livro estruturado com as edições feitas na tela
                Livro livroAtualizado = new Livro(novoTitulo, novoAutor, novasPaginas, novoStatus, capaAtual);

                // Executa a modificação no TXT baseando-se no título original
                ArquivoLivro.atualizarLivro(livro.getTitulo(), livroAtualizado);

                JOptionPane.showMessageDialog(this, "Alterações salvas com sucesso!");
                dispose();

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Número de páginas inválido.");
            }
        });

        // Ação: Excluir Livro
        btnExcluir.addActionListener(e -> {
            int resposta = JOptionPane.showConfirmDialog(
                this, 
                "Tem certeza que deseja excluir permanentemente o livro '" + livro.getTitulo() + "'?", 
                "Confirmar Exclusão", 
                JOptionPane.YES_NO_OPTION,
                JOptionPane.WARNING_MESSAGE
            );

            if (resposta == JOptionPane.YES_OPTION) {
                ArquivoLivro.excluirLivro(livro.getTitulo());
                JOptionPane.showMessageDialog(this, "Livro removido com sucesso!");
                dispose();
            }
        });
    }

    private void preencherDados() {
        if (livro != null) {
            txtTitulo.setText(livro.getTitulo());
            txtAutor.setText(livro.getAutor());
            txtPaginas.setText(String.valueOf(livro.getPaginas()));
            cbStatus.setSelectedItem(livro.getStatus());

            // Renderiza visualmente a foto da capa caso exista o caminho
            if (livro.getCaminhoCapa() != null && !livro.getCaminhoCapa().isEmpty()) {
                try {
                    ImageIcon icon = new ImageIcon(livro.getCaminhoCapa());
                    Image img = icon.getImage().getScaledInstance(200, 280, Image.SCALE_SMOOTH);
                    lblCapa.setText("");
                    lblCapa.setIcon(new ImageIcon(img));
                } catch (Exception e) {
                    lblCapa.setText("Erro na Capa");
                }
            }
        }
    }
}