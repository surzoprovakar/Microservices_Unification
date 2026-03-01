package modules.Service28.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service28.Service28Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service28Controller {
    @Autowired
    Service28Client service28Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service42Client service42Client;

    public Service28Controller() {
    }

    @GetMapping("service28/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service28Client.getService38Names());
        names.add(service28Client.getService40Names());
        names.add(service28Client.getService39Names());
        names.add(service28Client.getService43Names());
        names.add(service28Client.getService35Names());
        names.add(service28Client.getService47Names());
        names.add(service28Client.getService42Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}