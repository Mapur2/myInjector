import org.spring.annotations.PostConstruct;
import org.spring.annotations.PreDestroy;
import org.spring.annotations.Service;

@Service
public class TestBean {
    @PostConstruct
    public void onInit(){

    }

    @PreDestroy
    public void  onDestroy(){

    }
}
