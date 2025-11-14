package main;

public class Triangle {

    public static String checkTriangle(int a, int b, int c) {

        // Kiểm tra cạnh hợp lệ
        if (a <= 0 || b <= 0 || c <= 0)
            return "Không phải tam giác";

        // Kiểm tra điều kiện tam giác
        if (a + b <= c || a + c <= b || b + c <= a)
            return "Không phải tam giác";

        // Tam giác đều
        if (a == b && b == c)
            return "Là tam giác đều";

        // Tam giác cân
        if (a == b || a == c || b == c)
            return "Là tam giác cân";

        // Tam giác thường
        return "Là tam giác thường";
    }
}
