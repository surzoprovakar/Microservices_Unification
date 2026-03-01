package modules.Service6.rmgenout;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.service.invoker.HttpServiceProxyFactory;
import org.springframework.web.reactive.function.client.WebClient;
import org.springframework.web.reactive.function.client.support.WebClientAdapter;
@Configuration("service15ConfigFromService6")
public class Service15Config {
    @Bean("15FromService6")
    public WebClient service15WebClient() {
        return WebClient.builder().baseUrl("http://service15:8095/").build();
    }

    @Bean("service15ClientFromService6")
    public Service15Client service15Client(@Qualifier("15")
    WebClient webClient) {
        HttpServiceProxyFactory httpServiceProxyFactory = HttpServiceProxyFactory.builder(WebClientAdapter.forClient(service15WebClient())).build();
        return httpServiceProxyFactory.createClient(Service15Client.class);
    }
}