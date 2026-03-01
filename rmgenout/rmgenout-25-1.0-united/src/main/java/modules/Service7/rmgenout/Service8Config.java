package modules.Service7.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service8ConfigFromService7")
public class Service8Config {
    @Bean("8FromService7")
    public WebClient service8WebClient() {
        return WebClient.builder().baseUrl("http://service8:8088/").build();
    }

    @Bean("service8ClientFromService7")
    public Service8Client service8Client(@Qualifier("8")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service8WebClient())).build();
        return httpServiceProxyFactory.createClient(Service8Client.class);
    }
}