package company_project;

import java.util.*;

public class disk {
    private int id, price, year;
    private String name,category;
    private boolean is_used;
    
    public void setId(int nID) {
        id = nID;
    }
    public int getId() {
        return id;
    }
    
    public void setPrice(int nPrice) {
        price = nPrice;
    }
    public int getPrice() {
        return price;
    }
    
    public void setYear(int nYear) {
        year = nYear;
    }
    public int getYear() {
        return year;
    }
    
    public void setName(String nName) {
        name = nName;
    }
    public String getName() {
        return name;
    }
    
    public void setCategory(String nCategory) {
        category = nCategory;
    }
    public String getCategory() {
        return category;
    }
    
    public void setUsedState(boolean nState) {
        is_used = nState;
    }
    public boolean getUsedState() {
        return is_used;
    }
}