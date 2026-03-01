package modules.Service8.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service8.Service8Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service8Controller {
    @Autowired
    Service8Client service8Client;

    @Autowired
    private Service25Client service25Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service49Client service49Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service34Client service34Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service9Client service9Client;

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

    public Service8Controller() {
    }

    @GetMapping("service8/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service8Client.getService25Names());
        names.add(service8Client.getService24Names());
        names.add(service8Client.getService39Names());
        names.add(service8Client.getService49Names());
        names.add(service8Client.getService28Names());
        names.add(service8Client.getService15Names());
        names.add(service8Client.getService43Names());
        names.add(service8Client.getService47Names());
        names.add(service8Client.getService41Names());
        names.add(service8Client.getService48Names());
        names.add(service8Client.getService36Names());
        names.add(service8Client.getService44Names());
        names.add(service8Client.getService12Names());
        names.add(service8Client.getService34Names());
        names.add(service8Client.getService45Names());
        names.add(service8Client.getService11Names());
        names.add(service8Client.getService32Names());
        names.add(service8Client.getService9Names());
        names.add(service8Client.getService21Names());
        names.add(service8Client.getService22Names());
        names.add(service8Client.getService46Names());
        names.add(service8Client.getService29Names());
        names.add(service8Client.getService35Names());
        names.add(service8Client.getService23Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}