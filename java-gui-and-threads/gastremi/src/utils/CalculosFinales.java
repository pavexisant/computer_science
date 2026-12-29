/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import com.github.rcaller.rstuff.RCaller;
import com.github.rcaller.rstuff.RCallerOptions;
import com.github.rcaller.rstuff.RCode;

/**
 *
 * @author pavex
 */
public class CalculosFinales {

    // Variables de la persona BMR * AF
    double proteinas;
    double carbohidratos;
    double lipidos;
    double pesoKg;
    double alturaCm;
    int edad;
    String sexo;
    double nivelActividad;


    // Calculos
    double tdee;
    double tef;

    double[] macrosRecomendadas; // Macros recomendadas
    double caloriasRecomendadas;
    double[] macrosConsumidas; // Macros consumidas
    double caloriasConsumidas;

    public CalculosFinales(double pesoKg, double alturaCm, int edad, int sexo, int nivelActividad, double proteinas, double carbohidratos, double lipidos, double[] macrosConsumidas) {
        this.pesoKg = pesoKg;
        this.alturaCm = alturaCm;
        this.edad = edad;
        if (sexo == 0) {
            this.sexo = "M";
        } else {
            this.sexo = "F";
        }
        switch (nivelActividad) {
            case 0:
                this.nivelActividad = 1.2;
                break;
            case 1:
                this.nivelActividad = 1.375;
                break;
            case 2:
                this.nivelActividad = 1.55;
                break;
            case 3:
                this.nivelActividad = 1.725;
                break;
            case 4:
                this.nivelActividad = 1.725;
                break;
            default:
                this.nivelActividad = 1.2;
                break;
        }
        this.proteinas = proteinas / 100;
        this.carbohidratos = carbohidratos / 100;
        this.lipidos = lipidos / 100;
        this.macrosConsumidas = macrosConsumidas;
    }
/*
    public enum Sexo {
        M, F
    }

    public enum NivelActividad {
        SEDENTARIO, // 0 ~ 200 kcal | Oficinista, estudiante
        LIGERO, // 200 ~ 300 kcal | Caminata corta, tareas domesticas
        MODERADO, // 200 ~ 300 kcal | Gimnasio, deportes
        ACTIVO, // 200 ~ 300 kcal | Entrenamiento intensivo
        MUY_ACTIVO       // 200 ~ 300 kcal | Atleta, trabajador físico
    }

    public static double calcularBMR(double pesoKg, double alturaCm, int edad, Sexo sexo) {
        if (sexo == Sexo.M) {
            return 10 * pesoKg + 6.25 * alturaCm - 5 * edad + 5;
        } else {
            return 10 * pesoKg + 6.25 * alturaCm - 5 * edad - 161;
        }
    }

    public static double calcularAF(double bmr, NivelActividad nivelActividad) {
        switch (nivelActividad) {
            case SEDENTARIO:
                return bmr * 1.2;
            case LIGERO:
                return bmr * 1.375;
            case MODERADO:
                return bmr * 1.55;
            case ACTIVO:
                return bmr * 1.725;
            case MUY_ACTIVO:
                return bmr * 1.9;
            default:
                return bmr;
        }
    }

    public double calcularTEF() {
        return calcularCaloriasIN();
    }

    public double calcularCaloriasIN() {
        return proteinas * 4 + carbohidratos * 4 + lipidos * 9;
    }

    public double calcularTDEE() {
        bmr = calcularBMR(pesoKg, alturaCm, edad, sexo);
        bmr = calcularAF(bmr, nivelActividad);
        cin = calcularCaloriasIN();
        tef = cin * 0.1;
        tdee = bmr + tef;
        return tdee;
    }

    public void calcularMacros() {
        macrosRecomendadas[1] = tdee * proteinas / 4;
        macrosRecomendadas[0] = tdee * carbohidratos / 4;
        macrosRecomendadas[2] = tdee * lipidos / 9;
    }
*/
    public void calcularMacrosRecomendadasR() {
    RCaller caller = RCaller.create();
    RCode code = RCode.create();

    String rCode = """
        peso_kg <- %pesoKg%
        altura_cm <- %alturaCm%
        edad <- %edad%
        sexo <- "%sexo%"
        nivel_actividad <- %nivelActividad%
        proteinas_p <- %proteinas%
        carbohidratos_p <- %carbohidratos%
        lipidos_p <- %lipidos%

        consumidas <- c(%macrosConsumidas%)

        bmr <- if (sexo == "M") {
            10 * peso_kg + 6.25 * altura_cm - 5 * edad + 5
        } else {
            10 * peso_kg + 6.25 * altura_cm - 5 * edad - 161
        }

        af <- bmr * nivel_actividad
        tef <- 0.1 * (consumidas[2] * 4 + consumidas[1] * 4 + consumidas[3] * 9)
        tdee <- af + tef

        carbohidratos_g <- tdee * carbohidratos_p / 4
        proteinas_g <- tdee * proteinas_p / 4
        lipidos_g <- tdee * lipidos_p / 9

        macrosRecomendadas <- c(carbohidratos_g, proteinas_g, lipidos_g)
        caloriasConsumidas <- consumidas[1] * 4 + consumidas[2] * 4 + consumidas[3] * 9
        caloriasRecomendadas <- macrosRecomendadas[1] * 4 + macrosRecomendadas[2] * 4 + macrosRecomendadas[3] * 9          
    """;

    rCode = rCode
        .replace("%pesoKg%", String.valueOf(pesoKg))
        .replace("%alturaCm%", String.valueOf(alturaCm))
        .replace("%edad%", String.valueOf(edad))
        .replace("%sexo%", sexo)
        .replace("%nivelActividad%", String.valueOf(nivelActividad))
        .replace("%proteinas%", String.valueOf(proteinas))
        .replace("%carbohidratos%", String.valueOf(carbohidratos))
        .replace("%lipidos%", String.valueOf(lipidos))
        .replace("%macrosConsumidas%", 
            macrosConsumidas[0] + ", " + macrosConsumidas[1] + ", " + macrosConsumidas[2]);

    code.addRCode(rCode);
    caller.setRCode(code);

    // Ejecutar y obtener resultados
    caller.runAndReturnResult("list(macrosRecomendadas=macrosRecomendadas, caloriasConsumidas=caloriasConsumidas, caloriasRecomendadas=caloriasRecomendadas, tef=tef)");
    macrosRecomendadas = caller.getParser().getAsDoubleArray("macrosRecomendadas");
    
caloriasConsumidas = caller.getParser().getAsDoubleArray("caloriasConsumidas")[0];

caloriasRecomendadas = caller.getParser().getAsDoubleArray("caloriasRecomendadas")[0];

tef = caller.getParser().getAsDoubleArray("tef")[0];
}

    public double getTdee() {
        return tdee;
    }

    public double[] getMacrosRecomendadas() {
        return macrosRecomendadas;
    }

    public double getCaloriasRecomendadas() {
        return caloriasRecomendadas;
    }

    public double[] getMacrosConsumidas() {
        return macrosConsumidas;
    }

    public double getCaloriasConsumidas() {
        return caloriasConsumidas;
    }
    
    

}
