package app;
public class Midia {

 // Atributos

    private String nome ;
    private String dataCriada;

    // Construtor

    public Midia(String nome, String dataCriada) {
        this.nome = nome;
        this.dataCriada = dataCriada;
    }

    // Getters


    public String getNome() {
        return nome;
    }

    public String getDataCriada() {
        return dataCriada;
    }

    // Setters

  public void setNome(String nome) {
        this.nome = nome;
    }

    public void setDataCriada(String dataCriada) {
        this.dataCriada = dataCriada;
    }


    // Métodos 

        public void tocar() {
        System.out.println("Tocando: " + nome);

    }

     public void pausar() {
        System.out.println("Música \"" + nome + "\" pausada.");
    }
}

   

