package com.omni.scaffolding.infra.web;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.omni.scaffolding.common.api.ErrorCode;
import com.omni.scaffolding.common.exception.BusinessException;
import com.omni.scaffolding.common.web.RepeatSubmit;
import com.omni.scaffolding.infra.redis.RedisService;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.reflect.MethodSignature;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.test.util.ReflectionTestUtils;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import java.lang.reflect.Method;
import java.time.Duration;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.never;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

/**
 * {@link RepeatSubmitAspect} 单元测试。
 */
@ExtendWith(MockitoExtension.class)
class RepeatSubmitAspectTest {

    @Mock
    private RedisService redisService;

    @Mock
    private ProceedingJoinPoint pjp;

    private RepeatSubmitAspect aspect;

    @BeforeEach
    void setUp() {
        aspect = new RepeatSubmitAspect(redisService, new ObjectMapper());
        ReflectionTestUtils.setField(aspect, "enabled", true);
        ReflectionTestUtils.setField(aspect, "defaultIntervalMillis", 5000);
        MockHttpServletRequest request = new MockHttpServletRequest("POST", "/api/system/posts");
        RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
    }

    @AfterEach
    void tearDown() {
        RequestContextHolder.resetRequestAttributes();
    }

    @Test
    void allowsFirstSubmitAndBlocksSecond() throws Throwable {
        Method method = Sample.class.getDeclaredMethod("create", String.class);
        MethodSignature signature = org.mockito.Mockito.mock(MethodSignature.class);
        when(signature.getMethod()).thenReturn(method);
        when(signature.getParameterNames()).thenReturn(new String[]{"name"});
        when(pjp.getSignature()).thenReturn(signature);
        when(pjp.getArgs()).thenReturn(new Object[]{"demo"});
        when(redisService.setIfAbsent(anyString(), eq("1"), any(Duration.class))).thenReturn(true, false);
        when(pjp.proceed()).thenReturn("ok");

        assertEquals("ok", aspect.around(pjp));

        BusinessException ex = assertThrows(BusinessException.class, () -> aspect.around(pjp));
        assertEquals(ErrorCode.CONFLICT, ex.getErrorCode());
        verify(pjp).proceed();
    }

    @Test
    void releasesTokenWhenBusinessFails() throws Throwable {
        Method method = Sample.class.getDeclaredMethod("create", String.class);
        MethodSignature signature = org.mockito.Mockito.mock(MethodSignature.class);
        when(signature.getMethod()).thenReturn(method);
        when(signature.getParameterNames()).thenReturn(new String[]{"name"});
        when(pjp.getSignature()).thenReturn(signature);
        when(pjp.getArgs()).thenReturn(new Object[]{"demo"});
        when(redisService.setIfAbsent(anyString(), eq("1"), any(Duration.class))).thenReturn(true);
        when(pjp.proceed()).thenThrow(new BusinessException(ErrorCode.BAD_REQUEST, "参数错误"));

        assertThrows(BusinessException.class, () -> aspect.around(pjp));
        verify(redisService).delete(anyString());
    }

    @Test
    void skipsWhenDisabled() throws Throwable {
        ReflectionTestUtils.setField(aspect, "enabled", false);
        when(pjp.proceed()).thenReturn("ok");
        assertEquals("ok", aspect.around(pjp));
        verify(redisService, never()).setIfAbsent(anyString(), anyString(), any(Duration.class));
    }

    static class Sample {
        @RepeatSubmit
        public String create(String name) {
            return name;
        }
    }
}
