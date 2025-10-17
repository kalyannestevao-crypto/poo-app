package app;
public class Artista extends Midia {
    
     // Atributos

    private String generoMusical;

    // Construtor

    public Artista(String nome, String generoMusical, String dataCriada) {
        super(nome, dataCriada);
        this.generoMusical = generoMusical;
    }

    // Getters


    public String getGeneroMusical() {
        return generoMusical;
    }

    // Setters


    public void setGeneroMusical(String generoMusical) {
        this.generoMusical = generoMusical;
    }

    // Métodos 

    public void apresentar() {
        System.out.println("Artista: " + getNome() + ", gênero: " + generoMusical);
    }

    public void atualizarEstilo(String novoGenero) {
    System.out.println(getNome() + " agora atua no gênero " + novoGenero);
    this.generoMusical = novoGenero;
}

   
}
