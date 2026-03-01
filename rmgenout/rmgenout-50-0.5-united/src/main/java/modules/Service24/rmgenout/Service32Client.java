package modules.Service24.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service32Client {
    @GetExchange("/service32/names")
    String getNames();
}