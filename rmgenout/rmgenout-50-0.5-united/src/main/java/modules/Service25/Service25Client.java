package modules.Service25;
import modules.Service26.Service26Api;
import modules.Service28.Service28Api;
import modules.Service29.Service29Api;
import modules.Service32.Service32Api;
import modules.Service33.Service33Api;
import modules.Service36.Service36Api;
import modules.Service37.Service37Api;
import modules.Service38.Service38Api;
import modules.Service40.Service40Api;
import modules.Service41.Service41Api;
import modules.Service43.Service43Api;
import modules.Service47.Service47Api;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
@Component("service25ClientFromService25")
public class Service25Client {
    @Autowired
    Service47Api service47Api;

    @Autowired
    Service43Api service43Api;

    @Autowired
    Service41Api service41Api;

    @Autowired
    Service40Api service40Api;

    @Autowired
    Service38Api service38Api;

    @Autowired
    Service37Api service37Api;

    @Autowired
    Service36Api service36Api;

    @Autowired
    Service33Api service33Api;

    @Autowired
    Service32Api service32Api;

    @Autowired
    Service29Api service29Api;

    @Autowired
    Service28Api service28Api;

    @Autowired
    Service26Api service26Api;

    public String getService26Names() {
        String input = service26Api.getService26Names();
        return input;
    }

    public String getService28Names() {
        String input = service28Api.getService28Names();
        return input;
    }

    public String getService29Names() {
        String input = service29Api.getService29Names();
        return input;
    }

    public String getService32Names() {
        String input = service32Api.getService32Names();
        return input;
    }

    public String getService33Names() {
        String input = service33Api.getService33Names();
        return input;
    }

    public String getService36Names() {
        String input = service36Api.getService36Names();
        return input;
    }

    public String getService37Names() {
        String input = service37Api.getService37Names();
        return input;
    }

    public String getService38Names() {
        String input = service38Api.getService38Names();
        return input;
    }

    public String getService40Names() {
        String input = service40Api.getService40Names();
        return input;
    }

    public String getService41Names() {
        String input = service41Api.getService41Names();
        return input;
    }

    public String getService43Names() {
        String input = service43Api.getService43Names();
        return input;
    }

    public String getService47Names() {
        String input = service47Api.getService47Names();
        return input;
    }
}