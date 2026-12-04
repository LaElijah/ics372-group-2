package edu.metrostate.oodi.brewandbyte.model;

import java.io.IOException;

public interface ShopStore {
    void save(ShopHandler shop) throws IOException;

    ShopHandler load() throws IOException;
}