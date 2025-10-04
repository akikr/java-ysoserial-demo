import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Objects;

class NetworkDeserialization {

    public static final int PORT = 12345;

    public static void main(String... args) {
        NetworkDeserialization app = new NetworkDeserialization();

//        CircleClass circleClassObj = app.deserializedIt("class-data.ser", CircleClass.class);
//        System.out.println("----------------------------------------------------------------------");
//        Objects.requireNonNull(circleClassObj, "Received CircleClass object is null");
//        System.out.printf("Server Side: Deserialized CircleClass obj:[%s] and hasCode:[%s] %n", circleClassObj, circleClassObj.hashCode());
//        System.out.println("----------------------------------------------------------------------");
//
//        CircleRecord circleRecordObj = app.deserializedIt("record-data.ser", CircleRecord.class);
//        System.out.println("----------------------------------------------------------------------");
//        Objects.requireNonNull(circleRecordObj, "Received CircleRecord object is null");
//        System.out.printf("Server Side: Deserialized CircleRecord obj:[%s] and hasCode:[%s] %n", circleRecordObj, circleRecordObj.hashCode());
//        System.out.println("----------------------------------------------------------------------");

        while (true) {
            app.useClasses();
            System.out.println("=============================================================================================");
            app.useRecords();
        }
    }

    private void useClasses() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.printf("Server is listening on port %s...%n", PORT);

            //Deserialization: Server Side
            CircleClass circleObj = receiveAndDeserializeFromNetwork(serverSocket, CircleClass.class);

            System.out.println("----------------------------------------------------------------------");
            Objects.requireNonNull(circleObj, "Received CircleClass object is null");
            System.out.printf("Server Side: Deserialized CircleClass obj:[%s] and hasCode:[%s] %n", circleObj, circleObj.hashCode());
            System.out.println("----------------------------------------------------------------------");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private void useRecords() {
        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.printf("Server is listening on port %s...%n", PORT);

            //Deserialization: Server Side
            CircleRecord circleObj = receiveAndDeserializeFromNetwork(serverSocket, CircleRecord.class);

            System.out.println("----------------------------------------------------------------------");
            Objects.requireNonNull(circleObj, "Received CircleRecord object is null");
            System.out.printf("Server Side: Deserialized CircleRecord obj:[%s] and hasCode:[%s] %n", circleObj, circleObj.hashCode());
            System.out.println("----------------------------------------------------------------------");
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    private <T extends Serializable> T receiveAndDeserializeFromNetwork(ServerSocket serverSocket, Class<T> clazz) {
        try (Socket clientSocket = serverSocket.accept()) {
            System.out.println("Client connected.");
            ObjectInputStream in = new ObjectInputStream(clientSocket.getInputStream());
            Object obj = in.readObject();
            return clazz.cast(obj);
        } catch (Exception e) {
            e.printStackTrace(System.err);
        }
        return null;
    }

    private <T extends Serializable> T deserializedIt(String fileName, Class<T> clazz) {
        try (FileInputStream fis = new FileInputStream(fileName); ObjectInputStream ois = new ObjectInputStream(fis)) {
            Object obj = ois.readObject();  //deserializing object
            return clazz.cast(obj);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace(System.err);
        }
        return null;
    }
}
