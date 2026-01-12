package freecoin.prosper.biblio_app.Modele;


import jakarta.persistence.*;
import lombok.Data;

//Differentes annotations
@Entity//Permet de dire à Hibernate(qui cré les tables ou dis au sql de créer tel ou tel) que cette classe represente une table en BD
@Data  // Permet de générer automatiquement les getters,setters,toString,equals,hashcode  de la Classe

@Table(name = "clientBiblio") //Donne les infos sur la table à créer. Elle dis à Hibernate que cette table correspond à celle de la BD(ayant le meme nom)

public class Client {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String nom;
    private String email;
    @Column(name = "phone_number")//
    private String phoneNumber;

}
