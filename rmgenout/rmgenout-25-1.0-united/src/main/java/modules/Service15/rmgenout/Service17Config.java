package modules.Service15.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service17ConfigFromService15")
public class Service17Config {
    @Bean("17FromService15")
    public WebClient service17WebClient() {
        return WebClient.builder().baseUrl("http://service17:8097/").build();
    }

    @Bean("service17ClientFromService15")
    public Service17Client service17Client(@Qualifier("17")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service17WebClient())).build();
        return httpServiceProxyFactory.createClient(Service17Client.class);
    }
}