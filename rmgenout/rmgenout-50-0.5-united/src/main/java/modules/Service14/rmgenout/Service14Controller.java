package modules.Service14.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service14.Service14Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service14Controller {
    @Autowired
    Service14Client service14Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service30Client service30Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service14Controller() {
    }

    @GetMapping("service14/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service14Client.getService25Names());
        names.add(service14Client.getService38Names());
        names.add(service14Client.getService40Names());
        names.add(service14Client.getService24Names());
        names.add(service14Client.getService15Names());
        names.add(service14Client.getService47Names());
        names.add(service14Client.getService16Names());
        names.add(service14Client.getService48Names());
        names.add(service14Client.getService36Names());
        names.add(service14Client.getService6Names());
        names.add(service14Client.getService34Names());
        names.add(service14Client.getService11Names());
        names.add(service14Client.getService32Names());
        names.add(service14Client.getService30Names());
        names.add(service14Client.getService21Names());
        names.add(service14Client.getService22Names());
        names.add(service14Client.getService29Names());
        names.add(service14Client.getService33Names());
        names.add(service14Client.getService35Names());
        names.add(service14Client.getService23Names());
        names.add(service14Client.getService42Names());
        names.add(service14Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}