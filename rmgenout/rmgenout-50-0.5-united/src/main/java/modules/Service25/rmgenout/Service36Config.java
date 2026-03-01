package modules.Service25.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service36ConfigFromService25")
public class Service36Config {
    @Bean("36FromService25")
    public WebClient service36WebClient() {
        return WebClient.builder().baseUrl("http://service36:8116/").build();
    }

    @Bean("service36ClientFromService25")
    public Service36Client service36Client(@Qualifier("36")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service36WebClient())).build();
        return httpServiceProxyFactory.createClient(Service36Client.class);
    }
}