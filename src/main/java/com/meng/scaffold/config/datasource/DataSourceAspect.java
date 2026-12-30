package com.meng.scaffold.config.datasource;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.aspectj.lang.reflect.MethodSignature;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.Ordered;
import org.springframework.stereotype.Component;

import java.lang.reflect.Method;

/**
 * @description: 数据源AOP切面处理
 * @author: MengW9
 * @create: 2019-11-28 10:33
 **/
@Aspect
@Component
public class DataSourceAspect implements Ordered {

    protected Logger logger = LoggerFactory.getLogger(getClass());

    /**
     * 切点: 所有配置 DataSource 注解的方法
     */
    @Pointcut("@annotation(com.meng.scaffold.config.datasource.DataSource)")
    public void dataSourcePointCut() {
    }

    @Around("dataSourcePointCut()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        MethodSignature signature = (MethodSignature) point.getSignature();
        Method method = signature.getMethod();
        DataSource ds = method.getAnnotation(DataSource.class);
        if (ds == null) {
            return point.proceed();
        }
        // Why: 记录并恢复外层数据源上下文，避免嵌套调用 @DataSource 方法时提前 clear 导致外层切库失效
        String previous = DynamicDataSource.getDataSource();
        DynamicDataSource.setDataSource(ds.value());
        logger.debug("set datasource is {}", ds.value());
        try {
            return point.proceed();
        } finally {
            if (previous == null) {
                DynamicDataSource.clearDataSource();
            } else {
                DynamicDataSource.setDataSource(previous);
            }
            logger.debug("restore datasource to {}", previous);
        }
    }

    @Override
    public int getOrder() {
        return 1;
    }
}
