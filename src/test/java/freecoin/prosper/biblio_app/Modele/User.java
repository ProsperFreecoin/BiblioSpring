package freecoin.prosper.biblio_app.Modele;

import jakarta.persistence.*;
import lombok.Data;

//Differentes annotations
@Entity //Permet de dire à Hibernate(qui cré les tables ou dis au sql de créer tel ou tel) que cette classe represente une table en BD
@Data  // Permet de générer automatiquement les getters,setters,toString,equals,hashcode  de la Classe (de la bibliothèque lambot)
//
@Table(name = "users") //Donne les infos sur la table à créer. Elle dis à Hibernate que cette table correspond à celle de la BD(ayant le meme nom)
public class User {
    @Id  //Id pour identifier chaque ligne
    @GeneratedValue(strategy = GenerationType.IDENTITY)  //La BD va générer l'ID

    //Declaration des attributs
    private Long id;
    private String nom;
    private String prenom;
    private String email;

    @Column(name = "phone_nimber")//Cette annotation permet de faire le lien de correspondance entre le phoneNumber de la classe à celui de la BD(meme chose)
    private String phoneNumber;
    private String password;
}
