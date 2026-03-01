package modules.Service27.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service43Client {
    @GetExchange("/service43/names")
    String getNames();
}