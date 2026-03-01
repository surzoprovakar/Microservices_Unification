package modules.Service12.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service6Client {
    @GetExchange("/service6/names")
    String getNames();
}