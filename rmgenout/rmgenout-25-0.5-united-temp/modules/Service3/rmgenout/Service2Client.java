package modules.Service3.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service2Client {
    @GetExchange("/service2/names")
    String getNames();
}