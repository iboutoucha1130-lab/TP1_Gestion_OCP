package models;

public class ManutARisque extends Manutentionnaire {
    
    public ManutARisque(int id, String nom, int age, String dateEntree, int nbHeures) {
        super(id, nom, age, dateEntree, nbHeures);
    }
    
    public ManutARisque(String nom, int age, String dateEntree, int nbHeures) {
        super(nom, age, dateEntree, nbHeures);
    }
    
    @Override
    public double calculerSalaire() {
        return super.calculerSalaire() + 2000;
    }
}