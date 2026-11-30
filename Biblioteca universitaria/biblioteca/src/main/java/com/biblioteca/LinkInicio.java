package com.biblioteca;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.mvc.method.RequestMappingInfo;
import org.springframework.web.servlet.mvc.method.annotation.RequestMappingHandlerMapping;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class LinkInicio {

    @Value("${server.port}")
    private String puerto;

    @Autowired
    @Qualifier("requestMappingHandlerMapping")
    private RequestMappingHandlerMapping handlerMapping;

    @EventListener(ApplicationReadyEvent.class)
    public void mostrarLinks() {
        List<String> rutas = new ArrayList<>();

        for (Map.Entry<RequestMappingInfo, HandlerMethod> entrada : handlerMapping.getHandlerMethods().entrySet()) {
            RequestMappingInfo info = entrada.getKey();
            HandlerMethod metodo = entrada.getValue();

            // 1. Solo controllers de tu proyecto
            if (!metodo.getBeanType().getPackageName().startsWith("com.biblioteca")) {
                continue;
            }

            // 2. Solo páginas que se abren con GET
            boolean esGet = info.getMethodsCondition().getMethods().contains(RequestMethod.GET);
            if (!esGet) {
                continue;
            }

            // 3. Guardar las rutas, sin las que no son páginas
            for (String ruta : info.getPatternValues()) {
                if (!ruta.equals("/") && !ruta.equals("/logout") && !ruta.contains("{")) {
                    rutas.add(ruta);
                }
            }
        }

        // 4. Ordenar alfabéticamente, con /login primero
        rutas.sort((a, b) -> {
            if (a.equals("/login")) return -1;
            if (b.equals("/login")) return 1;
            return a.compareTo(b);
        });

        System.out.println("\n>>> Aplicación lista. Links disponibles:");
        for (String ruta : rutas) {
            System.out.println("    http://localhost:" + puerto + ruta);
        }
        System.out.println();
    }
}