package modules.Service24.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service38ConfigFromService24")
public class Service38Config {
    @Bean("38FromService24")
    public WebClient service38WebClient() {
        return WebClient.builder().baseUrl("http://service38:8118/").build();
    }

    @Bean("service38ClientFromService24")
    public Service38Client service38Client(@Qualifier("38")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service38WebClient())).build();
        return httpServiceProxyFactory.createClient(Service38Client.class);
    }
}