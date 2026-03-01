package modules.Service22.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service26Client {
    @GetExchange("/service26/names")
    String getNames();
}