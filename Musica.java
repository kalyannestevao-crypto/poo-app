package app;
public class Musica extends Midia {

    //Atributos

    private double duracao;
 
    //construtor

    public Musica(String nome, String dataCriada, double duracao) {
        super(nome, dataCriada);
        this.duracao = duracao;
}

    //Getters

    public double getDuracao() {
        return duracao;
    }

    //Setters

    public void setDuracao(double duracao) {
        this.duracao = duracao;
    }


    
    //Metodos

    public void tocar() {
        System.out.println("Tocando: " + getNome() + " (" + duracao + " min)" );

    }

     public void pausar() {
        System.out.println("Música \"" + getNome() + "\" pausada.");
    }
}

    


