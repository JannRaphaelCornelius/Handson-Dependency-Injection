package tanpadi.notifier;

class UserService {
    public void registerUser(String name) {
        System.out.println("User registered: " + name);

        // Hardcoded: logika kirim email langsung ditanam di sini
        // Masalah: Jika ingin ganti ke SMS, kita harus mengubah kode class ini
        System.out.println("Sending email to " + name);
    }
}