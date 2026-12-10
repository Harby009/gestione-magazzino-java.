class Prodotto{

    //Attributi
    private String codice;
    private String nome;
    private double prezzo;
    private int quantita;

    //Costruttori
    Prodotto(){
        this.codice=codice;
        this.nome=nome;
        this.prezzo=prezzo;
        this.quantita=quantita;
    }

    Prodotto(String codice, String nome, double prezzo, int quantita){
        this.codice=codice;
        this.nome=nome;
        this.prezzo=prezzo;
        this.quantita=quantita;
    }

    //Metodi
    String getCodice(){
        return codice;
    }

    String getNome(){
        return nome;
    }

    double getModello(){
        return prezzo;
    }

    int getQuantita(){
        return quantita;
    }

    void setCodice(String codice){
        this.codice=codice;
    }

    void setNome(String nome){
        this.nome=nome;
    }

    void setPrezzo(double prezzo){
        this.prezzo=prezzo;
    }

    void setQuantita(int quantita){
        this.quantita=quantita;
    }
    
    public String toString(){
        return codice+nome+prezzo+quantita;
    }
}