package models;

public class Producteur extends Employe {
    
    protected int nbUnites;
    
    public Producteur(int id, String nom, int age, String dateEntree, int nbUnites) {
        super(id, nom, age, dateEntree);
        this.nbUnites = nbUnites;
    }
    
    public Producteur(String nom, int age, String dateEntree, int nbUnites) {
        super(nom, age, dateEntree);
        this.nbUnites = nbUnites;
    }
    
    @Override
    public double calculerSalaire() {
        return nbUnites * 5;
    }
}