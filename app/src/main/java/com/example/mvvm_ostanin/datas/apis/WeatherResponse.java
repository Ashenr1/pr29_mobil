package com.example.mvvm_ostanin.datas.apis;


import java.util.ArrayList;

public class WeatherResponse {
    // Поле для хранения текущей погоды (факт)
    public Fact fact;

    // Поле для хранения списка прогнозов на дни
    // ArrayList<Forecast> - список объектов Forecast
    public ArrayList<Forecast> forecasts;

    // ВНУТРЕННИЙ КЛАСС Forecast - прогноз на один день
    public class Forecast {
        // Дата прогноза в формате "YYYY-MM-DD"
        public String date;

        // Список почасовых прогнозов для этого дня
        // ArrayList<Hour> - список объектов Hour
        public ArrayList<Hour> hours;

        // ВНУТРЕННИЙ КЛАСС Hour - прогноз на один час
        public class Hour {
            // Номер часа
            public String hour;
            // Температура в градусах Цельсия
            public Integer temp;
            // Строковое обозначение погодного явления
            public String condition;
        }
    }

    // ВНУТРЕННИЙ КЛАСС Fact - текущая погода
    public class Fact {
        // Текущая температура в градусах Цельсия
        public Integer temp;
        // Текущее погодное явление
        public String condition;
    }
}

