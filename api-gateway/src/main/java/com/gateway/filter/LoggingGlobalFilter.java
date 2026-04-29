package com.gateway.filter;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cloud.gateway.filter.GatewayFilterChain;
import org.springframework.cloud.gateway.filter.GlobalFilter;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;
import org.springframework.web.server.ServerWebExchange;

import reactor.core.publisher.Mono;

@Component
public class LoggingGlobalFilter implements GlobalFilter, Ordered {
	private static final Logger log = LoggerFactory.getLogger(LoggingGlobalFilter.class);

	@Override
	public int getOrder() {
		// TODO Auto-generated method stub
		return -1;
	}

	@Override
	public Mono<Void> filter(ServerWebExchange exchange, GatewayFilterChain chain) {
		String path=exchange.getRequest().getURI().getPath();
		String method=exchange.getRequest().getMethod().name();
		log.info("Incoming Request -> {} {}", method, path);
		return chain.filter(exchange)
				.doOnSuccess(aVoid->
				log.info("Outgoing Response -> {} {}", method, path));
	}

}
