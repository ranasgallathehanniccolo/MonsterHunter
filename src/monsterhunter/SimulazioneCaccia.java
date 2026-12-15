/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monsterhunter;
import java.util.List;
import java.util.Random;
/**
 *
 * @author ranasgalla.niccolo
 */
public class SimulazioneCaccia {
    
    public String avviaCaccia(Arma arma, List<Armatura> pezziArmatura, Mostro mostro) {
        // 1. Calcolo Difesa Totale dall'armatura
        int difesaTotale = 0;
        for (Armatura pezzo : pezziArmatura) {
            difesaTotale += pezzo.getBaseDefense();
        }
    }
}
