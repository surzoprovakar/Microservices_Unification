package modules.Service9.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service9.Service9Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service9Controller {
    @Autowired
    Service9Client service9Client;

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
        names.add(service9Client.getService19Names());
        names.add(service9Client.getService25Names());
        names.add(service9Client.getService38Names());
        names.add(service9Client.getService40Names());
        names.add(service9Client.getService49Names());
        names.add(service9Client.getService15Names());
        names.add(service9Client.getService37Names());
        names.add(service9Client.getService36Names());
        names.add(service9Client.getService6Names());
        names.add(service9Client.getService44Names());
        names.add(service9Client.getService12Names());
        names.add(service9Client.getService45Names());
        names.add(service9Client.getService11Names());
        names.add(service9Client.getService27Names());
        names.add(service9Client.getService30Names());
        names.add(service9Client.getService14Names());
        names.add(service9Client.getService20Names());
        names.add(service9Client.getService46Names());
        names.add(service9Client.getService29Names());
        names.add(service9Client.getService33Names());
        names.add(service9Client.getService13Names());
        names.add(service9Client.getService23Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}