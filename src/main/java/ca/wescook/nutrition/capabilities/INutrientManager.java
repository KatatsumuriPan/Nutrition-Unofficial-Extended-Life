package ca.wescook.nutrition.capabilities;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

import ca.wescook.nutrition.api.NutritionUtil;
import ca.wescook.nutrition.nutrients.Nutrient;

/**
 * Don't use this class from other mods. (Use {@link NutritionUtil} instead.)
 * This may change between versions.
 */
@Deprecated
public interface INutrientManager {

    // Return all nutrients and values
    Map<Nutrient, Float> get();

    // Return value of specific nutrient
    Float get(Nutrient nutrient);

    // Set value of specific nutrient
    void set(Nutrient nutrient, Float value);

    // Increase specific nutrient by amount
    void add(Nutrient nutrient, float amount);

    // Decrease specific nutrient by amount
    void subtract(Nutrient nutrient, float amount);

    // Reset specific nutrient to default nutrition
    void reset(Nutrient nutrient);

    // Reset all nutrients to default nutrition
    void reset();

    // Internal: Called to update Nutrient object references in player's capability
    void updateCapability();

    /* Short hands (for backward compatibility). */

    default void set(Map<Nutrient, Float> nutrientData) {
        for (Entry<Nutrient, Float> entry : nutrientData.entrySet()) {
            set(entry.getKey(), entry.getValue());
        }
    }

    default void add(List<Nutrient> nutrientData, float amount) {
        for (Nutrient nutrient : nutrientData) {
            add(nutrient, amount);
        }
    }

    default void add(Map<Nutrient, Float> nutritionAmounts) {
        for (Entry<Nutrient, Float> entry : nutritionAmounts.entrySet()) {
            add(entry.getKey(), entry.getValue());
        }
    }

    default void subtract(List<Nutrient> nutrientData, float amount) {
        for (Nutrient nutrient : nutrientData) {
            subtract(nutrient, amount);
        }
    }
}
