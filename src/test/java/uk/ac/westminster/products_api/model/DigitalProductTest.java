package uk.ac.westminster.products_api.model;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class DigitalProductTest {

    @Test
    void getDownloadUrl() {
    }

    @Test
    void shouldUpdatePriceWhenValid(){
        DigitalProduct eBook = new DigitalProduct(1L, "eBook", 9.99, "/e-book", 4.3);
        eBook.setPrice(100);
        assertEquals(100, eBook.getPrice(), 0.01);
    }

    @Test
    void shouldRejectNegativePrice(){
        DigitalProduct eBook = new DigitalProduct(1L, "eBook", -0.1, "/ebook", 3.4);
        assertThrows(IllegalArgumentException.class, () -> eBook.setPrice(-0.1));
    }
}