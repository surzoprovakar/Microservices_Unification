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
    private Service40Client service40Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service22Client service22Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service13Controller() {
    }

    @GetMapping("service13/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service13Client.getService40Names());
        names.add(service13Client.getService24Names());
        names.add(service13Client.getService39Names());
        names.add(service13Client.getService49Names());
        names.add(service13Client.getService28Names());
        names.add(service13Client.getService16Names());
        names.add(service13Client.getService48Names());
        names.add(service13Client.getService44Names());
        names.add(service13Client.getService34Names());
        names.add(service13Client.getService45Names());
        names.add(service13Client.getService32Names());
        names.add(service13Client.getService20Names());
        names.add(service13Client.getService21Names());
        names.add(service13Client.getService22Names());
        names.add(service13Client.getService46Names());
        names.add(service13Client.getService29Names());
        names.add(service13Client.getService35Names());
        names.add(service13Client.getService23Names());
        names.add(service13Client.getService31Names());
        names.add(service13Client.getService42Names());
        names.add(service13Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}