package modules.Service24.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service38Client {
    @GetExchange("/service38/names")
    String getNames();
}