package modules.Service41.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service39Client {
    @GetExchange("/service39/names")
    String getNames();
}