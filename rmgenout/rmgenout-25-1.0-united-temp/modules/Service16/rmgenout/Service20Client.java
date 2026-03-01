package modules.Service16.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service20Client {
    @GetExchange("/service20/names")
    String getNames();
}