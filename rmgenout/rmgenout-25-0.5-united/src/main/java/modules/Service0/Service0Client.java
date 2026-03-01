package modules.Service0;
import modules.Service1.Service1Api;
import modules.Service10.Service10Api;
import modules.Service11.Service11Api;
import modules.Service16.Service16Api;
import modules.Service18.Service18Api;
import modules.Service2.Service2Api;
import modules.Service20.Service20Api;
import modules.Service3.Service3Api;
import modules.Service6.Service6Api;
import modules.Service8.Service8Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component
public class Service0Client {
    @Autowired
    Service8Api service8Api;

    @Autowired
    Service6Api service6Api;

    @Autowired
    Service3Api service3Api;

    @Autowired
    Service2Api service2Api;

    @Autowired
    Service20Api service20Api;

    @Autowired
    Service1Api service1Api;

    @Autowired
    Service18Api service18Api;

    @Autowired
    Service16Api service16Api;

    @Autowired
    Service11Api service11Api;

    @Autowired
    Service10Api service10Api;

    public String getService10Names() {
        String input = service10Api.getService10Names();
        return input;
    }

    public String getService11Names() {
        String input = service11Api.getService11Names();
        return input;
    }

    public String getService16Names() {
        String input = service16Api.getService16Names();
        return input;
    }

    public String getService18Names() {
        String input = service18Api.getService18Names();
        return input;
    }

    public String getService1Names() {
        String input = service1Api.getService1Names();
        return input;
    }

    public String getService20Names() {
        String input = service20Api.getService20Names();
        return input;
    }

    public String getService2Names() {
        String input = service2Api.getService2Names();
        return input;
    }

    public String getService3Names() {
        String input = service3Api.getService3Names();
        return input;
    }

    public String getService6Names() {
        String input = service6Api.getService6Names();
        return input;
    }

    public String getService8Names() {
        String input = service8Api.getService8Names();
        return input;
    }
}