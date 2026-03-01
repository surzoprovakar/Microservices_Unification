package modules.Service2.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service1Client {
    @GetExchange("/service1/names")
    String getNames();
}