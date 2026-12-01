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
public class Mostro {

    private int id;
    private String name;
    private String type; //small, large
    private List<String> elements;
    private List<Resistance> resistances;
    private List<Weakness> weaknesses;

    public static class Resistance {

        public String element;
        public String condition;
    }

    public static class Weakness {

        public String element;
        public int stars;
        public String condition;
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

    public List<String> getElements() {
        return elements;
    }

    public List<Resistance> getResistances() {
        return resistances;
    }

    public List<Weakness> getWeaknesses() {
        return weaknesses;
    }

    @Override
    public String toString() {
        return name + " (" + type + ")";
    }
}
