package DesignPatterns.FactoryDesignPattern.src.abstractFactory;

import DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory.GUIFactory;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory.LinuxFactory;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory.MacFactory;
import DesignPatterns.FactoryDesignPattern.src.abstractFactory.factory.WindowsFactory;

public class Main {

    public static void main(String[] args) {

        String os = "Mac";

        GUIFactory factory;

        if ("Windows".equalsIgnoreCase(os)) {
            factory = new WindowsFactory();
        }
        else if ("Mac".equalsIgnoreCase(os)) {
            factory = new MacFactory();
        }
        else if ("Linux".equalsIgnoreCase(os)) {
            factory = new LinuxFactory();
        }
        else {
            throw new IllegalArgumentException("Unsupported OS: " + os);
        }

        Application application = new Application(factory);
        application.renderUI();
    }
}
