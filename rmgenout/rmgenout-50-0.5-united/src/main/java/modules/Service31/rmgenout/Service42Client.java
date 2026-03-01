package modules.Service31.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service42Client {
    @GetExchange("/service42/names")
    String getNames();
}