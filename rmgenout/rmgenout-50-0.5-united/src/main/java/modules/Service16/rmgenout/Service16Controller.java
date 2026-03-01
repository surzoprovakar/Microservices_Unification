package modules.Service16.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service16.Service16Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service16Controller {
    @Autowired
    Service16Client service16Client;

    @Autowired
    private Service24Client service24Client;

    @Autowired
    private Service39Client service39Client;

    @Autowired
    private Service26Client service26Client;

    @Autowired
    private Service43Client service43Client;

    @Autowired
    private Service37Client service37Client;

    @Autowired
    private Service47Client service47Client;

    @Autowired
    private Service41Client service41Client;

    @Autowired
    private Service48Client service48Client;

    @Autowired
    private Service44Client service44Client;

    @Autowired
    private Service21Client service21Client;

    @Autowired
    private Service46Client service46Client;

    @Autowired
    private Service35Client service35Client;

    @Autowired
    private Service31Client service31Client;

    @Autowired
    private Service17Client service17Client;

    public Service16Controller() {
    }

    @GetMapping("service16/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service16Client.getService24Names());
        names.add(service16Client.getService39Names());
        names.add(service16Client.getService26Names());
        names.add(service16Client.getService43Names());
        names.add(service16Client.getService37Names());
        names.add(service16Client.getService47Names());
        names.add(service16Client.getService41Names());
        names.add(service16Client.getService48Names());
        names.add(service16Client.getService44Names());
        names.add(service16Client.getService21Names());
        names.add(service16Client.getService46Names());
        names.add(service16Client.getService35Names());
        names.add(service16Client.getService31Names());
        names.add(service16Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}