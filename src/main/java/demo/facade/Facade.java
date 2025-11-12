package demo.facade;

import java.util.Collection;
import java.util.Hashtable;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Facade {
  
    private Hashtable<Integer, Person> personnes = new Hashtable<>();
    private Hashtable<Integer, Address> adresses = new Hashtable<>();

    @PostMapping("/ajoutPers")
    public void ajoutPers(@RequestParam("nom") String nom,@RequestParam("prenom") String prenom) {
        int id = personnes.size() + 1;
        personnes.put(id, new Person(id, nom, prenom));
    }

    @PostMapping("/ajoutAdr")
    public void ajoutAdr(@RequestParam("rue") String rue,@RequestParam("ville") String ville) {
        int id = adresses.size() + 1;
        adresses.put(id, new Address(id, rue, ville));
    }

    @PostMapping("/associer")
    public void associer(@RequestParam("idp") int prsID,@RequestParam("ida") int adrID) {
        Person p = personnes.get(prsID);
        Address a = adresses.get(adrID);

        p.getAdresses().add(a);
    }

    @GetMapping("/listeAllPerson")
    public Collection<Person> listeAllPerson() {
        return personnes.values();
    }

    @GetMapping("/listeAllAddresses")
    public Collection<Address> listeAllAddresses() {
        return adresses.values();
    }

    public Facade() {
        personnes.put(1, new Person(1, "Lynca", "reine"));
        personnes.put(2, new Person(2, "keza", "Kamikazi"));

        adresses.put(1, new Address(1, "kigobe", "buja"));
        adresses.put(2, new Address(2, "Kamenge", "buja"));
    }

}
