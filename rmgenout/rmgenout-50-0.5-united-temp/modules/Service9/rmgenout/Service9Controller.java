package modules.Service9.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service9Controller {
    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service23Client service23Client;

    public Service9Controller() {
    }

    @GetMapping("service9/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service19Client.getNames());
        names.add(service25Client.getNames());
        names.add(service38Client.getNames());
        names.add(service40Client.getNames());
        names.add(service49Client.getNames());
        names.add(service15Client.getNames());
        names.add(service37Client.getNames());
        names.add(service36Client.getNames());
        names.add(service6Client.getNames());
        names.add(service44Client.getNames());
        names.add(service12Client.getNames());
        names.add(service45Client.getNames());
        names.add(service11Client.getNames());
        names.add(service27Client.getNames());
        names.add(service30Client.getNames());
        names.add(service14Client.getNames());
        names.add(service20Client.getNames());
        names.add(service46Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service13Client.getNames());
        names.add(service23Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}