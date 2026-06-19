package com.example.mvvm_ostanin.viewmodels;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.example.mvvm_ostanin.datas.apis.WeatherApi;
import com.example.mvvm_ostanin.datas.apis.WeatherResponse;
import com.example.mvvm_ostanin.datas.apis.callbacks.MyResponseCallback;
import com.example.mvvm_ostanin.domains.models.Day;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.util.ArrayList;
import java.util.List;

public class DayViewModel extends ViewModel {

    // Список дней, который будет автоматически обновлять RecyclerView через DataBinding
    private final MutableLiveData<List<Day>> days = new MutableLiveData<>();
    public LiveData<List<Day>> getDays() {
        return days;
    }

    // Метод, который вызывается из MainActivity для старта загрузки погоды
    public void getWeather() {
        // Запрашиваем погоду (в данном примере переданы координаты Перми: 58.01, 56.25)
        WeatherApi weatherApi = new WeatherApi(58.01, 56.25, responseCallback);
        weatherApi.execute();
    }

    // Слушатель ответа от фонового потока WeatherApi
    private final MyResponseCallback responseCallback = new MyResponseCallback() {
        @Override
        public void onCompile(String result) {
            // Инициализируем парсер GSON
            Gson gson = new GsonBuilder().create();
            // Превращаем JSON-строку от Яндекса в готовый объект WeatherResponse
            WeatherResponse weatherResponse = gson.fromJson(result, WeatherResponse.class);

            List<Day> tempDaysList = new ArrayList<>();

            // Пробегаемся по дням из прогноза (forecasts)
            for (WeatherResponse.Forecast forecast : weatherResponse.forecasts) {

                // Считаем среднюю температуру за день по часам
                int sumTemp = 0;
                for (WeatherResponse.Forecast.Hour hour : forecast.hours) {
                    sumTemp += hour.temp;
                }
                int averageTemp = forecast.hours.isEmpty() ? 0 : sumTemp / forecast.hours.size();

                // Ищем самое частое погодное явление за день
                String mainCondition = "ясно";
                if (!forecast.hours.isEmpty()) {
                    mainCondition = forecast.hours.get(forecast.hours.size() / 2).condition;
                }

                // Создаем объект модели Day (Шаг 13 вашей методички)
                Day day = new Day(forecast.date, averageTemp, mainCondition);
                tempDaysList.add(day);
            }

            // Публикуем данные в LiveData (вызовет автоматический рендеринг UI)
            days.setValue(tempDaysList);
        }

        @Override
        public void onError(String error) {
            // Тут можно обработать ошибку, например, записать в лог или вывести Toast
        }
    };
}
