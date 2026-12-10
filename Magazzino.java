class Magazzino{

    //Attributi
    private Prodotto elencoProdotto[];
    private int nP;

    //Costruttori
    Magazzino(int capienzaMassima){
        this.nP=0;
        this.elencProdotto=new Prodotto[capienzaMassima];
    }

    //Metodi
    boolean aggiungiProdotto(Prodotto p){
        if(nP<elencoProdotto.length){
            elencoProdotto[nP]=p;
            nP++;
            return true;
        }
        return false;
    }

    void stampaInventario(){
        if(nP<0){
             for(int i=0;i<nP;i++){
            System.out.print(elencoProdotto[i]+"\n");
            }
        }else{
            System.out.println("Magazzino Vuoto!");
        }
    }

    Prodotto cercaPerCodice(String codice){
        for(int i=0;i<elencoProdotto.length;i++){
            if(codice.equalsIgnoreCase(elencoProdotto[i].getCodice())){
                return elencoProdotto[i];
            }
        }
        return null;
    }
}