package org.example.model;

public class BonusFood extends Food {

    public BonusFood(Point position) {
        super(position);
    }

    @Override
    public int getPoints() {
        return 20;
    }
}
