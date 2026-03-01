package modules.Service8.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service8Controller {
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
        names.add(service25Client.getNames());
        names.add(service24Client.getNames());
        names.add(service39Client.getNames());
        names.add(service49Client.getNames());
        names.add(service28Client.getNames());
        names.add(service15Client.getNames());
        names.add(service43Client.getNames());
        names.add(service47Client.getNames());
        names.add(service41Client.getNames());
        names.add(service48Client.getNames());
        names.add(service36Client.getNames());
        names.add(service44Client.getNames());
        names.add(service12Client.getNames());
        names.add(service34Client.getNames());
        names.add(service45Client.getNames());
        names.add(service11Client.getNames());
        names.add(service32Client.getNames());
        names.add(service9Client.getNames());
        names.add(service21Client.getNames());
        names.add(service22Client.getNames());
        names.add(service46Client.getNames());
        names.add(service29Client.getNames());
        names.add(service35Client.getNames());
        names.add(service23Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}