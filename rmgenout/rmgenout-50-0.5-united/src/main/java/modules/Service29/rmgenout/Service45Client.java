package modules.Service29.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service45Client {
    @GetExchange("/service45/names")
    String getNames();
}