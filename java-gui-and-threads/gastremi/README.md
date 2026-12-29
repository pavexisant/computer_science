# Gastremi: recipes and nutrition

Desktop app to build recipes with foods from a public database, and to compare what a person eats with what they need. It connects four things in one Java program: a Swing interface, a web API, a SQLite database and R.

**Built with:** Java 22, Swing, SQLite, R · **Date:** April–June 2025

![Editing a recipe: foods found on the left, ingredients of the recipe on the right](screenshot.png)

## What it does

- **Recipes:** add, look up, edit and delete them, with their ingredients and quantities.
- **Ingredients:** search thousands of foods in [USDA FoodData Central](https://fdc.nal.usda.gov), filter them by food group and move between pages of results.
- **Nutrition:** calculate the carbohydrates, protein and fat a person needs from their weight, height, age, sex and activity.
- **Comparison:** draw what they ate next to what they need, and say what to eat more or less of.

![Chart of consumed and recommended grams for each nutrient](chart.png)

## How it works

### 1. API calls

`USDAListaAlimentos.java` calls two endpoints with `HttpURLConnection` and reads the JSON answers with `org.json`:

| Endpoint | Used for |
|---|---|
| `/foods/search` | Searching by name. It asks for 10 foods per page, and `totalPages` fills the page selector |
| `/foods` | Opening a saved recipe. It asks for all its ingredients in one request, by their ids |

The recipe only stores the id of each food, so the names always come from the USDA.

### 2. Mapping

- **Food groups:** the USDA uses its own categories in English. `HashMapAlimento.java` is a `Map<String, List<String>>` that groups 15 of them into five in Spanish. For example, "Carnes" covers beef, poultry, lamb, fish and sausages. The search uses it to filter the results.
- **JSON to objects:** each food in the answer becomes an `Alimento` with its id, name and quantity. Its `toString` method lets a Swing list show it directly.

### 3. Database

SQLite stores the recipes in `Platillos`, and `Platillos_Alimentos` links each recipe to its foods and quantities. When a recipe is deleted, `ON DELETE CASCADE` removes its ingredients too.

The recipe search in `BDPlatillos.java` builds its `WHERE` with only the filters in use, and passes the values as parameters of a `PreparedStatement`.

### 4. R calls

Java runs R twice, through RCaller:

1. **Calculation** (`CalculosFinales.java`): Java fills an R script with the person's data, R does the math, and Java reads the results back as arrays.
2. **Chart** (`ComparacionNutrimental.java`): Java sends the arrays, R draws a bar chart with `ggplot2` and saves it as a PNG, and Swing shows the picture.

The script uses the Mifflin-St Jeor equation. In short:

```r
bmr  <- 10 * peso_kg + 6.25 * altura_cm - 5 * edad + 5   # men; for women, - 161 instead of + 5
af   <- bmr * nivel_actividad                            # from 1.2 to 1.725
tef  <- 0.1 * calories_eaten                             # energy used to digest food
tdee <- af + tef                                         # calories needed per day
```

It then turns those calories into grams, at 4 kcal per gram of carbohydrates or protein and 9 per gram of fat. The split is 50% carbohydrates, 35% protein and 15% fat, and the user can change it.

## Run it

It needs Java 22, Maven, and R with the `ggplot2` package. `Rscript` must be in the `PATH`.

```
mvn compile exec:java
```

Ingredient search works without a key, but only for about 10 searches a day. For more, get a [free key](https://fdc.nal.usda.gov/api-key-signup) and set it as `USDA_API_KEY`. `gastremi.db` includes four sample recipes.

## Main files

- `ventanas/VentanaPrincipal.java`: the main window. Start here
- `ventanas/Platillos.java`: adds, shows and edits a recipe
- `ventanas/ConsultaPlatillos.java`: finds a recipe, and deletes it
- `utils/USDAListaAlimentos.java`: the API calls
- `utils/HashMapAlimento.java`: the food groups
- `utils/BDPlatillos.java`, `utils/GrastemiSQL.java`: the recipe search and the SQLite connection
- `utils/CalculosFinales.java`, `utils/ComparacionNutrimental.java`: the R calls

`Compras`, `InfoPlatillo`, `BuscarAlimentos` and `PanBuscarAlimentos` are windows that the app doesn't use.

## Limits

The grams a person ate are typed in by hand. The app doesn't add them up from the recipes yet.

## Known issues

- The "Grasas y aceites" filter never finds anything, because the map says "Fats and oils" and the USDA says "Fats and Oils".
- The food group only filters the 10 foods on the current page.
- A saved recipe can show a quantity next to the wrong food, because the USDA doesn't always return the foods in the order requested.
- Editing a recipe saves the number of servings as its preparation time.
- Choosing "Femenino" has no effect: the calculation always uses the formula for men.
- The final advice swaps carbohydrates and protein. The chart is correct.
- "Muy activo" uses the same factor as "Activo" (1.725). It should be 1.9.
- Closing the recipe list closes the whole app.

---

[Back to all subjects](../../README.md)
