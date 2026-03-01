package modules.Service17.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service44Client {
    @GetExchange("/service44/names")
    String getNames();
}