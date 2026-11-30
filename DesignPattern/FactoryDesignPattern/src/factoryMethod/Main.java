package DesignPatterns.FactoryDesignPattern.src.factoryMethod;

import DesignPatterns.FactoryDesignPattern.src.factoryMethod.dialog.AndroidDialog;
import DesignPatterns.FactoryDesignPattern.src.factoryMethod.dialog.Dialog;
import DesignPatterns.FactoryDesignPattern.src.factoryMethod.dialog.MacDialog;
import DesignPatterns.FactoryDesignPattern.src.factoryMethod.dialog.WindowsDialog;

public class Main {

    public static void main(String[] args) {

        Dialog dialog = new WindowsDialog();
        dialog.render();

        System.out.println("------------------");

        dialog = new MacDialog();
        dialog.render();

        System.out.println("------------------");

        // New platform added without modifying the
        // existing creators.
        dialog = new AndroidDialog();
        dialog.render();
    }
}