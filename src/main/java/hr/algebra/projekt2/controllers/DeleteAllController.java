package hr.algebra.projekt2.controllers;

import hr.algebra.projekt2.repositories.DeleteAllRepository;
import hr.algebra.projekt2.utils.AlertUtil;
import javafx.event.ActionEvent;

public class DeleteAllController {
    DeleteAllRepository deleteAllRepository = new DeleteAllRepository();

    public void handleDeleteAll() {
        try{
            deleteAllRepository.delete();
            AlertUtil.showMassage("Massage", "All deleted");
        }catch (RuntimeException e){
            System.out.println(e.getMessage());
            AlertUtil.showError("Error", "Database problem");
        }
    }
}
