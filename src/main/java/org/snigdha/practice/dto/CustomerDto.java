package org.snigdha.practice.dto;

import jakarta.validation.constraints.NotBlank;
import org.snigdha.practice.annotation.ValidEnum;

public class CustomerDto {
    @NotBlank
    @ValidEnum(value = Fruit.class, message = "fruitName must be GRAPES or GUAVA")
    private String fruitName;
    @ValidEnum(value = Vegetable.class, message = "vegetableName must be CARROT or POTATO")
    private String vegetableName;

    public String getFruitName() {
        return fruitName;
    }

    public void setFruitName(String fruitName) {
        this.fruitName = fruitName;
    }

    public String getVegetableName() {
        return vegetableName;
    }

    public void setVegetableName(String vegetableName) {
        this.vegetableName = vegetableName;
    }
}

enum Fruit {GRAPES, GUAVA}

enum Vegetable {CARROT, POTATO}
