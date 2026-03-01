package modules.Service31.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service36Client {
    @GetExchange("/service36/names")
    String getNames();
}