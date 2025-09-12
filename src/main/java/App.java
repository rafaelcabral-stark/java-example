package app;
import com.starkinfra.Settings;
import com.starkinfra.User;
import com.starkinfra.PixKey;
import com.starkinfra.Project;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;

public class App {
    public static void main(String[] args) throws Exception {
        String privateKeyContent = "MINHA_KEY";

        User user = new Project(
            "sandbox",                           // Ambiente: "production" ou "sandbox"
            "PROJETO",                 // Project ID do dashboard
            privateKeyContent                   // Conteúdo da chave privada RSA
        );

        Settings.user = user;

        
        System.out.println("Autenticado com sucesso!");

        HashMap<String, Object> query = new HashMap<>();
        query.put("reason", "fraud");
        Object cancelKey = PixKey.cancel("+5511983748232", query);
        System.out.println(cancelKey);
    }
}
