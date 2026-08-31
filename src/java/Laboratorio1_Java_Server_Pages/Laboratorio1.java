package Laboratorio1_Java_Server_Pages;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public class Laboratorio1 {

    private String name;
    private String birthDate;

    public Laboratorio1() {
        name = null;
        birthDate = null;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getBirthDate() { return birthDate; }
    public void setBirthDate(String birthDate) { this.birthDate = birthDate; }

    public int getEdad() {
        if (birthDate == null || birthDate.isEmpty()) {
            return 0;
        }
        try {
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
            Date fechaNacimiento = sdf.parse(birthDate);
            Calendar cNacimiento = Calendar.getInstance();
            cNacimiento.setTime(fechaNacimiento);
            Calendar cHoy = Calendar.getInstance();
            int edad = cHoy.get(Calendar.YEAR) - cNacimiento.get(Calendar.YEAR);
            if (cHoy.get(Calendar.DAY_OF_YEAR) < cNacimiento.get(Calendar.DAY_OF_YEAR)) {
                edad--;
            }
            return edad;
        } catch (ParseException e) {
            return 0;
        }
    }
}