package hr.algebra.projekt2.task;

import hr.algebra.projekt2.moduls.Brand;
import hr.algebra.projekt2.repositories.BrandRepository;
import hr.algebra.projekt2.utils.HttpUtil;
import hr.algebra.projekt2.utils.JsonParserUtil;
import javafx.concurrent.Task;

import java.util.List;

public class LoadBrandTask extends Task<List<Brand>> {
    private static final String URL = "http://localhost:5206/api/Brand";

    @Override
    protected List<Brand> call() throws Exception {
        String brandJson = HttpUtil.fechJson(URL);

        List<Brand> brands = JsonParserUtil.parseJson(brandJson);

        BrandRepository brandRepository = new BrandRepository();

        for(Brand brand : brands){
            brandRepository.add(brand);
        }

        return brands;
    }
}
