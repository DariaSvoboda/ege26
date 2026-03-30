public class Debugger {
    private static final boolean enable = true;
    private static long startTime;

    private static void print(String stage, String message) {
        if (enable) {
            System.err.println("[Отладка - " + stage + "]: " + message);
        }
    }

    public static void logStart() {
        startTime = System.nanoTime();
        print("СТАРТ", "Начало выполнения программы");
    }

    public static void logEnd() {
        double time = (System.nanoTime() - startTime) / 1_000_000.0;
        print("ФИНИШ", "Программа завершена (" + time + " мс)");
    }

    public static void logDataRead(int S, int N) {
        print("ДАННЫЕ", "S = " + S + ", N = " + N);
    }

    public static void logValidation(int S, int N) {
        print("ВАЛИДАЦИЯ", "S=" + S + ", N=" + N);
    }

    public static void logSort() {
        print("СОРТИРОВКА", "Сортировка массива...");
    }

    public static void logSorted(int[] arr, int N) {
        print("СОРТИРОВКА", "Min=" + arr[0] + ", Max=" + arr[N-1]);
    }

    public static void logSelectionResult(int count, int sum, int S) {
        print("ВЫБОР", "Количество=" + count + ", сумма=" + sum + "/" + S);
    }

    public static void logSearchResult(int count, int maxFileSize) {
        print("РЕЗУЛЬТАТ", count + " " + maxFileSize);
    }

    public static void logError(String error) {
        print("ОШИБКА", error);
    }

    public static void logException(Exception e, String context) {
        if (enable) {
            System.err.println("[Отладка - ИСКЛЮЧЕНИЕ]: " + context);
            e.printStackTrace();
        }
    }
}