package modules.Service13.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service13.Service13Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service13Controller {
    @Autowired
    Service13Client service13Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service17Client service17Client;

    public Service13Controller() {
    }

    @GetMapping("service13/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service13Client.getService19Names());
        names.add(service13Client.getService18Names());
        names.add(service13Client.getService14Names());
        names.add(service13Client.getService24Names());
        names.add(service13Client.getService20Names());
        names.add(service13Client.getService21Names());
        names.add(service13Client.getService22Names());
        names.add(service13Client.getService15Names());
        names.add(service13Client.getService16Names());
        names.add(service13Client.getService23Names());
        names.add(service13Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}