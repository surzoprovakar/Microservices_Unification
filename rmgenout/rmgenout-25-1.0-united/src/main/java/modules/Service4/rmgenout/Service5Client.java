package modules.Service4.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service5Client {
    @GetExchange("/service5/names")
    String getNames();
}