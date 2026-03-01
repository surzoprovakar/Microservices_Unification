package modules.Service17.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service18Client {
    @GetExchange("/service18/names")
    String getNames();
}