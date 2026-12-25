import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.EOFException;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {
        try (ServerSocket server = new ServerSocket(8080, 10, InetAddress.getLoopbackAddress())) {
            // После отключения клиента ждём следующего
            while (true) {
                System.out.println("Сервер ожидает подключения...");
                try (Socket client = server.accept();
                     DataInputStream input = new DataInputStream(client.getInputStream());
                     DataOutputStream output = new DataOutputStream(client.getOutputStream())) {

                    System.out.println("Клиент подключился");
                    while (true) {
                        int number = input.readInt();
                        System.out.println("Получено число: " + number);

                        // Прибавляем единицу в long, чтобы не переполнить int
                        long result = (long) number + 1;
                        output.writeLong(result);
                        output.flush();
                        System.out.println("Отправлено число: " + result);
                    }
                } catch (EOFException e) {
                    System.out.println("Клиент отключился");
                } catch (IOException e) {
                    System.out.println("Ошибка соединения: " + e.getMessage());
                }
            }
        } catch (IOException e) {
            System.out.println("Не удалось запустить сервер: " + e.getMessage());
        }
    }
}
