package view;

import arquivo.ArquivoLivro;
import arquivo.ArquivoPrateleira;
import model.Livro;
import model.Prateleira;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaAcervo extends JFrame {

    private JPanel painelLivros;
    private JPanel painelListaPrateleiras; // Painel dinâmico para as prateleiras
    private JTextField txtPesquisa;

    private final Color ROSA = new Color(201, 144, 144);
    private final Color BEGE = new Color(220, 190, 170);

    public TelaAcervo() {
        setTitle("Meu Acervo");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarTela();
        carregarLivros();
        carregarPrateleiras(); // Carrega as prateleiras do TXT

        setVisible(true);
    }

    private void inicializarTela() {
        setLayout(new BorderLayout());

        // MENU LATERAL
        JPanel menuLateral = new JPanel();
        menuLateral.setBackground(ROSA);
        menuLateral.setPreferredSize(new Dimension(220, 0));
        menuLateral.setLayout(null);

        JLabel lblPrateleiras = new JLabel("Prateleiras");
        lblPrateleiras.setFont(new Font("Bahnschrift", Font.BOLD, 24));
        lblPrateleiras.setBounds(30, 30, 160, 40);
        menuLateral.add(lblPrateleiras);

        JLabel lblCriarPrateleira = new JLabel("+ Criar nova");
        lblCriarPrateleira.setBounds(30, 80, 150, 30);
        lblCriarPrateleira.setFont(new Font("Segoe UI", Font.PLAIN, 18));
        lblCriarPrateleira.setCursor(new Cursor(Cursor.HAND_CURSOR));
        menuLateral.add(lblCriarPrateleira);

        // PAINEL DINÂMICO DAS PRATELEIRAS (Fica dentro do menu lateral)
        painelListaPrateleiras = new JPanel();
        painelListaPrateleiras.setBackground(ROSA);
        painelListaPrateleiras.setLayout(new BoxLayout(painelListaPrateleiras, BoxLayout.Y_AXIS));
        
        JScrollPane scrollPrateleiras = new JScrollPane(painelListaPrateleiras);
        scrollPrateleiras.setBounds(30, 120, 170, 400);
        scrollPrateleiras.setBorder(null);
        scrollPrateleiras.setOpaque(false);
        scrollPrateleiras.getViewport().setOpaque(false);
        scrollPrateleiras.setHorizontalScrollBarPolicy(ScrollPaneConstants.HORIZONTAL_SCROLLBAR_NEVER);
        menuLateral.add(scrollPrateleiras);

        // Ação para criar nova prateleira (Chama a Fase 2)
        lblCriarPrateleira.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseEntered(java.awt.event.MouseEvent e) { lblCriarPrateleira.setForeground(Color.WHITE); }
            @Override
            public void mouseExited(java.awt.event.MouseEvent e) { lblCriarPrateleira.setForeground(Color.BLACK); }
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                DialogNovaPrateleira dialog = new DialogNovaPrateleira(TelaAcervo.this);
                dialog.setVisible(true);
                carregarPrateleiras(); // Atualiza a lista lateral imediatamente após fechar
            }
        });

        JButton btnDashboard = new JButton("Voltar ao Dashboard");
        btnDashboard.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnDashboard.setBounds(20, 580, 180, 40);
        btnDashboard.setBackground(Color.WHITE);
        btnDashboard.setFocusPainted(false);
        
        btnDashboard.addActionListener(e -> {
            new TelaDashboard();
            dispose();
        });
        menuLateral.add(btnDashboard);

        add(menuLateral, BorderLayout.WEST);

        // PAINEL PRINCIPAL
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(null);

        JLabel lblTitulo = new JLabel("Meu Acervo");
        lblTitulo.setFont(new Font("Bahnschrift", Font.BOLD, 28));
        lblTitulo.setBounds(40, 20, 300, 40);
        painelPrincipal.add(lblTitulo);

        JButton btnCadastrar = new JButton("Cadastrar Livro");
        btnCadastrar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnCadastrar.setBounds(710, 20, 170, 40);
        btnCadastrar.setBackground(new Color(217, 106, 159));
        btnCadastrar.setFocusPainted(false);
        painelPrincipal.add(btnCadastrar);

        txtPesquisa = new JTextField();
        txtPesquisa.setBounds(40, 80, 650, 40);
        painelPrincipal.add(txtPesquisa);

        JButton btnPesquisar = new JButton("Pesquisar");
        btnPesquisar.setFont(new Font("Segoe UI", Font.BOLD, 14));
        btnPesquisar.setBounds(710, 80, 170, 40);
        btnPesquisar.setBackground(new Color(217, 106, 159));
        btnPesquisar.setFocusPainted(false);
        painelPrincipal.add(btnPesquisar);

        JButton btnLendo = new JButton("Lendo");
        btnLendo.setBounds(40, 140, 120, 40);
        btnLendo.setBackground(BEGE);
        painelPrincipal.add(btnLendo);

        JButton btnLido = new JButton("Lido");
        btnLido.setBounds(180, 140, 120, 40);
        btnLido.setBackground(BEGE);
        painelPrincipal.add(btnLido);

        JButton btnAbandonado = new JButton("Abandonado");
        btnAbandonado.setBounds(320, 140, 150, 40);
        btnAbandonado.setBackground(BEGE);
        painelPrincipal.add(btnAbandonado);

        JButton btnTodos = new JButton("Todos");
        btnTodos.setBounds(490, 140, 120, 40);
        btnTodos.setBackground(BEGE);
        painelPrincipal.add(btnTodos);

        painelLivros = new JPanel();
        painelLivros.setLayout(new GridLayout(0, 3, 20, 20));

        JScrollPane scroll = new JScrollPane(painelLivros);
        scroll.setBounds(40, 210, 840, 380);
        scroll.setBorder(null);

        scroll.getVerticalScrollBar().setUI(new javax.swing.plaf.basic.BasicScrollBarUI() {
            @Override protected JButton createDecreaseButton(int orientation) { return new JButton(); }
            @Override protected JButton createIncreaseButton(int orientation) { return new JButton(); }
            @Override
            protected void configureScrollBarColors() {
                this.thumbColor = ROSA;
                this.trackColor = new Color(245, 245, 245);
            }
        });
        painelPrincipal.add(scroll);

        add(painelPrincipal, BorderLayout.CENTER);

        // EVENTOS DOS BOTÕES
        btnCadastrar.addActionListener(e -> {
            DialogCadastroLivro dialog = new DialogCadastroLivro(this);
            dialog.setVisible(true);
        });

        btnPesquisar.addActionListener(e -> {
            String texto = txtPesquisa.getText().trim();
            List<Livro> resultado = ArquivoLivro.buscarPorTitulo(texto);
            if (resultado.isEmpty()) {
                JOptionPane.showMessageDialog(this, "Infelizmente não foi possível encontrar esse livro.");
            } else {
                mostrarLivros(resultado);
            }
        });

        btnLendo.addActionListener(e -> mostrarLivros(ArquivoLivro.filtrarStatus("LENDO")));
        btnLido.addActionListener(e -> mostrarLivros(ArquivoLivro.filtrarStatus("LIDO")));
        btnAbandonado.addActionListener(e -> mostrarLivros(ArquivoLivro.filtrarStatus("ABANDONADO")));
        btnTodos.addActionListener(e -> carregarLivros());
    }

    // Busca as prateleiras do TXT e coloca em forma de texto clicável na lateral
    public void carregarPrateleiras() {
        painelListaPrateleiras.removeAll();
        List<Prateleira> prateleiras = ArquivoPrateleira.listarPrateleiras();

        for (Prateleira prateleira : prateleiras) {
            JLabel lblItem = new JLabel(prateleira.getNome());
            lblItem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            lblItem.setForeground(Color.BLACK);
            lblItem.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            lblItem.setCursor(new Cursor(Cursor.HAND_CURSOR));

            // Efeito de hover simples nas prateleiras listadas
            lblItem.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseEntered(java.awt.event.MouseEvent e) { lblItem.setForeground(Color.WHITE); }
                @Override public void mouseExited(java.awt.event.MouseEvent e) { lblItem.setForeground(Color.BLACK); }
                @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                    // Por enquanto exibe o aviso, já que o filtro por prateleira será refinado depois!
                    JOptionPane.showMessageDialog(TelaAcervo.this, "Filtro da prateleira '" + prateleira.getNome() + "' será integrado no refino.");
                }
            });
            painelListaPrateleiras.add(lblItem);
        }
        painelListaPrateleiras.revalidate();
        painelListaPrateleiras.repaint();
    }

    public void carregarLivros() {
        List<Livro> livros = ArquivoLivro.listarLivros();
        mostrarLivros(livros);
    }

    private void mostrarLivros(List<Livro> livros) {
        painelLivros.removeAll();
        for (Livro livro : livros) {
            JPanel card = criarCardLivro(livro);
            painelLivros.add(card);
        }
        painelLivros.revalidate();
        painelLivros.repaint();
    }

    private JPanel criarCardLivro(Livro livro) {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(200, 250));
        card.setLayout(new BorderLayout());
        card.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Deixa o cursor como "mãozinha" ao passar o mouse

        JLabel lblImagem;
        if (livro.getCaminhoCapa() != null && !livro.getCaminhoCapa().isEmpty()) { 
            ImageIcon icon = new ImageIcon(livro.getCaminhoCapa()); 
            Image img = icon.getImage().getScaledInstance(140, 160, Image.SCALE_SMOOTH); 
            lblImagem = new JLabel(new ImageIcon(img)); 
        } else { 
            lblImagem = new JLabel("Sem capa"); 
            lblImagem.setHorizontalAlignment(SwingConstants.CENTER); 
        }
        
        JLabel lblTitulo = new JLabel(livro.getTitulo()); 
        lblTitulo.setHorizontalAlignment(SwingConstants.CENTER); 
        JLabel lblAutor = new JLabel(livro.getAutor()); 
        lblAutor.setHorizontalAlignment(SwingConstants.CENTER); 
        
        JPanel info = new JPanel(); 
        info.setLayout(new GridLayout(2, 1)); 
        info.add(lblTitulo); 
        info.add(lblAutor); 
        
        card.add(lblImagem, BorderLayout.CENTER); 
        card.add(info, BorderLayout.SOUTH); 

        // --- NOVA AÇÃO DE CLIQUE NO CARD ---
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // Abre a tela de detalhes passando a tela de acervo e o livro clicado
                new TelaLivro(TelaAcervo.this, livro);
                
                // Quando fechar os detalhes, atualiza o acervo caso o status tenha mudado
                carregarLivros();
            }
        });

        return card;
    }}