import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.net.Socket;

class NetworkSerialization {

    public static final int PORT = 12345;

    public static void main(String... args) {
        NetworkSerialization app = new NetworkSerialization();

//        app.serializedIt("class-data.ser", new CircleClass(new PointClass(-1, -2), 0));
//        System.out.println("========================================================================================");
//        app.serializedIt("record-data.ser", new CircleRecord(new PointRecord(-1, -2), 0));

        app.useClasses();
        System.out.println("========================================================================================");
        try {
            Thread.sleep(3_000); // Just to separate the two examples clearly
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
        app.useRecords();
    }

    private void useClasses() {
        System.out.printf("Server is listening on port %s...%n", PORT);

        System.out.println("----------------------------------------------------------------------");
        PointClass point = new PointClass(-1, -2);
        CircleClass circle = new CircleClass(point, 0);
        System.out.printf("Client Side: CircleClass obj:[%s] and hasCode[%s]: %n", circle, circle.hashCode());
        System.out.println("----------------------------------------------------------------------");

        //Serialization: Client Side
        serializeSendOverNetwork(circle);
    }

    private void useRecords() {
        System.out.printf("Server is listening on port %s...%n", PORT);

        System.out.println("----------------------------------------------------------------------");
        PointRecord point = new PointRecord(-1, -2);
        CircleRecord circle = new CircleRecord(point, 0);
        System.out.printf("Client Side: CircleRecord obj:[%s] and hasCode[%s]: %n", circle, circle.hashCode());
        System.out.println("----------------------------------------------------------------------");

        //Serialization: Client Side
        serializeSendOverNetwork(circle);
    }

    private <T extends Serializable> void serializeSendOverNetwork(T object) {
        try (Socket socket = new Socket("localhost", PORT)) {
            ObjectOutputStream out = new ObjectOutputStream(socket.getOutputStream());
            out.writeObject(object);
            out.flush();
            System.out.println(object.getClass().getSimpleName() + " object sent to server.");
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
    }

    private <T extends Serializable> String serializedIt(String fileName, T obj) {
        try (FileOutputStream fos = new FileOutputStream(fileName); ObjectOutputStream oos = new ObjectOutputStream(fos)) {
            oos.writeObject(obj);   //serializing object
            oos.flush();
            return fileName;
        } catch (IOException e) {
            e.printStackTrace(System.err);
        }
        return null;
    }
}
