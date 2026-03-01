package modules.Service10.rmgenout;
import java.util.ArrayList;
import java.util.List;
import modules.Service10.Service10Client;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestClient;
@RestController
public class Service10Controller {
    @Autowired
    Service10Client service10Client;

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
        names.add(service10Client.getService24Names());
        names.add(service10Client.getService39Names());
        names.add(service10Client.getService26Names());
        names.add(service10Client.getService28Names());
        names.add(service10Client.getService15Names());
        names.add(service10Client.getService43Names());
        names.add(service10Client.getService47Names());
        names.add(service10Client.getService16Names());
        names.add(service10Client.getService0Names());
        names.add(service10Client.getService6Names());
        names.add(service10Client.getService7Names());
        names.add(service10Client.getService12Names());
        names.add(service10Client.getService11Names());
        names.add(service10Client.getService27Names());
        names.add(service10Client.getService9Names());
        names.add(service10Client.getService20Names());
        names.add(service10Client.getService21Names());
        names.add(service10Client.getService29Names());
        names.add(service10Client.getService33Names());
        names.add(service10Client.getService35Names());
        names.add(service10Client.getService13Names());
        names.add(service10Client.getService23Names());
        names.add(service10Client.getService17Names());
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}