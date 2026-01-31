package test;

import entities.Cours;
import entities.Apprenant;
import entities.Progression;
import service.CoursService;
import service.ApprenantService;
import service.ProgressionService;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        // Test Services
        CoursService coursService = new CoursService();
        ApprenantService apprenantService = new ApprenantService();
        ProgressionService progressionService = new ProgressionService();
        
        // Test 1: Find all courses
        System.out.println("=== Tous les cours ===");
        List<Cours> coursList = coursService.findAll();
        for (Cours c : coursList) {
            System.out.println(c);
        }
        
        // Test 2: Find all apprenants
        System.out.println("\n=== Tous les apprenants ===");
        List<Apprenant> apprenants = apprenantService.findAll();
        for (Apprenant a : apprenants) {
            System.out.println(a);
        }
        
        // Test 3: Find all progressions
        System.out.println("\n=== Toutes les progressions ===");
        List<Progression> progressions = progressionService.findAll();
        for (Progression p : progressions) {
            System.out.println(p);
        }
        
        // Test 4: Find courses by category
        System.out.println("\n=== Cours de la catégorie 'Informatique' ===");
        List<Cours> coursInformatique = coursService.findByCategorie("Informatique");
        for (Cours c : coursInformatique) {
            System.out.println(c);
        }
        
        // Test 5: Get average score by course
        System.out.println("\n=== Moyenne des scores par cours ===");
        for (Cours c : coursList) {
            double moyenne = progressionService.getMoyenneScoreByCours(c.getId());
            System.out.println(c.getTitre() + ": " + String.format("%.2f", moyenne));
        }
    }
}