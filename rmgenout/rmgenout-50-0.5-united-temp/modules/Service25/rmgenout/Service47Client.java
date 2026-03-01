package modules.Service25.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service47Client {
    @GetExchange("/service47/names")
    String getNames();
}