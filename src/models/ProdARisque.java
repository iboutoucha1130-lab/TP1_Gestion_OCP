package models;

public class ProdARisque extends Producteur {
    
    public ProdARisque(int id, String nom, int age, String dateEntree, int nbUnites) {
        super(id, nom, age, dateEntree, nbUnites);
    }
    
    public ProdARisque(String nom, int age, String dateEntree, int nbUnites) {
        super(nom, age, dateEntree, nbUnites);
    }
    
    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + 2000;
    }
}