package com.sprk.job_portal.filter;

import com.sprk.job_portal.config.CustomeUserDetails;
import com.sprk.job_portal.service.impl.CustomeUserDetailServie;
import com.sprk.job_portal.service.impl.JwtService;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
@RequiredArgsConstructor
public class JwtFilter extends OncePerRequestFilter {
    @Autowired
    private JwtService jwtService;
    @Autowired
    private CustomeUserDetailServie customeUserDetails;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {

        String path=request.getRequestURI();
        if (path.equals("/api/v1/login")||path.equals("/api/v1/register")||path.equals("/api/v1/user/view/**")||path.equals("/api/v1/user/download/**")){
            filterChain.doFilter(request,response);
            return;
        }

        String token=null;
        String username=null;
        String email=null;
        String authheader=request.getHeader("Authorization");
        if (authheader!=null&&authheader.startsWith("Bearer ")){
            token=authheader.substring(7);
            email=jwtService.extractUserName(token);
            String role=jwtService.extractRole(token);
        }
        if (authheader!=null&& SecurityContextHolder.getContext().getAuthentication()==null){
            UserDetails userDetails=customeUserDetails.loadUserByUsername(email);

            if (jwtService.validateToken(token,userDetails)){
                UsernamePasswordAuthenticationToken authenticationToken=new UsernamePasswordAuthenticationToken(userDetails,null,userDetails.getAuthorities());
                authenticationToken.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));
                SecurityContextHolder.getContext().setAuthentication(authenticationToken);
            }
        }

        filterChain.doFilter(request,response);
    }
}
