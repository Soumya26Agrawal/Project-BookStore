package com.soumyaragrawal.bookstore.config;

import com.soumyaragrawal.bookstore.entity.User;
import com.soumyaragrawal.bookstore.repository.UserRepo;
import com.soumyaragrawal.bookstore.util.AuthUtil;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class JwtAuthFilter extends OncePerRequestFilter {

    @Autowired
    private AuthUtil authUtil;
    @Autowired
    private UserRepo userRepo;
    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String requestTokenHeader=request.getHeader("Authorization");
        if(requestTokenHeader==null || !requestTokenHeader.startsWith("Bearer")){
            filterChain.doFilter(request,response);
            return;
        }
        String token=requestTokenHeader.split(" ")[1];
        String username=authUtil.getUsernameFromToken(token);
        if(username!=null && SecurityContextHolder.getContext().getAuthentication()==null){
            User user=userRepo.findByUsername(username).orElse(null);
            UsernamePasswordAuthenticationToken userPasstoken=new UsernamePasswordAuthenticationToken(user,null,user.getAuthorities());
            // principal, credentials, authorities
            SecurityContextHolder.getContext().setAuthentication(userPasstoken);
        }
        filterChain.doFilter(request,response);
    }
}

//import org.springframework.security.core.context.SecurityContextHolder;
//        import org.springframework.security.core.Authentication;
//
//        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
//        if (authentication != null) {
//        Object principal = authentication.getPrincipal();  // your User object
//        Object credentials = authentication.getCredentials(); // usually password or null
//        Collection<?> authorities = authentication.getAuthorities();
//
//        System.out.println("User: " + principal);
//        System.out.println("Authorities: " + authorities);
//        }

//import org.springframework.security.core.annotation.AuthenticationPrincipal;
//
//@GetMapping("/profile")
//public ResponseEntity<User> getProfile(@AuthenticationPrincipal User user) {
//        return ResponseEntity.ok(user);
//        }

//    User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
