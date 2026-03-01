package modules.Service21.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service29Client {
    @GetExchange("/service29/names")
    String getNames();
}