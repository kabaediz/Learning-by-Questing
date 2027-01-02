package de.htw.learning_by_questing;

import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

// Ein fertiges Thema aus unserem Katalog, z. B. "Vue" im Modul "Webtechnologien"
@Entity
public class TopicEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String module;

    @Enumerated(EnumType.STRING)   // speichert "EASY" als Text statt als Zahl
    private Difficulty difficulty;

    public TopicEntity() {}   // leerer Konstruktor wird von Hibernate benötigt

    public TopicEntity(String title, String module, Difficulty difficulty) {
        this.title = title;
        this.module = module;
        this.difficulty = difficulty;
    }

    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getModule() {return module;}
    public void setModule(String module) {this.module = module;}

    public Difficulty getDifficulty() {return difficulty;}
    public void setDifficulty(Difficulty difficulty) {this.difficulty = difficulty;}
}
