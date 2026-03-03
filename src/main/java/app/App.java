package app;

import com.starkinfra.Settings;
import com.starkinfra.User;
import com.starkinfra.PixRequest;
import com.starkinfra.Project;
import java.util.HashMap;
import com.starkinfra.utils.Generator;
import com.starkinfra.error.ErrorElement;

public class App {

    public static void main(String[] args) throws Exception {
        run();
    }

    /**
     * Runs the Stark Infra authentication and PixKey cancel logic.
     * Can be called from the WebFlux hello route.
     */
    public static String run() throws Exception {
        User user = new Project(
            "sandbox",
            "project_id",
            "private_key"
        );

        Settings.user = user;

        StringBuilder result = new StringBuilder("Autenticado com sucesso!");

        HashMap<String, Object> params = new HashMap<>();
        params.put("limit", 3);
        params.put("after", "2019-04-01");
        params.put("before", "2030-04-30");
        params.put("types", "failed");
        Generator<PixRequest.Log> logs = PixRequest.Log.query(params);

        int i = 0;
        for (PixRequest.Log log : logs) {
            for (ErrorElement error : log.errors) {
                System.out.println(error.code + ": " + error.message);
            }
            i += 1;
            log = PixRequest.Log.get(log.id);
        }

        Object cancelKey = PixRequest.Log.query();
        result.append(" Cancel result: ").append(cancelKey);

        return result.toString();
    }
}
