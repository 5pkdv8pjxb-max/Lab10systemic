import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.Socket;
import java.util.Scanner;

public class Client {
    public static void main(String[] args) {
        try (Socket socket = new Socket("localhost", 8080);
             DataInputStream input = new DataInputStream(socket.getInputStream());
             DataOutputStream output = new DataOutputStream(socket.getOutputStream());
             Scanner scanner = new Scanner(System.in)) {

            System.out.println("Подключение установлено");
            while (true) {
                System.out.print("Введите целое число (0 или exit для выхода): ");
                if (!scanner.hasNextLine()) break;
                String line = scanner.nextLine().trim();
                if (line.equalsIgnoreCase("exit")) break;

                try {
                    int number = Integer.parseInt(line);
                    // Ноль завершает работу клиента, серверу его не отправляем
                    if (number == 0) break;

                    output.writeInt(number);
                    output.flush();

                    // Сервер возвращает результат типа long
                    long result = input.readLong();
                    System.out.println("Ответ сервера: " + result);
                } catch (NumberFormatException e) {
                    System.out.println("Введите целое число в диапазоне int");
                }
            }
            System.out.println("Работа завершена");
        } catch (IOException e) {
            System.out.println("Ошибка связи с сервером: " + e.getMessage());
        }
    }
}
