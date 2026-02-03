/*
 * Copyright 2017-2020 the original author or authors.
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 *      https://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package org.springframework.cloud.netflix.ribbon;

import java.util.List;

import org.springframework.boot.context.properties.ConfigurationProperties;

/**
 * 在 Spring Cloud Ribbon 中， * Ribbon 客户端（如 RestTemplate 或 FeignClient）默认采用懒加载(Lazy Initialization)机制。
 * <p>
 * RibbonEagerLoadProperties 的核心作用是提前初始化关键组件，彻底解决首次调用时因组件初始化导致的性能损耗。
 * </p>
 * <p>
 * 也就是说说，我们在使用openfeign的时候，如果对于一些核心服务，可以给予提前初始化，从而避免首次调用时因组件初始化导致的性能损耗。
 * </p>
 *
 * @author Biju Kunjummen
 */
@ConfigurationProperties(prefix = "ribbon.eager-load")
public class RibbonEagerLoadProperties {
	/**
	 * 默认禁用预加载，避免无谓的性能开销
	 */
	private boolean enabled = false;
	/**
	 * 动态服务列表（如 serviceA,serviceB），决定哪些 Ribbon 客户端需预初始化
	 */
	private List<String> clients;

	public boolean isEnabled() {
		return enabled;
	}

	public void setEnabled(boolean enabled) {
		this.enabled = enabled;
	}

	public List<String> getClients() {
		return clients;
	}

	public void setClients(List<String> clients) {
		this.clients = clients;
	}

}
