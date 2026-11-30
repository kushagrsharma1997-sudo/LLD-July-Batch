package DesignPatterns.FactoryDesignPattern.src.simpleFactory.client;

import DesignPatterns.FactoryDesignPattern.src.simpleFactory.ButtonFactory;
import DesignPatterns.FactoryDesignPattern.src.simpleFactory.product.Button;

public class SettingsScreen {

    public void render(String os) {

        Button button = ButtonFactory.createButton(os);
        button.render();
    }
}
