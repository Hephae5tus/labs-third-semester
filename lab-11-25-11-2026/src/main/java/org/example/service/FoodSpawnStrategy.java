package org.example.service;

import org.example.model.Food;
import org.example.model.Snake;

public interface FoodSpawnStrategy {

    Food spawn(int width, int height, Snake snake);
}
