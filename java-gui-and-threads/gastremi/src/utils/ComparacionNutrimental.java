/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import com.github.rcaller.rstuff.RCaller;
import com.github.rcaller.rstuff.RCode;

/**
 *
 * @author pavex
 */
public class ComparacionNutrimental {
   
    double[] macrosConsumidas;
    double[] macrosRecomendadas;

    public ComparacionNutrimental(double[] macrosConsumidas, double[] macrosRecomendadas) {
        this.macrosConsumidas = macrosConsumidas;
        this.macrosRecomendadas = macrosRecomendadas;
    }
    /*
    public void graficas() {
        double[] recomendadas = getRecommendedMacros(bmr, carbohidratos, proteinas, lipidos);
        
        // Input data
        String[] nutrientes = {"Carbohidratos", "Proteinas", "Lipidos"};
        
        RCaller caller = RCaller.create();
        RCode code = RCode.create();

        // Pass variables to R
        code.addDoubleArray("recomendadas", recomendadas);
        code.addDoubleArray("consumidas", consumidas);
        code.addStringArray("nutrientes", nutrientes);

        // R code to compare in a grouped bar chart
        code.addRCode("""
            library(ggplot2)
            dir.create("imagenes", showWarnings = FALSE)
                      
                      diferencia <- recomendadas - consumidas
            
            df <- data.frame(
              Nutriente = factor(rep(nutrientes, 3), levels = nutrientes),
                            Valor = c(recomendadas, consumidas, diferencia),
                            Tipo = rep(c("Recomendadas", "Consumidas", "Diferencia"), each = length(nutrientes))
            )
            
            png("imagenes/Comparacion.png", width = 600, height = 400)
            ggplot(df, aes(x = Nutriente, y = Valor, fill = Tipo)) +
                            geom_bar(stat = "identity", position = "dodge") +
                            theme_minimal() +
                            ylab("Gramos") +
                            ggtitle("Comparacion de Macronutrientes") +
                            scale_fill_manual(values = c(
                              "Recomendadas" = "#1f77b4",
                              "Consumidas" = "#ff7f0e",
                              "Diferencia" = "#2ca02c"
                            ))
            dev.off()
        """);

        try {
            caller.setRCode(code);
            caller.runOnly();
            System.out.println("Gráfico generado en: imagenes/Comparacion.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public static double[] getRecommendedMacros(double bmr, double carb, double prot, double lipidos) {
    // Calculate calories per macro
    double kcalCarbs = bmr * carb;
    double kcalProteins = bmr * prot;
    double kcalFats = bmr * lipidos;

    // Convert to grams
    double gramsCarbs = kcalCarbs / 4.0;
    double gramsProteins = kcalProteins / 4.0;
    double gramsFats = kcalFats / 9.0;

    return new double[] { gramsCarbs, gramsProteins, gramsFats };
}
*/
    
    public void graficasComparativas() {
        
        // Input data
        String[] nutrientes = {"Carbohidratos", "Proteinas", "Lipidos"};
        
        RCaller caller = RCaller.create();
        RCode code = RCode.create();

        // Pass variables to R
        code.addDoubleArray("recomendadas", macrosRecomendadas);
        code.addDoubleArray("consumidas", macrosConsumidas);
        code.addStringArray("nutrientes", nutrientes);

        // R code to compare in a grouped bar chart
        code.addRCode("""
            library(ggplot2)
            dir.create("imagenes", showWarnings = FALSE)
                      
                      diferencia <- recomendadas - consumidas
            
            df <- data.frame(
              Nutriente = factor(rep(nutrientes, 3), levels = nutrientes),
                            Valor = c(recomendadas, consumidas, diferencia),
                            Tipo = rep(c("Recomendadas", "Consumidas", "Diferencia"), each = length(nutrientes))
            )
            
            png("imagenes/Comparacion.png", width = 600, height = 400)
            ggplot(df, aes(x = Nutriente, y = Valor, fill = Tipo)) +
                            geom_bar(stat = "identity", position = "dodge") +
                            theme_minimal() +
                            ylab("Gramos") +
                            ggtitle("Comparacion de Macronutrientes") +
                            scale_fill_manual(values = c(
                              "Recomendadas" = "#1f77b4",
                              "Consumidas" = "#ff7f0e",
                              "Diferencia" = "#2ca02c"
                            ))
            dev.off()
        """);

        try {
            caller.setRCode(code);
            caller.runOnly();
            System.out.println("Gráfico generado en: imagenes/Comparacion.png");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
