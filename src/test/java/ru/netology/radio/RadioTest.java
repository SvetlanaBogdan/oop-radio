package ru.netology.radio;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class RadioTest {


    @Test
    public void shouldGoToNextStation() {

        Radio radio = new Radio();   // создаём объект

        radio.setCurrentStation(5);  // устанавливаем станцию 5
        radio.next();                // переключаем на следующую

        assertEquals(6, radio.getCurrentStation());
    }

    // Тест проверяет переход с 9 на 0
    @Test
    public void shouldLoopFrom9To0() {

        Radio radio = new Radio();   // создаём объект радио

        radio.setCurrentStation(9);  // устанавливаем станцию 9 (последняя)
        radio.next();                // переключаем на следующую

        // Проверяем, что после 9 станция стала 0
        assertEquals(0, radio.getCurrentStation());
    }

    // Тест проверяет переход с 0 на 9 при переключении назад
    @Test
    public void shouldLoopFrom0To9() {

        Radio radio = new Radio();   // создаём объект радио

        radio.setCurrentStation(0);  // устанавливаем станцию 0 (первая)
        radio.prev();                // переключаем назад

        // Проверяем, что после 0 станция стала 9
        assertEquals(9, radio.getCurrentStation());
    }

    // Тест проверяет увеличение громкости на 1
    @Test
    public void shouldIncreaseVolume() {

        Radio radio = new Radio();   // создаём объект радио

        radio.setCurrentVolume(50);  // устанавливаем громкость 50
        radio.increaseVolume();      // увеличиваем громкость

        // Проверяем, что громкость стала 51
        assertEquals(51, radio.getCurrentVolume());
    }

    // Тест проверяет уменьшение громкости на 1
    @Test
    public void shouldDecreaseVolume() {

        Radio radio = new Radio(); // создаём объект радио

        radio.setCurrentVolume(50); // устанавливаем громкость 50
        radio.decreaseVolume();     // уменьшаем громкость

        // Проверяем, что громкость стала 49
        assertEquals(49, radio.getCurrentVolume());
    }

    // Тест проверяет, что громкость не становится меньше 0
    @Test
    public void shouldNotDecreaseBelowZero() {

        Radio radio = new Radio(); // создаём объект радио

        radio.setCurrentVolume(0); // устанавливаем минимальную громкость
        radio.decreaseVolume();    // пытаемся уменьшить

        // Проверяем, что громкость осталась 0
        assertEquals(0, radio.getCurrentVolume());
    }

    // Тест проверяет, что громкость не становится больше 100
    @Test
    public void shouldNotIncreaseAboveMax() {

        Radio radio = new Radio(); // создаём объект радио

        radio.setCurrentVolume(100); // устанавливаем максимальную громкость
        radio.increaseVolume();      // пытаемся увеличить

        // Проверяем, что громкость осталась 100
        assertEquals(100, radio.getCurrentVolume());
    }
    // Проверяем создание радио с пользовательским количеством станций
    @Test
    public void shouldCreateRadioWithCustomStationsCount() {
        // Создаём радио с 5 станциями
        Radio radio = new Radio(5);

        // Устанавливаем последнюю допустимую станцию
        radio.setCurrentStation(4);

        // Проверяем, что станция установилась корректно
        assertEquals(4, radio.getCurrentStation());
    }


    // Проверяем, что нельзя установить станцию больше допустимого диапазона
    @Test
    public void shouldNotSetStationAboveStationsCount() {
        // Создаём радио с 5 станциями
        Radio radio = new Radio(5);

        // Пытаемся установить станцию вне диапазона (больше 4)
        radio.setCurrentStation(7);

        // Проверяем, что станция не изменилась (осталась 0 по умолчанию)
        assertEquals(0, radio.getCurrentStation());
    }


}
