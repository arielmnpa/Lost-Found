package com.mycompany.lostfoundproject.service;

import com.mycompany.lostfoundproject.model.ModelLostFound;
import com.mycompany.lostfoundproject.repository.LostFoundRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class LostFoundService {

    @Autowired
    private LostFoundRepository repository;

    public void saveItem(ModelLostFound item) {
        repository.save(item);
    }

    public ModelLostFound getItem(int id) {
        return repository.findById(id).orElse(null);
    }

    public void updateItem(ModelLostFound item) {
        repository.save(item);
    }

    public void deleteItem(int id) {
        repository.deleteById(id);
    }

    public List<ModelLostFound> getAllItems() {
        return repository.findAll();
    }
}