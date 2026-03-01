package modules.Service19.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service31Client {
    @GetExchange("/service31/names")
    String getNames();
}