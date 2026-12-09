package de.htw.learning_by_questing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class QuestService {

    @Autowired
    QuestRepository repo;

    public QuestEntity save(QuestEntity quest) {
        return repo.save(quest);
    }

    public Iterable<QuestEntity> getAll() {
        return repo.findAll();
    }
}