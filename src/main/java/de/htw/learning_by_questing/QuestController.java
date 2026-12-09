package de.htw.learning_by_questing;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin
@RestController
public class QuestController {

    @Autowired
    QuestService service;

    @GetMapping("/quests")
    public Iterable<QuestEntity> getAllQuests() {
        return service.getAll();
    }

    @PostMapping("/quests")
    public QuestEntity createQuest(@RequestBody QuestEntity quest) {
        return service.save(quest);
    }
}