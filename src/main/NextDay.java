package main;

public class NextDay {
    public static String getNextDate(int day, int month, int year) {
        // Số ngày trong mỗi tháng
        int[] daysInMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};

        // Kiểm tra năm nhuận
        if (isLeapYear(year))
            daysInMonth[2] = 29;

        // Kiểm tra hợp lệ
        if (year < 1582 || year > 3000)
            return "Invalid year";
        if (month < 1 || month > 12)
            return "Invalid month";
        if (day < 1 || day > daysInMonth[month])
            return "Invalid day";

        // Tăng ngày
        day++;
        if (day > daysInMonth[month]) {
            day = 1;
            month++;
            if (month > 12) {
                month = 1;
                year++;
            }
        }

        return String.format("%02d/%02d/%04d", day, month, year);
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }

//    public static void main(String[] args) {
//        System.out.println(getNextDate(28, 2, 2024)); // Năm nhuận → 29/02/2024
//        System.out.println(getNextDate(31, 12, 2023)); // Cuối năm → 01/01/2024
//        System.out.println(getNextDate(30, 4, 2023));  // Cuối tháng → 01/05/2023
//        System.out.println(getNextDate(15, 8, 2023));  // Bình thường → 16/08/2023
//    }
}
