package modules.Service18.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service16Client {
    @GetExchange("/service16/names")
    String getNames();
}