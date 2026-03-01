package modules.Service3.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service4Client {
    @GetExchange("/service4/names")
    String getNames();
}