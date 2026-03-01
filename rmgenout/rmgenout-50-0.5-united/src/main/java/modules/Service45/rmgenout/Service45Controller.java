package modules.Service45.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service45.Service45Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service45Controller {
    @Autowired
    Service45Client service45Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service48Client service48Client;

    public Service45Controller() {
    }

    @GetMapping("service45/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service45Client.getService39Names());
        names.add(service45Client.getService49Names());
        names.add(service45Client.getService47Names());
        names.add(service45Client.getService48Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}