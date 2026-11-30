package DesignPatterns.FactoryDesignPattern.src.simpleFactory;

import DesignPatterns.FactoryDesignPattern.src.simpleFactory.product.Button;
import DesignPatterns.FactoryDesignPattern.src.simpleFactory.product.LinuxButton;
import DesignPatterns.FactoryDesignPattern.src.simpleFactory.product.MacButton;
import DesignPatterns.FactoryDesignPattern.src.simpleFactory.product.WindowsButton;

public class ButtonFactory {

    public static Button createButton(String os) {

        if ("Windows".equalsIgnoreCase(os)) {
            return new WindowsButton();
        }
        else if ("Mac".equalsIgnoreCase(os)) {
            return new MacButton();
        }
        else if ("Linux".equalsIgnoreCase(os)) {
            return new LinuxButton();
        }

        throw new IllegalArgumentException("Unsupported OS: " + os);
    }
}
