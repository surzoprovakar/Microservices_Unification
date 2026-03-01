package modules.Service31.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service34Client {
    @GetExchange("/service34/names")
    String getNames();
}