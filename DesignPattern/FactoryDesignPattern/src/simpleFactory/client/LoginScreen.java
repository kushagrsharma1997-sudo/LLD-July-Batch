package DesignPatterns.FactoryDesignPattern.src.simpleFactory.client;

import DesignPatterns.FactoryDesignPattern.src.simpleFactory.ButtonFactory;
import DesignPatterns.FactoryDesignPattern.src.simpleFactory.product.Button;

public class LoginScreen {

    public void render(String os) {

        // login screen render code....

        Button button = ButtonFactory.createButton(os);
        button.render();
    }
}
