/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import javax.swing.ComboBoxModel;
import javax.swing.DefaultListModel;
import org.json.JSONArray;
import org.json.JSONObject;

/**
 *
 * @author pavex
 */
public class USDAListaAlimentos {

    // Clave de la API de USDA. Sin la variable de entorno usa la clave publica de prueba
    private static final String API_KEY = System.getenv().getOrDefault("USDA_API_KEY", "DEMO_KEY");

    private javax.swing.JList<Alimento> jList;
    private javax.swing.JComboBox<String> jCmb;
    private String nombre;
    private String categoria;
    private String pagina;
    private List<Alimento> listaIds;
    DefaultListModel<Alimento> modeloAliPlatillos;

    public USDAListaAlimentos(javax.swing.JList<Alimento> jList, String pagina) {
        this.jList = jList;
        this.pagina = pagina;
    }

    public USDAListaAlimentos(javax.swing.JList<Alimento> jList, javax.swing.JComboBox<String> jCmb, String nombre, String categoria, String pagina) { // implements Runnable 
        this.jList = jList;
        this.jCmb = jCmb;
        this.nombre = nombre;
        this.categoria = categoria;
        this.pagina = pagina;
    }
    
    public USDAListaAlimentos(javax.swing.JList<Alimento> jList, List<Alimento> listaIds, DefaultListModel<Alimento> modeloAliPlatillos) {
        this.listaIds = listaIds;
        this.jList = jList;
        this.modeloAliPlatillos = modeloAliPlatillos;
    }

    public void consultarMostrarAlimentos() {
        try {
            HashMapAlimento l = new HashMapAlimento();
            l.inicializar();
             Map<String, List<String>> listaCategorias = l.getMapa();
            
            // URL to connect
            String urlString = "https://api.nal.usda.gov/fdc/v1/foods/search"
                    + "?query=" + nombre
                    + "&dataType=Foundation,SR%20Legacy"
                    + "&pageSize=10"
                    + "&pageNumber=" + pagina
                    + "&sortBy=dataType.keyword"
                    + "&sortOrder=asc"
                    + "&api_key=" + API_KEY;

            // Create URL object
            URL url = new URL(urlString);

            // Open connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            // Check response code
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                // Read response
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // Parse JSON response
                JSONObject jsonResponse = new JSONObject(response.toString());
                JSONArray foods = jsonResponse.getJSONArray("foods"); // Obtain foods array

                jCmb.removeAllItems();
                // Obtain and fill number of pages for disposition
                for (int i = 1; i <= jsonResponse.getInt("totalPages"); i++) {
                    jCmb.addItem(String.valueOf(i));
                }

                // Llenar la JList
                javax.swing.DefaultListModel<Alimento> listaAlimentos = new javax.swing.DefaultListModel<>();
                for (int i = 0; i < foods.length(); i++) {
                    JSONObject food = foods.getJSONObject(i);
                    if (!categoria.equals("Todo")) {
                        if (listaCategorias.get(categoria).contains(food.getString("foodCategory"))) {
                            Alimento alimento = new Alimento(food.getInt("fdcId"), food.getString("description"));
                            listaAlimentos.addElement(alimento);
                        }
                    } else {
                        Alimento alimento = new Alimento(food.getInt("fdcId"), food.getString("description"));
                            listaAlimentos.addElement(alimento);
                    }
                }
                jList.setModel(listaAlimentos);

            } else {
                System.out.println("GET request failed! Response Code: " + responseCode);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    public void obtenerNombreAlimentos() {
        try {
            String alimentos = listaIds.stream()
    .map(Alimento::getIdString)
    .collect(Collectors.joining("&fdcIds="));
            // URL to connect
            String urlString = "https://api.nal.usda.gov/fdc/v1/foods"
                    + "?fdcIds=" + alimentos;
            urlString += "&format=abridged&nutrients=0"
                    + "&api_key=" + API_KEY;
            // Create URL object
            URL url = new URL(urlString);

            // Open connection
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");

            // Check response code
            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                // Read response
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                String inputLine;
                StringBuilder response = new StringBuilder();

                while ((inputLine = in.readLine()) != null) {
                    response.append(inputLine);
                }
                in.close();

                // Parse JSON response
                JSONArray foods = new JSONArray(response.toString());

                // Llenar la JList
                for (int i = 0; i < foods.length(); i++) {
                    JSONObject food = foods.getJSONObject(i);
                        Alimento alimento = new Alimento(new Alimento(food.getInt("fdcId"), food.getString("description")), listaIds.get(i).getCantidad());
                            modeloAliPlatillos.addElement(alimento);
                }
                jList.setModel(modeloAliPlatillos);

            } else {
                System.out.println("GET request failed! Response Code: " + responseCode);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
