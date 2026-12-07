
package in.co.rays.proj4.controller;

import java.io.IOException;

import in.co.rays.proj4.util.ServletUtility;
import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.FilterConfig;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.annotation.WebFilter;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

// FrontController design pattern is used to prevent/stop any user to access application without login

@WebFilter("/ctl/*")
public class FrontCtl implements Filter {

	@Override
	public void init(FilterConfig filterConfig) throws ServletException {

	}

	//request	Incoming client request
	//response	Server response
	//chain	    Passes the request to the next filter or controller
	
	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain)
			throws IOException, ServletException {
         
		//Typecasting request : Because getSession() is available in HttpServletRequest, not in the generic ServletRequest interface.
		HttpServletRequest req = (HttpServletRequest) request;
		
		//Typecasting response : Converts generic ServletResponse into HttpServletResponse.
		HttpServletResponse res = (HttpServletResponse) response;

		HttpSession session = req.getSession();

		if (session.getAttribute("user") == null) {
			ServletUtility.setErrorMessage("session has been expired please re-login", req);
			ServletUtility.forward(ORSView.LOGIN_VIEW, req, res);
			return;
		}
		chain.doFilter(request, response); // call next config filter/controller in the chain
		                                   // This line executes when the user is logged in.
	}

	@Override
	public void destroy() {

	}
}