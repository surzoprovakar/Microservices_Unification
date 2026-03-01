package modules.Service18.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service30Client {
    @GetExchange("/service30/names")
    String getNames();
}