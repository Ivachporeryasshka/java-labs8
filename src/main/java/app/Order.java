package app;

public record Order(int id, String shoeType, int quantity) {
    @Override
    public String toString() {
        return "Order{id=" + id + ", shoe='" + shoeType + "', qty=" + quantity + "}";
    }
}