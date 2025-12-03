package org.qerrorbay.backend.util;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.http.HttpStatus;


import java.io.IOException;

@Slf4j
@Component
@WebFilter(urlPatterns = "/*") // 拦截所有请求
public class ControllerFilter implements Filter {


    //初始化方法, web服务器启动, 创建Filter实例时调用, 只调用一次
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {
        log.info("Filter拦截器已经打开");
    }

    //拦截到请求时,调用该方法,可以调用多次
    // ServletRequest 父接口，封装了“请求”的共性方法
    // ServletResponse 父接口，封装了“响应”的共性方法
    // FilterChain 拦截器链，调用链，调用下一个拦截器或者Servlet。不用会死在过滤器里面
    @Override
    public void doFilter(ServletRequest req, ServletResponse resp, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest request = (HttpServletRequest) req; // 转换为HttpServletRequest，
        HttpServletResponse response = (HttpServletResponse) resp;

        // 需要使用 HttpServletRequest 才能调用这些方法

        //1. 获取请求url。
        String url = request.getRequestURL().toString();

        // 处理 OPTIONS 预检请求
        if ("OPTIONS".equals(request.getMethod())) {
            log.info("OPTIONS预检请求, 直接放行");
            chain.doFilter(request, response);
            return;
        }


        //2. 判断请求url中是否包含login，如果包含，说明是登录操作，放行。
        if(url.contains("login")){ //登录请求
            log.info("登录请求 , 直接放行");
            chain.doFilter(request, response); // 放行这一个请求
            return;
        }

        //3. 获取请求头中的令牌（token）。
        String jwt = request.getHeader("Authorization");
        log.info("获取到jwt令牌: {}", jwt);

        //4. 判断令牌是否存在，如果不存在，返回错误结果（未登录）。
    if(!StringUtils.hasLength(jwt)){ //jwt为空
    log.info("获取到jwt令牌为空, 返回错误结果");
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    return;
}
    //5. 解析令牌，如果解析失败，返回错误结果（未登录）。

    try {
    JwtUtils.parseJWT(jwt);
    }
    catch (Exception e) {
    e.printStackTrace();
    log.info("解析令牌失败, 返回错误结果");
    response.setStatus(HttpServletResponse.SC_UNAUTHORIZED);
    return;
    }

        //6. 放行。
        log.info("令牌合法, 放行");
        chain.doFilter(request , response);
    }
    //销毁方法, web服务器关闭时调用, 只调用一次
    public void destroy() {
        System.out.println("destroy ... ");
    }

}
