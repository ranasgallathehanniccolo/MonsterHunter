/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package monsterhunter;
import com.google.gson.Gson;
import java.io.FileReader;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;
/**
 *
 * @author ranasgalla.niccolo
 */
public class CaricamentoDati {

    private final Gson gson = new Gson();

    public List<Arma> caricaArmi() throws IOException {
        FileReader reader = new FileReader("armi.json");
        Arma[] armi = gson.fromJson(reader, Arma[].class);
        reader.close();
        return Arrays.asList(armi);
    }

    public List<Armatura> caricaArmature() throws IOException {
        FileReader reader = new FileReader("armature.json");
        Armatura[] armature = gson.fromJson(reader, Armatura[].class);
        reader.close();
        return Arrays.asList(armature);
    }

    public List<Mostro> caricaMostri() throws IOException {
        FileReader reader = new FileReader("mostri.json");
        Mostro[] mostri = gson.fromJson(reader, Mostro[].class);
        reader.close();
        return Arrays.asList(mostri);
    }
}
