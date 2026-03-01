package modules.Service13.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service14Client {
    @GetExchange("/service14/names")
    String getNames();
}