package modules.Service30.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service40Client {
    @GetExchange("/service40/names")
    String getNames();
}