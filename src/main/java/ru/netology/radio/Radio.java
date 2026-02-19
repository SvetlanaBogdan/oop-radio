package ru.netology.radio;

// Класс описывает модель радиоприёмника
public class Radio {

    // Номер текущей радиостанции
    // Радиостанции работают в диапазоне от 0 до (количество станций - 1)
    private int currentStation;

    // Текущий уровень громкости
    // Громкость работает в диапазоне от 0 до 100
    private int currentVolume;

    // Количество радиостанций
    // По умолчанию может задаваться через конструктор
    private int stationsCount;


    // Конструктор по умолчанию
    // Если количество станций не задано, устанавливаем 10
    public Radio() {
        this.stationsCount = 10;
    }

    // Конструктор с параметром
    // Позволяет задать количество станций при создании объекта
    public Radio(int stationsCount) {
        this.stationsCount = stationsCount;
    }


    // Метод переключения на следующую станцию
    public void next() {
        if (currentStation < stationsCount - 1) {
            currentStation = currentStation + 1;
        } else {
            currentStation = 0;
        }
    }

    // Метод переключения на предыдущую станцию
    public void prev() {
        if (currentStation > 0) {
            currentStation = currentStation - 1;
        } else {
            currentStation = stationsCount - 1;

        }
    }


      // Метод установки радиостанции вручную
    public void setCurrentStation(int newStation) {

        // Проверяем, входит ли станция в допустимый диапазон
        // от 0 до (количество станций - 1)

        if (newStation >= 0 && newStation < stationsCount) {
            currentStation = newStation;
        }

    }

      // Метод установки громкости вручную
    public void setCurrentVolume(int newVolume) {

        // Проверяем, входит ли громкость в диапазон 0–100
        if (newVolume >= 0 && newVolume <= 100) {
            currentVolume = newVolume;
        }

    }

    // Метод увеличения громкости
    public void increaseVolume() {
        if (currentVolume < 100) {
            currentVolume = currentVolume + 1;
        }
    }

    // Метод уменьшения громкости
    public void decreaseVolume() {
        if (currentVolume > 0) {
            currentVolume = currentVolume - 1;
        }
    }
    // Метод получения текущей станции
    public int getCurrentStation() {
        return currentStation;
    }

    // Метод получения текущей громкости
    public int getCurrentVolume() {
        return currentVolume;
    }

}
