package tanpadi.messagesender;

public class Main {
    public static void main(String[] args) {
        // Objek dibuat tanpa fleksibilitas
        MessageSender sender = new MessageSender();

        sender.sendMessage("Hello!");
    }
}