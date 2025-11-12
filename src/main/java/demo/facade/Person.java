package demo.facade;

import java.util.ArrayList;
import java.util.Collection;
@Entity
public class Person {
    private int prsID;
    private String nom;
    private String prenom;
    private Collection<Address> adresses = new ArrayList<Address>();

    public Person(int prsID, String nom, String prenom) {
        this.prsID = prsID;
        this.nom = nom;
        this.prenom = prenom;
    }

    public int getPrsID() {
        return prsID;
    }

    public void setPrsID(int prsID) {
        this.prsID = prsID;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public Collection<Address> getAdresses() {
        return adresses;
    }

    public void setAdresses(Collection<Address> adresses) {
        this.adresses = adresses;
    }



}
