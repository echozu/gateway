package com.muse.gatewaysample;

import org.springframework.cloud.gateway.filter.GatewayFilter;
import org.springframework.cloud.gateway.filter.factory.AbstractGatewayFilterFactory;
import org.springframework.stereotype.Service;
import reactor.core.publisher.Mono;

/**
 * 自定义路由级别GatewayFilter
 * 注意：
 * 1. 类名必须以GatewayFilterFactory结尾，前缀(GpDefine)作为过滤器在yaml中的引用名称
 * 2. 需继承AbstractGatewayFilterFactory，泛型指定配置类类型
 * 3. 通过@Service注解注册到Spring容器中
 */
@Service
public class GpDefineGatewayFilterFactory extends AbstractGatewayFilterFactory<GpDefineGatewayFilterFactory.GpConfig> {

    /**
     * 构造方法：必须调用父类构造器，传入配置类Class对象
     * 用于告诉父类当前过滤器使用哪个配置类解析yaml参数
     */
    public GpDefineGatewayFilterFactory() {
        super(GpConfig.class);
    }

    /**
     * 核心方法：实现过滤逻辑
     * @param config 配置类对象，包含从yaml中读取的参数
     * @return GatewayFilter 过滤器实例
     */
    @Override
    public GatewayFilter apply(GpConfig config) {
        // 返回一个GatewayFilter函数式接口实现
        return ((exchange, chain) -> {
            // 【前置过滤逻辑】：在请求转发到后端服务之前执行
            // exchange包含请求和响应对象，可获取/修改请求参数、头信息等
            System.out.println("GpDefineGatewayFilterFactory [Pre] Filter Request, config.getName() = " + config.getName());

            // 继续执行过滤器链，chain.filter(exchange)会将请求传递给下一个过滤器
            // then()方法中的逻辑会在后端服务响应后执行（后置处理）
            return chain.filter(exchange).then(Mono.fromRunnable(() -> {
                // 【后置过滤逻辑】：在后端服务返回响应后、响应给客户端之前执行
                System.out.println("GpDefineGatewayFilterFactory [Post] Response Filter");
            }));
        });
    }

    /**
     * 自定义配置类：用于接收yaml中配置的过滤器参数
     * 配置类的属性会与yaml中args下的参数自动绑定
     */
    public static class GpConfig {
        // 示例参数：name
        private String name;

        // 必须提供getter和setter方法，否则无法完成参数绑定
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }
    }
}