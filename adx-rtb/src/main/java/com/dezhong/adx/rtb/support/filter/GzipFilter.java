package com.dezhong.adx.rtb.support.filter;

import lombok.extern.slf4j.Slf4j;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.zip.GZIPInputStream;

/**
 * GZIP处理Filter
 */
@WebFilter(filterName = "gzipFilter", urlPatterns = "/")
public class GzipFilter implements Filter {

    @Override
    public void destroy() {
    }

    @Override
    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
            throws IOException, ServletException {
        chain.doFilter(new HttpServletRequestWrapper((HttpServletRequest) request), response);
    }

    @Override
    public void init(FilterConfig arg0) throws ServletException {
    }
}

@Slf4j
class HttpServletRequestWrapper extends jakarta.servlet.http.HttpServletRequestWrapper {
    private final HttpServletRequest request;

    public HttpServletRequestWrapper(HttpServletRequest request) {
        super(request);
        this.request = request;
    }

    /**
     * 根据 request header 的 Content-Encoding 判断是否启用 gzip 解压数据流
     */
    @Override
    public ServletInputStream getInputStream() throws IOException {
        ServletInputStream stream = request.getInputStream();
        String contentEncoding = request.getHeader("Content-Encoding");
        if (null != contentEncoding && contentEncoding.contains("gzip")) {
            try (GZIPInputStream gzipInputStream = new GZIPInputStream(stream)) {
                ByteArrayOutputStream bout = new ByteArrayOutputStream();
                int len = -1;
                byte[] buffer = new byte[128];
                while ((len = gzipInputStream.read(buffer)) != -1) {
                    bout.write(buffer, 0, len);
                }
                ByteArrayInputStream bin = new ByteArrayInputStream(bout.toByteArray());
                return new ServletInputStream() {
                    @Override
                    public int read() {
                        return bin.read();
                    }

                    @Override
                    public boolean isFinished() {
                        return false;
                    }

                    @Override
                    public boolean isReady() {
                        return false;
                    }

                    @Override
                    public void setReadListener(ReadListener readListener) {
                    }
                };
            } catch (Exception e) {
                log.error("uncompress content fail", e);
            }
        }

        return stream;
    }
}
