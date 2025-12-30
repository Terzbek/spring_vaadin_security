package com.event_platform.test.view;

import com.vaadin.flow.component.button.Button;
import com.vaadin.flow.component.orderedlayout.VerticalLayout;
import com.vaadin.flow.component.textfield.TextField;
import com.vaadin.flow.router.Route;
import com.vaadin.flow.server.auth.AnonymousAllowed;
import org.springframework.security.core.context.SecurityContextHolder;

@Route("") // Главная страница
public class MainView extends VerticalLayout {

    public MainView() {
        String username = SecurityContextHolder.getContext().getAuthentication().getName();

        add("Привет, " + username + "! Это ваша страница Vaadin.");

        TextField textField = new TextField("Введите что-нибудь");
        Button button = new Button("Нажми", e -> {
            add("Вы написали: " + textField.getValue());
        });

        add(textField, button);
    }
}