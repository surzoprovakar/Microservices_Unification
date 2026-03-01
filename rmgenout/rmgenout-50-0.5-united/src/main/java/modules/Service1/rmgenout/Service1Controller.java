package modules.Service1.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service1.Service1Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service1Controller {
    @Autowired
    Service1Client service1Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service4Client service4Client;

    @Autowired
    private Service10Client service10Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service0Client service0Client;

    @Autowired
    private Service5Client service5Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service23Client service23Client;

    public Service1Controller() {
    }

    @GetMapping("service1/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service1Client.getService19Names());
        names.add(service1Client.getService24Names());
        names.add(service1Client.getService41Names());
        names.add(service1Client.getService6Names());
        names.add(service1Client.getService34Names());
        names.add(service1Client.getService45Names());
        names.add(service1Client.getService20Names());
        names.add(service1Client.getService46Names());
        names.add(service1Client.getService35Names());
        names.add(service1Client.getService4Names());
        names.add(service1Client.getService10Names());
        names.add(service1Client.getService26Names());
        names.add(service1Client.getService28Names());
        names.add(service1Client.getService37Names());
        names.add(service1Client.getService47Names());
        names.add(service1Client.getService16Names());
        names.add(service1Client.getService0Names());
        names.add(service1Client.getService5Names());
        names.add(service1Client.getService8Names());
        names.add(service1Client.getService12Names());
        names.add(service1Client.getService11Names());
        names.add(service1Client.getService32Names());
        names.add(service1Client.getService22Names());
        names.add(service1Client.getService29Names());
        names.add(service1Client.getService33Names());
        names.add(service1Client.getService13Names());
        names.add(service1Client.getService23Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}