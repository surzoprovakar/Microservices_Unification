package modules.Service24.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service41Client {
    @GetExchange("/service41/names")
    String getNames();
}