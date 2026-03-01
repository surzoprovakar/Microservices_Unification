package modules.Service5.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service9Client {
    @GetExchange("/service9/names")
    String getNames();
}