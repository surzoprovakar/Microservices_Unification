package modules.Service23.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service23.Service23Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service23Controller {
    @Autowired
    Service23Client service23Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    public Service23Controller() {
    }

    @GetMapping("service23/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service23Client.getService30Names());
        names.add(service23Client.getService40Names());
        names.add(service23Client.getService24Names());
        names.add(service23Client.getService49Names());
        names.add(service23Client.getService26Names());
        names.add(service23Client.getService28Names());
        names.add(service23Client.getService35Names());
        names.add(service23Client.getService47Names());
        names.add(service23Client.getService42Names());
        names.add(service23Client.getService36Names());
        names.add(service23Client.getService44Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}