package modules.Service16.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service24Client {
    @GetExchange("/service24/names")
    String getNames();
}