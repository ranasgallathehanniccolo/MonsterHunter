/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monsterhunter;

/**
 *
 * @author ranasgalla.niccolo
 */
public class Armatura {

    private int id;
    private String name;
    private String type; //head, chest, gloves, waist, legs
    private String rank;
    private Defense defense;
    private Resistances resistances;

    public static class Defense {

        public int base;
        public int max;
        public int augmented;
    }

    public static class Resistances {

        public int fire;
        public int water;
        public int ice;
        public int thunder;
        public int dragon;

        public int getByElement(String elemento) {
            if (elemento == null) {
                return 0;
            }
            switch (elemento.toLowerCase()) {
                case "fire":
                    return fire;
                case "water":
                    return water;
                case "ice":
                    return ice;
                case "thunder":
                    return thunder;
                case "dragon":
                    return dragon;
                default:
                    return 0;
            }
        }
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

    public int getBaseDefense() {
        return defense != null ? defense.base : 0;
    }

    public Resistances getResistances() {
        return resistances;
    }

    @Override
    public String toString() {
        return name + " (" + type + ") - Difesa: " + getBaseDefense();
    }
}
