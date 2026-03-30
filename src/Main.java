import java.io.*;
import java.util.*;

public class Main {

    public static void main(String[] args) {
        BufferedReader br = null;
        Debugger.logStart();

        try {
            br = new BufferedReader(new FileReader("src/28138.txt"));

            String[] firstLine = br.readLine().trim().split(" ");
            int S = Integer.parseInt(firstLine[0]);
            int N = Integer.parseInt(firstLine[1]);

            Debugger.logDataRead(S, N);
            
            if (S < 1 || S > 10000) {
                throw new IllegalArgumentException("Размер свободного места должен быть от 1 до 10000");
            }
            if (N < 1 || N > 2000) {
                throw new IllegalArgumentException("Количество пользователей должно быть от 1 до 2000");
            }

            int[] files = new int[N];
            for (int i = 0; i < N; i++) {
                String line = br.readLine();
                if (line == null) {
                    throw new IOException("Недостаточно данных в файле");
                }
                int fileSize = Integer.parseInt(line.trim());
                if (fileSize < 1 || fileSize > 100) {
                    throw new IllegalArgumentException("Размер файла должен быть от 1 до 100");
                }
                files[i] = fileSize;
            }
            br.close();

            Debugger.logSort();
            Arrays.sort(files);
            Debugger.logSorted(files, N);

            int count = 0;
            int sum = 0;
            for (int i = 0; i < N; i++) {
                if (sum + files[i] <= S) {
                    sum += files[i];
                    count++;
                } else {
                    break;
                }
            }

            Debugger.logSelectionResult(count, sum, S);

            int maxFileSize = 0;
            for (int i = count - 1; i < N; i++) {
                int sumWithoutLast = sum - files[count - 1];
                if (sumWithoutLast + files[i] <= S) {
                    if (files[i] > maxFileSize) {
                        maxFileSize = files[i];
                    }
                }
            }

            Debugger.logSearchResult(count, maxFileSize);
            System.out.println(count + " " + maxFileSize);

        } catch (FileNotFoundException e) {
            Debugger.logException(e, "Файл не найден");
            System.err.println("Ошибка: Файл src/28138.txt не найден");
        } catch (IOException e) {
            Debugger.logException(e, "Ошибка чтения");
            System.err.println("Ошибка чтения файла: " + e.getMessage());
        } catch (NumberFormatException e) {
            Debugger.logException(e, "Некорректный формат числа");
            System.err.println("Ошибка: В файле некорректные числа");
        } catch (IllegalArgumentException e) {
            Debugger.logException(e, "Ошибка валидации");
            System.err.println("Ошибка: " + e.getMessage());
        } finally {
            try {
                if (br != null) br.close();
            } catch (IOException e) {
                System.err.println("Ошибка закрытия файла");
            }
            Debugger.logEnd();
        }
    }
}