package com.green.demo.jwt;

import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

public class LoginFilter extends UsernamePasswordAuthenticationFilter{
	
	private AuthenticationManager authenticationManger;
	public LoginFilter(AuthenticationManager authenticationManger) {
		this.authenticationManger = authenticationManger;
	}
	@Override
	public Authentication attemptAuthentication(
			HttpServletRequest request, HttpServletResponse response)
	        throws AuthenticationException{
		String username = obtainUsername(request);
		String password = obtainPassword(request);
		
		// 스프링 시큐리티에서 username과 password를 검증하기 위해서는 token에 담아야 한다
		UsernamePasswordAuthenticationToken authToken =
				new UsernamePasswordAuthenticationToken(username, password);
		
		//token에 담은 검증을 위한
		return authenticationManger.authenticate(authToken);
	}
	// 로그인 성공시 실행하는 메소드
	@Override
	protected void successfulAuthentication(HttpServletRequest request, HttpServletResponse resonse
			Authentication authResult) throws IOexception, ServletException {
		
	}
    //
	
}
