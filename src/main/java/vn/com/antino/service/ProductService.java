package vn.com.antino.service;

import vn.com.antino.model.ProductionModel;

import java.util.List;

public interface ProductService {

    public List<ProductionModel> getProduction();

    ProductionModel findById(int id);
}
