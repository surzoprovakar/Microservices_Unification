package modules.Service15.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service15.Service15Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service15Controller {
    @Autowired
    Service15Client service15Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service40Client service40Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service18Client service18Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service13Client service13Client;

    @Autowired
    private Service23Client service23Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service42Client service42Client;

    @Autowired
    private Service17Client service17Client;

    public Service15Controller() {
    }

    @GetMapping("service15/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service15Client.getService19Names());
        names.add(service15Client.getService25Names());
        names.add(service15Client.getService40Names());
        names.add(service15Client.getService39Names());
        names.add(service15Client.getService49Names());
        names.add(service15Client.getService26Names());
        names.add(service15Client.getService28Names());
        names.add(service15Client.getService43Names());
        names.add(service15Client.getService37Names());
        names.add(service15Client.getService16Names());
        names.add(service15Client.getService41Names());
        names.add(service15Client.getService27Names());
        names.add(service15Client.getService18Names());
        names.add(service15Client.getService20Names());
        names.add(service15Client.getService21Names());
        names.add(service15Client.getService46Names());
        names.add(service15Client.getService29Names());
        names.add(service15Client.getService33Names());
        names.add(service15Client.getService35Names());
        names.add(service15Client.getService13Names());
        names.add(service15Client.getService23Names());
        names.add(service15Client.getService31Names());
        names.add(service15Client.getService42Names());
        names.add(service15Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}