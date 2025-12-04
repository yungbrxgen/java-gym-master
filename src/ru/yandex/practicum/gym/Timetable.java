package ru.yandex.practicum.gym;

import java.sql.Time;
import java.util.*;

public class Timetable {

    private Map<DayOfWeek, TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time = trainingSession.getTimeOfDay();
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionForDay = timetable.get(day);
        if (trainingSessionForDay == null) {
            trainingSessionForDay = new TreeMap<>();
            timetable.put(day, trainingSessionForDay);
        }

        List<TrainingSession> trainingSessionsAtTime = trainingSessionForDay.get(time);
        if (trainingSessionsAtTime == null) {
            trainingSessionsAtTime = new ArrayList<>();
            trainingSessionForDay.put(time, trainingSessionsAtTime);
        }

        trainingSessionsAtTime.add(trainingSession);
    }

    public TreeMap<TimeOfDay, List<TrainingSession>> getTrainingSessionsForDay(DayOfWeek dayOfWeek) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionForDay = timetable.get(dayOfWeek);
        if (trainingSessionForDay == null) {
            return new TreeMap<>();
        }
        return timetable.get(dayOfWeek);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionForDay = timetable.get(dayOfWeek);
        if (trainingSessionForDay != null && trainingSessionForDay.get(timeOfDay) != null) {
                return trainingSessionForDay.get(timeOfDay);
        } else {
            return new ArrayList<>();
        }

    }

    public List<CounterOfTrainings> getCountByCoaches() {
        Map<Coach, Integer> coachCounts = new HashMap<>();

        for (DayOfWeek day : timetable.keySet()) {
            TreeMap<TimeOfDay, List<TrainingSession>> trainingsForDay = timetable.get(day);
            if (trainingsForDay != null) {
                for (TimeOfDay time : trainingsForDay.keySet()) {
                    List<TrainingSession> sessionAtTime = trainingsForDay.get(time);
                    if (sessionAtTime != null) {
                        for (TrainingSession session : sessionAtTime) {
                            Coach coach = session.getCoach();
                            coachCounts.put(coach, coachCounts.getOrDefault(coach, 0) + 1);
                        }
                    } else {
                        return new ArrayList<>();
                    }
                }
            } else {
                return new ArrayList<>();
            }
        }

        List<CounterOfTrainings> sortedCoachCounts = new ArrayList<>();
        for (Map.Entry<Coach, Integer> entry : coachCounts.entrySet()) {
            sortedCoachCounts.add(new CounterOfTrainings(entry.getKey(), entry.getValue()));
        }

        Collections.sort(sortedCoachCounts);

        return sortedCoachCounts;
    }
}
