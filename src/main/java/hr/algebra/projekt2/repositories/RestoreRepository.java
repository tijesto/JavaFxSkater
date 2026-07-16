package hr.algebra.projekt2.repositories;

import hr.algebra.projekt2.moduls.*;

public class RestoreRepository {
    BrandRepository brandRepository = new BrandRepository();
    CompetitionRepository competitionRepository = new CompetitionRepository();
    SkateParkRepository skateParkRepository = new SkateParkRepository();
    TrickRepository trickRepository = new TrickRepository();
    SkaterRepository skaterRepository = new SkaterRepository();
    RunRepository runRepository = new RunRepository();
    UserRepository userRepository = new UserRepository();

    public void restoreAllData(Backup backup){
        addBrands(backup);
        addCompetitions(backup);
        addSkateParks(backup);
        addTricks(backup);
        addUsers(backup);
        addSkater(backup);
        addRuns(backup);
    }

    private void addSkater(Backup backup) {
        for(Skater skater : backup.getSkaters()){
            skaterRepository.addSkaterComplete(skater);
        }
    }

    private void addRuns(Backup backup) {
        for(Run run : backup.getRuns()){
            runRepository.add(run);
        }
    }

    private void addUsers(Backup backup) {
        for(User user : backup.getUsers()){
            userRepository.addUser(user);
        }
    }

    private void addTricks(Backup backup) {
        for(Trick trick: backup.getTricks()){
            trickRepository.add(trick);
        }
    }

    private void addSkateParks(Backup backup) {
        for(SkatePark skatePark : backup.getSkateparks()){
            skateParkRepository.add(skatePark);
        }
    }

    private void addCompetitions(Backup backup) {
        for(Competition competition : backup.getCompetitions()){
            competitionRepository.add(competition);
        }
    }

    private void addBrands(Backup backup) {
        for(Brand brand : backup.getBrands()){
            brandRepository.add(brand);
        }
    }


}
