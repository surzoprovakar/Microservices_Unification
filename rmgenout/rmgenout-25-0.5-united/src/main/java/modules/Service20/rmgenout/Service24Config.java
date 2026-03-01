package modules.Service20.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service24ConfigFromService20")
public class Service24Config {
    @Bean("24FromService20")
    public WebClient service24WebClient() {
        return WebClient.builder().baseUrl("http://service24:8104/").build();
    }

    @Bean("service24ClientFromService20")
    public Service24Client service24Client(@Qualifier("24")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service24WebClient())).build();
        return httpServiceProxyFactory.createClient(Service24Client.class);
    }
}