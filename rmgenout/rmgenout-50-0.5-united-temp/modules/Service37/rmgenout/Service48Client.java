package modules.Service37.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service48Client {
    @GetExchange("/service48/names")
    String getNames();
}