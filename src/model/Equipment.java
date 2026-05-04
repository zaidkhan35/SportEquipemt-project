package model;

public class Equipment 
{
    private String equipmentId;
    private String name;
    private String category;   // cricket, football, basketball
    private int quantity;
    private int availableQty;
    private String condition;  // NEW, GOOD, FAIR, DAMAGED, RETIRED
    private String status;     // AVAILABLE, BORROWED, MAINTENANCE, RETIRED
    private String qrCode;
    private double finePerDay;

    public Equipment(String equipmentId, String name, String category,
                     int quantity, String condition) {
        this.equipmentId  = equipmentId;
        this.name         = name;
        this.category     = category;
        this.quantity     = quantity;
        this.availableQty = quantity;
        this.condition    = condition;
        this.status       = "AVAILABLE";
        this.finePerDay   = 50.0; // default fine per day in PKR
    }

    public void updateCondition(String condition) { this.condition = condition; }

    
    public String getEquipmentId()  { return equipmentId; }
    public String getName()         { return name; }
    public String getCategory()     { return category; }
    public int getQuantity()        { return quantity; }
    public int getAvailableQty()    { return availableQty; }
    public String getCondition()    { return condition; }
    public String getStatus()       { return status; }
    public String getQrCode()       { return qrCode; }
    public double getFinePerDay()   { return finePerDay; }

    // Setters
    public void setName(String n)          { this.name = n; }
    public void setCategory(String c)      { this.category = c; }
    public void setQuantity(int q)         { this.quantity = q; }
    public void setAvailableQty(int q)     { this.availableQty = q; }
    public void setCondition(String c)     { this.condition = c; }
    public void setStatus(String s)        { this.status = s; }
    public void setQrCode(String q)        { this.qrCode = q; }
    public void setFinePerDay(double f)    { this.finePerDay = f; }

    @Override
    public String toString() {
        return name + " [" + category + "] - Qty: " + availableQty + " - " + condition;
    }
}
