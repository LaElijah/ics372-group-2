package edu.metrostate.oodi.brewandbyte.model;

import java.io.IOException;

public interface ShopHandlerStore {
    void save(ShopHandler shop) throws IOException;

    ShopHandler load() throws IOException;
}