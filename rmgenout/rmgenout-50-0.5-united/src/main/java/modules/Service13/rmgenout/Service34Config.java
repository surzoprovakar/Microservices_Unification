package modules.Service13.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service34ConfigFromService13")
public class Service34Config {
    @Bean("34FromService13")
    public WebClient service34WebClient() {
        return WebClient.builder().baseUrl("http://service34:8114/").build();
    }

    @Bean("service34ClientFromService13")
    public Service34Client service34Client(@Qualifier("34")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service34WebClient())).build();
        return httpServiceProxyFactory.createClient(Service34Client.class);
    }
}