package rmgenout;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestClient;
import java.util.ArrayList;
import java.util.List;

@RestController
public class Service48Controller {


    public Service48Controller(){}

    @GetMapping("service48/names")
    public String names() {
        RestClient restClient = RestClient.create();

        List<String> names = new ArrayList<String>();

        names.add(this.getClass().getSimpleName());
        return names.toString();
    }
}
