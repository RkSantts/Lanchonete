package menu;

class Produto {
    int codigo;
    String descricao;
    double preco;
    String nomeArquivo;
    
    public Produto(int codigo, String descricao, double preco, String nomeArquivo) {
        this.codigo = codigo;
        this.descricao = descricao;
        this.preco = preco;
        this.nomeArquivo = nomeArquivo;
    }
    
    @Override
    public String toString() {
    	return "Código: " + codigo +
    			" | Descrição: " + descricao +
    			" | Preço: " + String.format("%.2f", preco) +
    			" | Imagem: " + nomeArquivo;
   }
}
 
