package com.studentcrm.controller;



import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;

import com.studentcrm.model.DBServiceImpl;


@WebServlet("/updateReg")
public class UpdateRegistrationController extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    
    public UpdateRegistrationController() {
        super();
        
    }

	
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		 String email= request.getParameter("email");
         String mob= request.getParameter("mob");
         
         request.setAttribute("email", email);
         request.setAttribute("mob", mob);
         
         RequestDispatcher rd= request.getRequestDispatcher("/WEB-INF/views/update_registration.jsp");
         rd.forward(request, response);
         
 		
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) 
			throws ServletException, IOException {
		String email= request.getParameter("email");
        String mob= request.getParameter("mob");
        
        DBServiceImpl service= new DBServiceImpl();
        service.connectDB();
        service.updateRegistration(email,mob);
        
        
        request.setAttribute("email", "");
        request.setAttribute("mob", "");
        request.setAttribute("msg","Mobile number is updated");
        
        RequestDispatcher rd= request.getRequestDispatcher("/WEB-INF/views/update_registration.jsp");
        rd.forward(request, response);
		
			
		
	
	}

}
