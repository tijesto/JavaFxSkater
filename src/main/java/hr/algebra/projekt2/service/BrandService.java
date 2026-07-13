package hr.algebra.projekt2.service;

import hr.algebra.projekt2.moduls.Brand;
import hr.algebra.projekt2.task.LoadBrandTask;
import javafx.concurrent.Service;
import javafx.concurrent.Task;

import java.util.List;

public class BrandService extends Service<List<Brand>> {

    @Override
    protected Task<List<Brand>> createTask(){
        return new LoadBrandTask();
    }
}
