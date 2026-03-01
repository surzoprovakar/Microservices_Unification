package modules.Service29.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service33Client {
    @GetExchange("/service33/names")
    String getNames();
}