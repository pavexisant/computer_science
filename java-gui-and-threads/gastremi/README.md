# Gastremi: recipes and nutrition

Desktop app that builds recipes from real food data and compares what you eat with what you need.

**Built with:** Java 22, Swing, SQLite, R · **Date:** April–June 2025

![Editing a recipe: foods found on the left, ingredients of the recipe on the right](screenshot.png)

## What it does

- **Recipes:** add, look up, edit and delete them. They are stored in SQLite.
- **Ingredients:** searches [USDA FoodData Central](https://fdc.nal.usda.gov), a public food database.
- **Nutrition:** estimates the carbohydrates, protein and fat a person needs from their weight, height, age, sex and activity, and compares them with what they ate.

![Chart of consumed and recommended grams for each nutrient](chart.png)

## How it works

The daily energy need comes from the Mifflin-St Jeor equation, multiplied by the activity level, plus 10% of the calories eaten, which the body uses to digest them. Java sends the numbers to R through RCaller, and R draws the chart with ggplot2.

## Run it

It needs Java 22, Maven, and R with the `ggplot2` package. `Rscript` must be in the `PATH`.

```
mvn compile exec:java
```

Ingredient search works without a key, but only for about 10 searches a day. For more, get a [free key](https://fdc.nal.usda.gov/api-key-signup) and set it as `USDA_API_KEY`. `gastremi.db` includes four sample recipes.

## Known issues

- Editing a recipe saves the number of servings as its preparation time.
- Choosing "Femenino" has no effect: the calculation always uses the formula for men.
- The final advice swaps carbohydrates and protein. The chart is correct.
- "Muy activo" uses the same factor as "Activo" (1.725). It should be 1.9.
- Closing the recipe list closes the whole app.

---

[Back to all subjects](../../README.md)
