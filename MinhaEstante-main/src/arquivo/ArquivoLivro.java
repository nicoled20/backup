package arquivo;

import model.Livro;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ArquivoLivro {

    private static final String ARQUIVO = "livros.txt";

    public static void salvarLivro(Livro livro) {

        try {

            FileWriter fw = new FileWriter(ARQUIVO, true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write(livro.toString());
            bw.newLine();

            bw.close();

        } catch (IOException e) {

            e.printStackTrace();
        }
    }

    public static List<Livro> listarLivros() {

        List<Livro> livros = new ArrayList<>();

        File arquivo = new File(ARQUIVO);

        if (!arquivo.exists()) {
            return livros;
        }

        try {

            BufferedReader br =
                    new BufferedReader(new FileReader(arquivo));

            String linha;

            while ((linha = br.readLine()) != null) {

                String[] dados = linha.split(";");

                if (dados.length >= 5) {

                    Livro livro = new Livro(
                            dados[0],
                            dados[1],
                            Integer.parseInt(dados[2]),
                            dados[3],
                            dados[4]
                    );

                    livros.add(livro);
                }
            }

            br.close();

        } catch (Exception e) {

            e.printStackTrace();
        }

        return livros;
    }

    public static List<Livro> buscarPorTitulo(String titulo) {

        List<Livro> resultado = new ArrayList<>();

        for (Livro livro : listarLivros()) {

            if (livro.getTitulo()
                    .toLowerCase()
                    .contains(titulo.toLowerCase())) {

                resultado.add(livro);
            }
        }

        return resultado;
    }

    public static List<Livro> filtrarStatus(String status) {

        List<Livro> resultado = new ArrayList<>();

        for (Livro livro : listarLivros()) {

            if (livro.getStatus().equalsIgnoreCase(status)) {

                resultado.add(livro);
            }
        }

        return resultado;
    }
    
//Atualiza um livro existente baseado no título antigo dele
public static void atualizarLivro(String tituloAntigo, Livro livroAtualizado) {
 List<Livro> todosLivros = listarLivros();
 
 try {
     // Abre o arquivo limpando o conteúdo anterior (false) para reescrever
     java.io.FileWriter fw = new java.io.FileWriter("livros.txt", false);
     java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);

     for (Livro l : todosLivros) {
         // Se for o livro que queremos atualizar, escrevemos o novo dado
         if (l.getTitulo().equalsIgnoreCase(tituloAntigo)) {
             bw.write(livroAtualizado.getTitulo() + ";" +
                      livroAtualizado.getAutor() + ";" +
                      livroAtualizado.getPaginas() + ";" +
                      livroAtualizado.getStatus() + ";" +
                      livroAtualizado.getCaminhoCapa());
         } else {
             // Caso contrário, mantém o livro original do jeito que estava
             bw.write(l.getTitulo() + ";" +
                      l.getAutor() + ";" +
                      l.getPaginas() + ";" +
                      l.getStatus() + ";" +
                      l.getCaminhoCapa());
         }
         bw.newLine();
     }

     bw.close();
 } catch (Exception e) {
     e.printStackTrace();
 }
}

//Remove um livro do arquivo TXT baseado no título
public static void excluirLivro(String titulo) {
 List<Livro> todosLivros = listarLivros();
 
 try {
     java.io.FileWriter fw = new java.io.FileWriter("livros.txt", false);
     java.io.BufferedWriter bw = new java.io.BufferedWriter(fw);

     for (Livro l : todosLivros) {
         // Só escreve no arquivo se o título NÃO for o que queremos deletar
         if (!l.getTitulo().equalsIgnoreCase(titulo)) {
             bw.write(l.getTitulo() + ";" +
                      l.getAutor() + ";" +
                      l.getPaginas() + ";" +
                      l.getStatus() + ";" +
                      l.getCaminhoCapa());
             bw.newLine();
         }
     }

     bw.close();
 } catch (Exception e) {
     e.printStackTrace();
 }
}}
