/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 *
 * @author pavex
 */
public class HashMapAlimento {
    Map<String, List<String>> groups;
    
    public void inicializar() {
        groups = new HashMap<>();
        
        groups.put("Verduras y Frutas", Arrays.asList("Fruits and Fruit Juices", "Vegetables and Vegetable Products", "American Indian/Alaska Native Foods"));
        groups.put("Cereales y legumbres", Arrays.asList("Nut and Seed Products", "Legumes and Legume Products", "Baked Products", "Breakfast Cereals", "Cereal Grains and Pasta"));
        groups.put("Lácteos", Arrays.asList("Dairy and Egg Products"));
        groups.put("Carnes", Arrays.asList("Beef Products", "Poultry Products", "Lamb, Veal, and Game Products", "Finfish and Shellfish Products", "Sausages and Luncheon Meats"));
        groups.put("Grasas y aceites", Arrays.asList("Fats and oils"));
        
    }
    
    public Map<String, List<String>> getMapa() {
        return groups;
    }
}
