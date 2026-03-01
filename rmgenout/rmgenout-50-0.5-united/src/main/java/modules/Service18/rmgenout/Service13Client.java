package modules.Service18.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service13Client {
    @GetExchange("/service13/names")
    String getNames();
}