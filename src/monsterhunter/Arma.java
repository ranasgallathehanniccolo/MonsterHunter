/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monsterhunter;

import java.util.List;

/**
 *
 * @author ranasgalla.niccolo
 */
public class Arma {

    private int id;
    private String name;
    private String type;
    private Attack attack;
    private Attributes attributes;
    private List<Element> elements;

    public static class Attack {

        public int display;
        public int raw;
    }

    public static class Attributes {

        public int affinity;
    }

    public static class Element {

        public String type;
        public int damage;
        public boolean hidden;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public String getType() {
        return type;
    }

    public int getRawAttack() {
        return attack != null ? attack.raw : 0;
    }

    public int getAffinity() {
        return attributes != null ? attributes.affinity : 0;
    }

    public List<Element> getElements() {
        return elements;
    }

    @Override
    public String toString() {
        String elem = (elements != null && !elements.isEmpty())
                ? elements.get(0).type + " (" + elements.get(0).damage + ")"
                : "Nessuno";
        return name + " [" + type + "] - Attacco: " + getRawAttack() + " | Elem: " + elem;
    }
}
