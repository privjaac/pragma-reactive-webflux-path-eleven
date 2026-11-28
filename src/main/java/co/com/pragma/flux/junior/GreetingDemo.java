package co.com.pragma.flux.junior;


import lombok.SneakyThrows;
import org.springframework.core.io.DefaultResourceLoader;
import org.springframework.core.io.Resource;
import org.springframework.core.io.ResourceLoader;
import reactor.core.publisher.Flux;
import reactor.core.publisher.Mono;
import reactor.core.scheduler.Scheduler;
import reactor.core.scheduler.Schedulers;

import java.io.InputStream;
import java.io.Serializable;
import java.nio.charset.StandardCharsets;

public class GreetingDemo implements Serializable {

    @SneakyThrows
    public Flux<String> sayHello() {

        ResourceLoader resourceLoader = new DefaultResourceLoader();
        Resource resource = resourceLoader.getResource("people.txt");
        String people = resource.getContentAsString(StandardCharsets.UTF_8);

        return  Flux.fromStream(people.lines())
                .filter(s -> !s.isBlank())
                .map(value -> "Hola! "+ value +" ¿Como estas?! ")
                .switchIfEmpty(Flux.error(
                        new EmptyFileException("El archivo people.tx se encuentra vacio!")
                ));

//        return Mono.fromCallable(() -> {
//            ResourceLoader resourceLoader = new DefaultResourceLoader();
//            Resource resource = resourceLoader.getResource("people.txt");
//            try (InputStream in = resource.getInputStream()) {
//                return  new String(in.readAllBytes(), StandardCharsets.UTF_8);
//            }
//        }).subscribeOn(Schedulers.boundedElastic())
//                .flatMapMany(conten -> Flux.fromStream(conten.lines()))
//                .filter(s -> !s.isBlank())
//                .map(value -> "Hola! "+ value +" ¿Como estas?! ")
//                .switchIfEmpty(Flux.error(
//                        new EmptyFileException("El archivo people.tx se encuentra vacio!")
//                ));
    }
}
