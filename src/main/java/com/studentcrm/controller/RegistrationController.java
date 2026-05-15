package com.studentcrm.controller;


import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

import java.io.IOException;

import com.studentcrm.model.DBServiceImpl;

@WebServlet("/register")
public class RegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public RegistrationController() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
				
		RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
		rd.forward(request, response);
	
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		HttpSession session= request.getSession(false);
		try {
			
		 session.setMaxInactiveInterval(10);
		if(session.getAttribute("email")!=null) {
		
		String name= request.getParameter("name");
		String email= request.getParameter("email");
		String mob= request.getParameter("mob"); 
		
		DBServiceImpl service= new DBServiceImpl();
	    service.connectDB();
	    
		service.saveRegistration(name,email,mob);
		
		request.setAttribute("msg","record inserted");
		RequestDispatcher rd=request.getRequestDispatcher("/WEB-INF/views/registration.jsp");
		rd.forward(request, response);
		}
		else {
			RequestDispatcher rd=request.getRequestDispatcher("Login.jsp");
			rd.forward(request, response);
	     }
	}catch(Exception e) {
		e.printStackTrace();
		RequestDispatcher rd=request.getRequestDispatcher("Login.jsp");
		rd.forward(request, response);
	}
   }
}


