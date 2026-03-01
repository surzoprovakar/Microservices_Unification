package modules.Service10.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service27Client {
    @GetExchange("/service27/names")
    String getNames();
}