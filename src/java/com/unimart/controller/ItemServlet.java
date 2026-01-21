package com.unimart.controller;

import com.unimart.dao.ItemDAO;
import com.unimart.model.Item;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.StandardCopyOption;
import javax.servlet.ServletException;
import javax.servlet.annotation.MultipartConfig;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.servlet.http.Part;

@WebServlet(name = "ItemServlet", urlPatterns = {"/item"})
@MultipartConfig(fileSizeThreshold = 1024 * 1024 * 2, // 2MB
                 maxFileSize = 1024 * 1024 * 10,      // 10MB
                 maxRequestSize = 1024 * 1024 * 50)   // 50MB
public class ItemServlet extends HttpServlet {

    private ItemDAO itemDAO;

    @Override
    public void init() {
        itemDAO = new ItemDAO();
    }

    // Handle Deletes (GET)
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        String idStr = request.getParameter("id");
        
        HttpSession session = request.getSession();
        String sellerName = (String) session.getAttribute("user_name");

        if (sellerName == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if ("delete".equals(action) && idStr != null) {
            int id = Integer.parseInt(idStr);
            itemDAO.deleteItem(id, sellerName);
            response.sendRedirect("mylistings.jsp");
        }
    }

    // Handle Add/Edit (POST)
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        
        String action = request.getParameter("action");
        
        if ("add".equals(action)) {
            handleAddItem(request, response);
        } else if ("update".equals(action)) {
            handleUpdateItem(request, response);
        }
    }

    private void handleAddItem(HttpServletRequest request, HttpServletResponse response) throws IOException, ServletException {
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        String category = request.getParameter("category");
        String condition = request.getParameter("condition");
        String seller = (String) request.getSession().getAttribute("user_name");

        String imagePath = "null";
        Part filePart = request.getPart("image");
        if (filePart != null && filePart.getSize() > 0) {
            String fileName = System.currentTimeMillis() + "_" + filePart.getSubmittedFileName();
            String uploadPath = getServletContext().getRealPath("") + File.separator + "assets" + File.separator + "images";
            
            // check directory exists
            File uploadDir = new File(uploadPath);
            if (!uploadDir.exists()) uploadDir.mkdirs();
            
            // save file
            Files.copy(filePart.getInputStream(), new File(uploadPath + File.separator + fileName).toPath(), StandardCopyOption.REPLACE_EXISTING);
            imagePath = "assets/images/" + fileName;
        }

        // save to db
        Item item = new Item();
        item.setName(name);
        item.setPrice(price);
        item.setCategory(category);
        item.setCondition(condition);
        item.setSeller(seller);
        item.setImageUrl(imagePath);
        
        itemDAO.addItem(item);
        response.sendRedirect("index.jsp");
    }

    private void handleUpdateItem(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        String name = request.getParameter("name");
        double price = Double.parseDouble(request.getParameter("price"));
        String category = request.getParameter("category");
        String condition = request.getParameter("condition");
        String seller = (String) request.getSession().getAttribute("user_name");

        Item item = new Item();
        item.setId(id);
        item.setName(name);
        item.setPrice(price);
        item.setCategory(category);
        item.setCondition(condition);
        item.setSeller(seller);

        itemDAO.updateItem(item);
        response.sendRedirect("mylistings.jsp");
    }
}