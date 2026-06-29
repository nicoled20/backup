package view;

import arquivo.ArquivoLivro;
import arquivo.ArquivoPrateleira;
import model.Livro;
import model.Prateleira;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TelaDashboard extends JFrame {

    private JPanel painelLivrosLendo;
    private JPanel painelListaPrateleiras;
    
    private final Color ROSA = new Color(201, 144, 144);
    private final Color BEGE = new Color(220, 190, 170);

    public TelaDashboard() {
        setTitle("Dashboard - Minha Estante");
        setSize(1200, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        inicializarDashboard();
        carregarLivrosLendo();
        carregarPrateleiras();

        setVisible(true);
    }

    private void inicializarDashboard() {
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

        // Painel Dinâmico de Prateleiras do Dashboard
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

        lblCriarPrateleira.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override public void mouseEntered(java.awt.event.MouseEvent e) { lblCriarPrateleira.setForeground(Color.WHITE); }
            @Override public void mouseExited(java.awt.event.MouseEvent e) { lblCriarPrateleira.setForeground(Color.BLACK); }
            @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                DialogNovaPrateleira dialog = new DialogNovaPrateleira(TelaDashboard.this);
                dialog.setVisible(true);
                carregarPrateleiras(); // Atualiza na hora!
            }
        });

        add(menuLateral, BorderLayout.WEST);

        // PAINEL CENTRAL PRINCIPAL
        JPanel painelPrincipal = new JPanel();
        painelPrincipal.setLayout(null);
        painelPrincipal.setBackground(Color.WHITE);

        JLabel lblTitulo = new JLabel("Minha Estante");
        lblTitulo.setFont(new Font("Bahnschrift", Font.BOLD, 28));
        lblTitulo.setBounds(40, 20, 300, 40);
        painelPrincipal.add(lblTitulo);

        JButton btnCadastrar = new JButton("Cadastrar novo livro");
        btnCadastrar.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnCadastrar.setBounds(40, 90, 400, 140);
        btnCadastrar.setBackground(new Color(240, 240, 240));
        btnCadastrar.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210), 1));
        btnCadastrar.setFocusPainted(false);
        painelPrincipal.add(btnCadastrar);

        JButton btnVerAcervo = new JButton("Ver acervo");
        btnVerAcervo.setFont(new Font("Segoe UI", Font.BOLD, 16));
        btnVerAcervo.setBounds(470, 90, 410, 140);
        btnVerAcervo.setBackground(new Color(240, 240, 240));
        btnVerAcervo.setBorder(BorderFactory.createLineBorder(new Color(210, 210, 210), 1));
        btnVerAcervo.setFocusPainted(false);
        painelPrincipal.add(btnVerAcervo);

        JLabel lblLendo = new JLabel("Lendo");
        lblLendo.setFont(new Font("Bahnschrift", Font.BOLD, 22));
        lblLendo.setBounds(40, 260, 200, 30);
        painelPrincipal.add(lblLendo);

        painelLivrosLendo = new JPanel();
        painelLivrosLendo.setBackground(Color.WHITE);
        painelLivrosLendo.setLayout(new GridLayout(0, 3, 20, 20));

        JScrollPane scroll = new JScrollPane(painelLivrosLendo);
        scroll.setBounds(40, 310, 840, 310);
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

        btnCadastrar.addActionListener(e -> {
            DialogCadastroLivro dialog = new DialogCadastroLivro(this);
            dialog.setVisible(true);
            carregarLivrosLendo();
        });

        btnVerAcervo.addActionListener(e -> {
            new TelaAcervo();
            dispose();
        });
    }

    public void carregarPrateleiras() {
        painelListaPrateleiras.removeAll();
        List<Prateleira> prateleiras = ArquivoPrateleira.listarPrateleiras();

        for (Prateleira prateleira : prateleiras) {
            JLabel lblItem = new JLabel(prateleira.getNome());
            lblItem.setFont(new Font("Segoe UI", Font.PLAIN, 16));
            lblItem.setForeground(Color.BLACK);
            lblItem.setBorder(BorderFactory.createEmptyBorder(5, 0, 5, 0));
            lblItem.setCursor(new Cursor(Cursor.HAND_CURSOR));

            lblItem.addMouseListener(new java.awt.event.MouseAdapter() {
                @Override public void mouseEntered(java.awt.event.MouseEvent e) { lblItem.setForeground(Color.WHITE); }
                @Override public void mouseExited(java.awt.event.MouseEvent e) { lblItem.setForeground(Color.BLACK); }
                @Override public void mouseClicked(java.awt.event.MouseEvent e) {
                    JOptionPane.showMessageDialog(TelaDashboard.this, "Filtro da prateleira '" + prateleira.getNome() + "' será integrado no refino.");
                }
            });
            painelListaPrateleiras.add(lblItem);
        }
        painelListaPrateleiras.revalidate();
        painelListaPrateleiras.repaint();
    }

    public void carregarLivrosLendo() {
        List<Livro> livrosEmAndamento = ArquivoLivro.filtrarStatus("LENDO");
        mostrarLivros(livrosEmAndamento);
    }

    private void mostrarLivros(List<Livro> livros) {
        painelLivrosLendo.removeAll();
        for (Livro livro : livros) {
            JPanel card = criarCardLivro(livro);
            painelLivrosLendo.add(card);
        }
        painelLivrosLendo.revalidate();
        painelLivrosLendo.repaint();
    }

    private JPanel criarCardLivro(Livro livro) {
        JPanel card = new JPanel();
        card.setPreferredSize(new Dimension(200, 250));
        card.setLayout(new BorderLayout());
        card.setCursor(new Cursor(Cursor.HAND_CURSOR)); // Cursor de clique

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

        // --- NOVA AÇÃO DE CLIQUE NO CARD DO DASHBOARD ---
        card.addMouseListener(new java.awt.event.MouseAdapter() {
            @Override
            public void mouseClicked(java.awt.event.MouseEvent e) {
                // Abre a tela de detalhes passando a tela de dashboard e o livro clicado
                new TelaLivro(TelaDashboard.this, livro);
                
                // Quando fechar, atualiza a seção "Lendo" caso o status tenha mudado
                carregarLivrosLendo();
            }
        });

        return card;
    }}