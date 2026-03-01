package rmgenout;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestClient;
import java.util.ArrayList;
import java.util.List;

@RestController
public class Service18Controller {

    @Autowired
    private Service24Client service24Client;
    @Autowired
    private Service20Client service20Client;

    public Service18Controller(){}

    @GetMapping("service18/names")
    public String names() {
        RestClient restClient = RestClient.create();

        List<String> names = new ArrayList<String>();

        names.add(service24Client.getNames()); 
        names.add(service20Client.getNames()); 
        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}
