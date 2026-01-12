package freecoin.prosper.biblio_app.Modele;


import jakarta.persistence.*;
import lombok.Data;

import java.util.Date;

//Differentes annotations
@Entity//Permet de dire à Hibernate(qui cré les tables ou dis au sql de créer tel ou tel) que cette classe represente une table en BD
@Data  // Permet de générer automatiquement les getters,setters,toString,equals,hashcode  de la Classe
//
@Table(name = "empruntLIvre") //Donne les infos sur la table à créer. Elle dis à Hibernate que cette table correspond à celle de la BD(ayant le meme nom)

public class EmpruntLivre {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    @Column(name = "date_emprunt")
    private Date dateEmprunt;
    @Column(name = "date_reout_estimer")
    private Date dateRetourEstimer;
    @Column(name = "date_retour")
    private Date dateRetour;
    //Association entre Client et livre

    @ManyToOne //Specification du type de rélation
    @JoinColumn(name = "client_id")//joindre la table client à celle des emprunts(table etangère)
    private Client client;
    @ManyToOne
    @JoinColumn(name = "book_id")
    private Book livre;
}
