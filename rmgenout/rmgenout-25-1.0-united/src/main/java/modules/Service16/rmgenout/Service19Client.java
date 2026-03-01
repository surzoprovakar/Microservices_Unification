package modules.Service16.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service19Client {
    @GetExchange("/service19/names")
    String getNames();
}