package modules.Service24.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service24Controller {
    public Service24Controller() {
    }

    @GetMapping("service24/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}