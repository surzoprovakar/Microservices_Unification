package modules.Service15.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service25Client {
    @GetExchange("/service25/names")
    String getNames();
}