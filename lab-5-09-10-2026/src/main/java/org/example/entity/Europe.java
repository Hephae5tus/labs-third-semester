package org.example.entity;

import java.util.ArrayList;
import java.util.List;

public class Europe extends Territory {

    private final String region;
    private final List<State> history;

    public Europe(String name, double areaKm2, String region) {
        super(name, areaKm2);
        this.region = region;
        this.history = new ArrayList<>();
    }

    public String getRegion() {
        return region;
    }

    public List<State> getHistory() {
        return history;
    }

    public State createState(String stateName, int sinceYear, Integer untilYear,
                             String capital, double areaKm2) {
        State state = new State(stateName, sinceYear, untilYear, capital, areaKm2);
        history.add(state);
        return state;
    }

    @Override
    public String toString() {
        return "Europe{name='" + getName()
                + "', areaKm2=" + getAreaKm2()
                + ", region='" + region
                + "', states=" + history.size() + '}';
    }

    public class State {

        private final String stateName;
        private final int sinceYear;
        private final Integer untilYear;
        private final String capital;
        private final double areaKm2;

        public State(String stateName, int sinceYear, Integer untilYear,
                     String capital, double areaKm2) {
            this.stateName = stateName;
            this.sinceYear = sinceYear;
            this.untilYear = untilYear;
            this.capital = capital;
            this.areaKm2 = areaKm2;
        }

        public String getStateName() {
            return stateName;
        }

        public int getSinceYear() {
            return sinceYear;
        }

        public Integer getUntilYear() {
            return untilYear;
        }

        public String getCapital() {
            return capital;
        }

        public double getAreaKm2() {
            return areaKm2;
        }

        public boolean isExisting() {
            return untilYear == null;
        }

        @Override
        public String toString() {
            return "State{name='" + stateName
                    + "', since=" + sinceYear
                    + ", until=" + (untilYear == null ? "now" : untilYear)
                    + ", capital='" + capital
                    + "', areaKm2=" + areaKm2 + '}';
        }
    }
}
