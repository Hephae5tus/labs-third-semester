package org.example.model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Snake {

    private final List<Point> body = new ArrayList<>();
    private Direction direction;
    private boolean growNext;

    public Snake(Point start, Direction direction) {
        this.direction = direction;
        body.add(start);
        body.add(start.move(-direction.getDx(), -direction.getDy()));
        body.add(start.move(-2 * direction.getDx(), -2 * direction.getDy()));
    }

    public List<Point> getBody() {
        return Collections.unmodifiableList(body);
    }

    public Point getHead() {
        return body.get(0);
    }

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction next) {
        if (next == null || next == direction.opposite()) {
            return;
        }
        direction = next;
    }

    public void grow() {
        growNext = true;
    }

    public int length() {
        return body.size();
    }

    public boolean occupies(Point point) {
        return body.contains(point);
    }

    public void move() {
        Point nextHead = getHead().move(direction.getDx(), direction.getDy());
        body.add(0, nextHead);
        if (growNext) {
            growNext = false;
        } else {
            body.remove(body.size() - 1);
        }
    }
}
