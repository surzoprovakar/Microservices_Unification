package modules.Service13.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service15Client {
    @GetExchange("/service15/names")
    String getNames();
}