package modules.Service2.rmgenout;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
@HttpExchange
public interface Service3Client {
    @GetExchange("/service3/names")
    String getNames();
}