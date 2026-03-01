package modules.Service29.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service49Client {
    @GetExchange("/service49/names")
    String getNames();
}