package ru.yandex.practicum.gym;

import java.util.*;

public class Timetable {

    private Map<DayOfWeek,TreeMap<TimeOfDay, List<TrainingSession>>> timetable = new HashMap<>();

    public void addNewTrainingSession(TrainingSession trainingSession) {
        //сохраняем занятие в расписании
        DayOfWeek day = trainingSession.getDayOfWeek();
        TimeOfDay time  = trainingSession.getTimeOfDay();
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
            return null;
        }
        return timetable.get(dayOfWeek);
    }

    public List<TrainingSession> getTrainingSessionsForDayAndTime(DayOfWeek dayOfWeek, TimeOfDay timeOfDay) {
        //как реализовать, тоже непонятно, но сложность должна быть О(1)
        TreeMap<TimeOfDay, List<TrainingSession>> trainingSessionForDay = timetable.get(dayOfWeek);
        if (trainingSessionForDay == null) {
            return null;
        }
        return trainingSessionForDay.get(timeOfDay);
    }
}
