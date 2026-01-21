package com.unimart.model;

import java.io.Serializable;

public class Item implements Serializable {
    private int id;
    private String name;
    private double price;
    private String category;
    private String condition;
    private String seller;
    private String imageUrl;
    private String status;

    public Item() {}

    // Getters and Setters
    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }
    
    public String getName() { 
        return name; 
    }
    public void setName(String name) { 
        this.name = name; 
    }
    
    public double getPrice() { 
        return price; 
    }
    public void setPrice(double price) { 
        this.price = price; 
    }
    
    public String getCategory() { 
        return category; 
    }
    public void setCategory(String category) { 
        this.category = category; 
    }
    
    public String getCondition() { 
        return condition; 
    }
    public void setCondition(String condition) { 
        this.condition = condition; 
    }
    
    public String getSeller() { 
        return seller; 
    }
    public void setSeller(String seller) { 
        this.seller = seller; 
    }
    
    public String getImageUrl() { 
        return imageUrl; 
    }
    public void setImageUrl(String imageUrl) { 
        this.imageUrl = imageUrl; 
    }
    
    public String getStatus() { 
        return status; 
    }
    public void setStatus(String status) { 
        this.status = status; 
    }
}