package com.example.mvvm_ostanin.datas.apis;

import android.os.AsyncTask;
import android.util.Log;
import com.example.mvvm_ostanin.datas.apis.callbacks.MyResponseCallback;
import org.jsoup.Connection;
import org.jsoup.Jsoup;
import java.io.IOException;

public class WeatherApi extends AsyncTask<Void, Void, String> {
    String url;
    MyResponseCallback callback;

    public WeatherApi(double lat, double lon, MyResponseCallback callback) {
        // Формируем URL для API Яндекс.Погоды с координатами
        this.url = "https://yandex.ru" + lat + "&lon=" + lon;
        this.callback = callback;
    }

    @Override
    protected String doInBackground(Void... voids) {
        try {
            // Выполняем GET-запрос через библиотеку Jsoup
            Connection.Response response = Jsoup.connect(url)
                    .ignoreContentType(true)
                    .ignoreHttpErrors(true)
                    .method(Connection.Method.GET)
                    // Используем тестовый ключ из методички
                    .header("X-Yandex-Weather-Key", "demo_yandex_weather_api_key_ca6d09349ba0")
                    .execute();

            return response.statusCode() == 200 ?
                    response.body() : "Error: " + response.statusCode();
        } catch (IOException e) {
            return "Error: " + e.getMessage();
        }
    }

    @Override
    protected void onPostExecute(String result) {
        super.onPostExecute(result);

        if (result.startsWith("Error")) {
            Log.e("WeatherApi", result);
            callback.onError(result); // Возвращаем ошибку в callback
        } else {
            Log.d("WeatherApi", "Данные успешно получены!");
            callback.onCompile(result); // Возвращаем JSON-строку в callback
        }
    }
}
