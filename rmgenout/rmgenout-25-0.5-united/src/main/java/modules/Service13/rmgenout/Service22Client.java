package modules.Service13.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service22Client {
    @GetExchange("/service22/names")
    String getNames();
}