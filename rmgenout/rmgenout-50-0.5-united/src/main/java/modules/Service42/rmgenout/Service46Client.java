package modules.Service42.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service46Client {
    @GetExchange("/service46/names")
    String getNames();
}