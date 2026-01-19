package tanpadi.messagesender;

class MessageSender {

    public void sendMessage(String message) {
        // Kirim via WhatsApp (hardcoded!)
        // Masalah: Jika ingin ganti ke Telegram, baris ini harus diubah manual.
        System.out.println("[WhatsApp] Sending: " + message);
    }
}