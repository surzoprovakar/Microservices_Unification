package modules.Service14.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service35Client {
    @GetExchange("/service35/names")
    String getNames();
}