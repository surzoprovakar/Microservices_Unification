package modules.Service11.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service23Client {
    @GetExchange("/service23/names")
    String getNames();
}