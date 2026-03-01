package modules.Service20.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service20.Service20Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service20Controller {
    @Autowired
    Service20Client service20Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service23Client service23Client;

    public Service20Controller() {
    }

    @GetMapping("service20/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service20Client.getService24Names());
        names.add(service20Client.getService21Names());
        names.add(service20Client.getService22Names());
        names.add(service20Client.getService23Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}