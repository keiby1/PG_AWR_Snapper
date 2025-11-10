package org.example;

import java.time.Duration;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final DateTimeFormatter FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

    public static void main(String[] args) {
        List<String> listDataTime = List.of(
                "2025-11-11 03:00:00",
                "2025-11-11 03:10:00",
                "2025-11-11 03:20:00",
                "2025-11-11 03:30:00",
                "2025-11-11 03:40:00",
                "2025-11-11 03:50:00",
                "2025-11-11 04:00:00",
                "2025-11-11 04:10:00");

        Scanner scanner = new Scanner(System.in);
        String strInStart = scanner.nextLine();
        String strInEnd = scanner.nextLine();

        // Поиск наиболее близких дат
        String closestToStart = findClosestToStart(listDataTime, strInStart);
        String closestToEnd = findClosestToEnd(listDataTime, strInEnd);
        
        System.out.println("Наиболее близкая дата к начальной: " + closestToStart);
        System.out.println("Наиболее близкая дата к конечной: " + closestToEnd);
        
        scanner.close();
    }

    /**
     * Находит ближайшую дату к начальной дате из списка
     * Ищет минимальную дату, которая >= начальной даты (следующую или равную)
     * 
     * @param listDataTime список дат в формате строк
     * @param startDateStr начальная дата
     * @return ближайшая дата >= начальной или пустая строка, если такой нет
     */
    public static String findClosestToStart(List<String> listDataTime, String startDateStr) {
        try {
            LocalDateTime startDate = LocalDateTime.parse(startDateStr, FORMATTER);
            
            String closestDate = null;
            LocalDateTime minDate = null;
            
            for (String dateStr : listDataTime) {
                LocalDateTime date = LocalDateTime.parse(dateStr, FORMATTER);
                
                // Ищем дату, которая >= начальной даты
                if (!date.isBefore(startDate)) {
                    if (minDate == null || date.isBefore(minDate)) {
                        minDate = date;
                        closestDate = dateStr;
                    }
                }
            }
            
            return closestDate != null ? closestDate : "";
        } catch (Exception e) {
            System.err.println("Ошибка при парсинге дат: " + e.getMessage());
            return "";
        }
    }

    /**
     * Находит ближайшую дату к конечной дате из списка
     * Ищет дату, которая <= конечной даты и имеет минимальную разницу (ближайшую)
     * 
     * @param listDataTime список дат в формате строк
     * @param endDateStr конечная дата
     * @return ближайшая дата <= конечной или пустая строка, если такой нет
     */
    public static String findClosestToEnd(List<String> listDataTime, String endDateStr) {
        try {
            LocalDateTime endDate = LocalDateTime.parse(endDateStr, FORMATTER);
            
            String closestDate = null;
            long minDuration = Long.MAX_VALUE;
            
            for (String dateStr : listDataTime) {
                LocalDateTime date = LocalDateTime.parse(dateStr, FORMATTER);
                
                // Ищем дату, которая <= конечной даты
                if (!date.isAfter(endDate)) {
                    long duration = Duration.between(date, endDate).toSeconds();
                    
                    // Выбираем дату с минимальной разницей (ближайшую)
                    if (duration < minDuration) {
                        minDuration = duration;
                        closestDate = dateStr;
                    }
                }
            }
            
            return closestDate != null ? closestDate : "";
        } catch (Exception e) {
            System.err.println("Ошибка при парсинге дат: " + e.getMessage());
            return "";
        }
    }
}