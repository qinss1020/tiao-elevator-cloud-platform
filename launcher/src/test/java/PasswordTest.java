import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

public class PasswordTest {


    public static void main(String[] args) {
        PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();
        System.out.println(passwordEncoder.encode("123456"));
        System.out.println(passwordEncoder.encode("123456"));
        System.out.println(passwordEncoder.encode("123456"));

        System.out.println(passwordEncoder.matches("123456","$2a$10$sKs0KT5brT953yiCKt29QOWgZr28NmxLoTOQX0QRHHiTxO3Cw16Y2"));

    }

}
