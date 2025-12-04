package com.mycompany.lostfoundproject;

import com.mycompany.lostfoundproject.controller.LostFoundController;
import com.mycompany.lostfoundproject.view.LostFoundView;
import com.mycompany.lostfoundproject.service.LostFoundService;
import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LostFoundApp implements ApplicationRunner {

    @Autowired
    private LostFoundService lostFoundService;

    public static void main(String[] args) {
        System.setProperty("java.awt.headless", "false");

        ApplicationContext context = SpringApplication.run(LostFoundApp.class, args);

        LostFoundController controller = context.getBean(LostFoundController.class);
        LostFoundView lostFoundView = new LostFoundView(controller);
        lostFoundView.setVisible(true);
    }

    @Override
    public void run(ApplicationArguments args) throws Exception {
    }
}