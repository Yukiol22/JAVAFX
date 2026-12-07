package Task_8_2_2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;


class ShoppingCartTest {
    private ShoppingCart cart;

    @BeforeEach
    void setUp() {
        cart = new ShoppingCart();
    }

    @Test
    void addItem() {
        cart.addItem("Apple", 1.0);
        cart.addItem("Banana", 0.5);
        assertEquals(2, cart.getItemCount());
    }

    @Test
    void removeItem() {
        cart.addItem("Apple", 1.0);
        cart.addItem("Banana", 0.5);
        cart.removeItem("Apple");
        assertEquals(1, cart.getItemCount());
    }

    @Test
    void removeItemNotInCart() {
        cart.addItem("Apple", 1.0);
        cart.removeItem("Kiwi");
        assertEquals(1, cart.getItemCount());
    }

    @Test
    void calculateTotal() {
        cart.addItem("Apple", 1.0);
        cart.addItem("Banana", 0.5);
        cart.addItem("Orange", 0.75);
        assertEquals(2.25, cart.calculateTotal(), 0.01);
    }

    @Test
    void emptyCartTotalIsZero() {
        assertEquals(0.0, cart.calculateTotal(), 0.01);
    }
}