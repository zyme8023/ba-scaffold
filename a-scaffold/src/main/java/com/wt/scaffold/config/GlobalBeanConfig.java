package com.wt.scaffold.config;

import com.alicp.jetcache.Cache;
import com.alicp.jetcache.CacheManager;
import com.alicp.jetcache.anno.CacheType;
import com.alicp.jetcache.template.QuickConfig;
import com.wt.scaffold.domain.vo.UserVO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.support.ReloadableResourceBundleMessageSource;

import java.time.Duration;

@Configuration
public class GlobalBeanConfig {

    /**
     * 系统国际化文件配置
     * @return MessageSource
     */
    @Bean(name = "messageSource")
    public MessageSource messageSource() {
        ReloadableResourceBundleMessageSource messageSource = new ReloadableResourceBundleMessageSource();
        // msg 是文件前缀
        messageSource.setBasename("classpath:i18n/msg");
        messageSource.setDefaultEncoding("UTF-8");
        return messageSource;
    }

    @Bean
    public Cache<Long, UserVO> userCache(@Autowired CacheManager cacheManager){
        // name用于统计信息展示名字
        QuickConfig qc = QuickConfig.newBuilder("user:object:")
                // 不过期就不设置
//                .expire(Duration.ofSeconds(0))
                .keyConvertor(Object::toString)
                .cacheType(CacheType.LOCAL) // 创建一个两级缓存
                // 本地缓存元素个数限制，只对CacheType.LOCAL和CacheType.BOTH有效
                .localLimit(1000)
                // 两级缓存的情况下，缓存更新时发消息让其它JVM实例中的缓存失效，需要配置broadcastChannel才生效。
//                .syncLocal(true)
                .build();
        return cacheManager.getOrCreateCache(qc);
    }

}
