package com.example.readus.global.filter;

import java.io.IOException;
import java.util.Arrays;

import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import com.example.readus.auth.dto.AuthUser;
import com.example.readus.auth.exception.InvalidJwtException;
import com.example.readus.auth.util.JwtToken;
import com.example.readus.auth.util.JwtUtil;
import com.example.readus.domain.user.enums.UserRole;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.MalformedJwtException;
import io.jsonwebtoken.UnsupportedJwtException;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Slf4j
@Component
@RequiredArgsConstructor
public class JwtAuthFilter extends OncePerRequestFilter {

	private final JwtUtil jwtUtil;

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response,
		FilterChain filterChain) throws
		ServletException,
		IOException {
		String authorizationHeader = request.getHeader("Authorization");

		if (authorizationHeader != null && authorizationHeader.startsWith("Bearer ")) {
			String access = jwtUtil.substringToken(authorizationHeader);

			String refresh = Arrays.stream(request.getCookies())
				.filter(cookie -> cookie.getName().equals("refresh"))
				.findFirst()
				.map(Cookie::getValue)
				.orElseThrow(InvalidJwtException::new);

			try {
				Claims claims = jwtUtil.extractClaims(access);

				if (claims == null) {
					throw new InvalidJwtException();
				}

				if (SecurityContextHolder.getContext().getAuthentication() == null) {
					setAuthentication(claims);
				}

				// jwt 토큰 만료 검증
				expiredJwtToken(access, response);

				// TODO: 하위 InvalidJwtException 처리한 예외클래스 모두 수정
			} catch (SecurityException | MalformedJwtException e) {
				log.error("유효하지 않는 JWT 서명 입니다.", e);
				throw new InvalidJwtException();
			} catch (UnsupportedJwtException e) {
				log.error("지원되지 않는 JWT 토큰 입니다.", e);
				throw new InvalidJwtException();
			} catch (ExpiredJwtException e) {
				log.error("JWT 토큰 시간이 만료 되었습니다.", e);
				throw new InvalidJwtException();
			} catch (Exception e) {
				log.error("Internal server error", e);
				response.sendError(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			}
		}
		filterChain.doFilter(request, response);
	}

	private void setAuthentication(Claims claims) {
		Long userId = Long.valueOf(claims.getSubject());
		String email = claims.get("email", String.class);
		String username = claims.get("username", String.class);
		UserRole userRole = UserRole.of(claims.get("userRole", String.class));

		AuthUser authUser = new AuthUser(userId, email, userRole, username);
		JwtToken authenticationToken = new JwtToken(authUser);
		SecurityContextHolder.getContext().setAuthentication(authenticationToken);
	}

	private void expiredJwtToken(String accessToken,	HttpServletResponse response) {
		boolean isAccessTokenExpired = jwtUtil.isTokenExpired(accessToken);

		// access token & refresh token 만료
		if (isAccessTokenExpired) {
			throw new InvalidJwtException();
		}
	}
}

