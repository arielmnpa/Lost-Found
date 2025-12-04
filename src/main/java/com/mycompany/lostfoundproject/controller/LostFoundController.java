package com.mycompany.lostfoundproject.controller;

import com.mycompany.lostfoundproject.model.ModelLostFound;
import com.mycompany.lostfoundproject.service.LostFoundService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import java.util.List;

@Component
public class LostFoundController {

    @Autowired
    private LostFoundService lostFoundService;

    public void addItem(ModelLostFound item) {
        lostFoundService.saveItem(item);
    }

    public ModelLostFound getItem(int id) {
        return lostFoundService.getItem(id);
    }

    public void updateItem(ModelLostFound item) {
        lostFoundService.updateItem(item);
    }

    public void deleteItem(int id) {
        lostFoundService.deleteItem(id);
    }

    public List<ModelLostFound> getAllItems() {
        return lostFoundService.getAllItems();
    }
}