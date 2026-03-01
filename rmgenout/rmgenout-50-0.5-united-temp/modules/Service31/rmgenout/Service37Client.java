package modules.Service31.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service37Client {
    @GetExchange("/service37/names")
    String getNames();
}