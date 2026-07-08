package models;

public class LabSupply {

    private String code;
    private String manager;
    private int stock;

    public LabSupply(String code, String manager, int stock) {
        this.code = code;
        this.manager = manager;
        this.stock = stock;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getManager() {
        return manager;
    }

    public void setManager(String manager) {
        this.manager = manager;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    @Override
    public String toString() {
        return "LabSupply [" + code + ", " + manager + ", " + stock + "]";
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((code == null) ? 0 : code.hashCode());
        result = prime * result + stock;
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;

        LabSupply other = (LabSupply) obj;

        if (code == null) {
            if (other.code != null)
                return false;
        } else if (!code.equalsIgnoreCase(other.code))
            return false;

        if (stock != other.stock)
            return false;

        return true;
    }
}