package modules.Service34.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service28Client {
    @GetExchange("/service28/names")
    String getNames();
}