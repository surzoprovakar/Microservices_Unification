package modules.Service12.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service17Client {
    @GetExchange("/service17/names")
    String getNames();
}