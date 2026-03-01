package modules.Service10.rmgenout;
import java.util.ArrayList;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service10Controller {
    @Autowired
    private Service24Client service24Client;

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
    private Service47Client service47Client;

    @Autowired
    private Service16Client service16Client;

    @Autowired
    private Service0Client service0Client;

    @Autowired
    private Service6Client service6Client;

    @Autowired
    private Service7Client service7Client;

    @Autowired
    private Service12Client service12Client;

    @Autowired
    private Service11Client service11Client;

    @Autowired
    private Service27Client service27Client;

    @Autowired
    private Service9Client service9Client;

    @Autowired
    private Service20Client service20Client;

    @Autowired
    private Service21Client service21Client;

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
    private Service17Client service17Client;

    public Service10Controller() {
    }

    @GetMapping("service10/names")
    public String names() {
        RestClient restClient = RestClient.create();
        List<String> names = new ArrayList<String>();
        names.add(service24Client.getNames());
        names.add(service39Client.getNames());
        names.add(service26Client.getNames());
        names.add(service28Client.getNames());
        names.add(service15Client.getNames());
        names.add(service43Client.getNames());
        names.add(service47Client.getNames());
        names.add(service16Client.getNames());
        names.add(service0Client.getNames());
        names.add(service6Client.getNames());
        names.add(service7Client.getNames());
        names.add(service12Client.getNames());
        names.add(service11Client.getNames());
        names.add(service27Client.getNames());
        names.add(service9Client.getNames());
        names.add(service20Client.getNames());
        names.add(service21Client.getNames());
        names.add(service29Client.getNames());
        names.add(service33Client.getNames());
        names.add(service35Client.getNames());
        names.add(service13Client.getNames());
        names.add(service23Client.getNames());
        names.add(service17Client.getNames());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}