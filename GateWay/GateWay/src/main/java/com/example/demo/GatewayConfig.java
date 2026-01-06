package com.example.demo;

import org.springframework.context.annotation.Configuration;

/**
 * Configuration du Gateway avec Eureka
 * 
 * Note: Pour Spring Cloud Gateway WebMVC, la configuration des routes
 * se fait via le fichier app.yml (application.yml renommé).
 * 
 * La route /clients/** est configurée pour router vers lb://SERVICE-CLIENT
 * via la configuration YAML dans app.yml.
 * 
 * Alternative - Configuration dynamique avec DiscoveryClientRouteDefinitionLocator:
 * Pour activer le routage dynamique par nom de service, décommentez le bean ci-dessous
 * et accédez aux services via: http://localhost:8888/SERVICE-CLIENT/clients
 */
@Configuration
public class GatewayConfig {
	
	// Pour WebMVC Gateway, RouteLocator et RouteLocatorBuilder ne sont pas disponibles
	// comme dans WebFlux Gateway. La configuration se fait via YAML (app.yml).
	// 
	// Si vous souhaitez utiliser le routage dynamique, vous pouvez activer
	// spring.cloud.gateway.discovery.locator.enabled=true dans application.properties
	// et accéder aux services via: http://localhost:8888/SERVICE-CLIENT/clients
	
	/*
	 * Alternative - Bean pour routage dynamique (nécessite les bonnes classes):
	 * 
	 * @Bean
	 * DiscoveryClientRouteDefinitionLocator routesDynamique(
	 * 		DiscoveryClient dc, DiscoveryLocatorProperties dlp) {
	 * 	return new DiscoveryClientRouteDefinitionLocator(dc, dlp);
	 * }
	 */
}

