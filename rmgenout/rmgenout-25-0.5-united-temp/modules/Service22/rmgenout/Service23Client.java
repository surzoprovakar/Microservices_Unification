package modules.Service22.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service23Client {
    @GetExchange("/service23/names")
    String getNames();
}