package freecoin.prosper.biblio_app.Modele;


import jakarta.persistence.*;
import lombok.Data;

//Differentes annotations
@Entity  //Permet de dire à Hibernate(qui cré les tables ou dis au sql de créer tel ou tel) que cette classe represente une table en BD
@Data  // Permet de générer automatiquement les getters,setters,toString,equals,hashcode  de la Classe
//
@Table(name = "books") //Donne les infos sur la table à créer. Elle dis à Hibernate que cette table correspond à celle de la BD(ayant le meme nom)

public class Book {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
    private String title;

    @Column(name = "nbr_disponible")
    private Integer nbrDisponible;

    @Column(name = "nbr_total")
    private Integer nbrTotal;

}
