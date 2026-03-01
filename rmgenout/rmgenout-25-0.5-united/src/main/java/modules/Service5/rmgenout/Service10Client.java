package modules.Service5.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service10Client {
    @GetExchange("/service10/names")
    String getNames();
}