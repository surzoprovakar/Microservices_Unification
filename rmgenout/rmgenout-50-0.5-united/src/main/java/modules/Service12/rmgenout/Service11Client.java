package modules.Service12.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service11Client {
    @GetExchange("/service11/names")
    String getNames();
}