package ru.yandex.practicum.gym;

import java.util.Objects;

public class CounterOfTrainings implements Comparable<CounterOfTrainings> {
    private Coach coach;
    private int trainingCount;

    public CounterOfTrainings(Coach coach, int trainingCount) {
        this.coach = coach;
        this.trainingCount = trainingCount;
    }

    public Coach getCoach() {
        return coach;
    }

    public int getTrainingCount() {
        return trainingCount;
    }

    @Override
    public int compareTo(CounterOfTrainings other) {
        return Integer.compare(other.trainingCount, this.trainingCount);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CounterOfTrainings counterOfTrainings = (CounterOfTrainings) o;
        return Objects.equals(coach, counterOfTrainings.coach) && Objects.equals(trainingCount, counterOfTrainings.trainingCount);
    }
}
