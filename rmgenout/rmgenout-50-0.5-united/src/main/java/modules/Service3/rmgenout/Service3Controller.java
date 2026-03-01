package modules.Service3.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service3.Service3Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service3Controller {
    @Autowired
    Service3Client service3Client;

    @Autowired
    private Service19Client service19Client;

    @Autowired
    private Service38Client service38Client;

    @Autowired
    private Service2Client service2Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service36Client service36Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service45Client service45Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service28Client service28Client;

    @Autowired
    private Service15Client service15Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service5Client service5Client;

    @Autowired
    private Service8Client service8Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service32Client service32Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service14Client service14Client;

    @Autowired
    private Service9Client service9Client;

    @Autowired
    private Service29Client service29Client;

    @Autowired
    private Service33Client service33Client;

    @Autowired
    private Service42Client service42Client;

    public Service3Controller() {
    }

    @GetMapping("service3/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service3Client.getService19Names());
        names.add(service3Client.getService38Names());
        names.add(service3Client.getService2Names());
        names.add(service3Client.getService41Names());
        names.add(service3Client.getService36Names());
        names.add(service3Client.getService44Names());
        names.add(service3Client.getService45Names());
        names.add(service3Client.getService20Names());
        names.add(service3Client.getService35Names());
        names.add(service3Client.getService39Names());
        names.add(service3Client.getService26Names());
        names.add(service3Client.getService28Names());
        names.add(service3Client.getService15Names());
        names.add(service3Client.getService43Names());
        names.add(service3Client.getService37Names());
        names.add(service3Client.getService5Names());
        names.add(service3Client.getService8Names());
        names.add(service3Client.getService11Names());
        names.add(service3Client.getService32Names());
        names.add(service3Client.getService27Names());
        names.add(service3Client.getService14Names());
        names.add(service3Client.getService9Names());
        names.add(service3Client.getService29Names());
        names.add(service3Client.getService33Names());
        names.add(service3Client.getService42Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}