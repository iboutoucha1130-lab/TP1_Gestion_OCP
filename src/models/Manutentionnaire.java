package models;

public class Manutentionnaire extends Employe {
    
    protected int nbHeures;
    
    public Manutentionnaire(int id, String nom, int age, String dateEntree, int nbHeures) {
        super(id, nom, age, dateEntree);
        this.nbHeures = nbHeures;
    }
    
    public Manutentionnaire(String nom, int age, String dateEntree, int nbHeures) {
        super(nom, age, dateEntree);
        this.nbHeures = nbHeures;
    }
    
    @Override
    public double calculerSalaire() {
        return nbHeures * 650;
    }
}