package pacoteinstrumento;

public class Instrumento {
    // Atributos privados
    private String nome;
    private double peso;
    private String cor;
    private String material;
    private double valor;
    private boolean emUso;

    // Construtor
    public Instrumento(String nome, double peso, String cor, String material, double valor) {
        this.nome = nome;
        this.peso = peso;
        this.cor = cor;
        this.material = material;
        this.valor = valor;
        this.emUso = false;
    }

    // Getters e Setters
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public double getPeso() { return peso; }
    public void setPeso(double peso) { this.peso = peso; }

    public String getCor() { return cor; }
    public void setCor(String cor) { this.cor = cor; }

    public String getMaterial() { return material; }
    public void setMaterial(String material) { this.material = material; }

    public double getValor() { return valor; }
    public void setValor(double valor) { this.valor = valor; }

    public boolean isEmUso() { return emUso; }
    public void setEmUso(boolean emUso) { this.emUso = emUso; }
gi
        System.out.printf("%s (%s, %.2f kg, R ``$%.2f)\n", nome, material, peso, valor);
    }
}



