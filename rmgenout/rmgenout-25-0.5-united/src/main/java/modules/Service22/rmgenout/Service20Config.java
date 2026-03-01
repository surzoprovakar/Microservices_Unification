package modules.Service22.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service20ConfigFromService22")
public class Service20Config {
    @Bean("20FromService22")
    public WebClient service20WebClient() {
        return WebClient.builder().baseUrl("http://service20:8100/").build();
    }

    @Bean("service20ClientFromService22")
    public Service20Client service20Client(@Qualifier("20")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service20WebClient())).build();
        return httpServiceProxyFactory.createClient(Service20Client.class);
    }
}