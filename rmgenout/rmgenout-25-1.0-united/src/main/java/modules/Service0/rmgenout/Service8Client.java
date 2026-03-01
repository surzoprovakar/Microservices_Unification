package modules.Service0.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service8Client {
    @GetExchange("/service8/names")
    String getNames();
}