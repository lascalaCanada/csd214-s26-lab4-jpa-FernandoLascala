package bookstore.jpa;

import bookstore.entities.FilamentEntity;
import bookstore.entities.NozzleEntity;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;
import java.util.List;

/**
 * Standalone testing application to verify JPA mappings and entity lifecycle
 * transactions for custom 3D Printing niche entities.
 */
public class JpaPrinterApp {
    public static void main(String[] args) {
        // 1. Start Hibernate (Loads persistence.xml)
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("bookstore-pu");
        EntityManager em = emf.createEntityManager();

        Long savedFilamentId = null;

        try {
            // ==========================================
            // 2. CREATE: Instantiate and persist entities
            // ==========================================
            em.getTransaction().begin();

            // Create a concrete FilamentEntity using full constructor pattern
            FilamentEntity filament = new FilamentEntity(
                    "TEST-FILAMENT-01",
                    "Standalone Test Filament",
                    29.99,
                    15,
                    "ELEGOO",
                    "PETG",
                    1000
            );

            // Create a concrete NozzleEntity
            NozzleEntity nozzle = new NozzleEntity(
                    "TEST-NOZZLE-01",
                    "Standalone Test Nozzle",
                    14.99,
                    5,
                    "E3D",
                    0.4,
                    "Brass"
            );

            em.persist(filament);
            em.persist(nozzle);

            em.getTransaction().commit();

            // Save the auto-generated primary key ID for subsequent lifecycle stages
            savedFilamentId = filament.getId();
            System.out.println(">>> CREATE: Successfully persisted niche items. Filament database ID: " + savedFilamentId);

            // ==========================================
            // 3. READ: Retrieve database records via JPQL
            // ==========================================
            System.out.println("\n>>> READ: Fetching all Filament records via JPQL...");
            List<FilamentEntity> filaments = em.createQuery(
                    "SELECT f FROM FilamentEntity f", FilamentEntity.class).getResultList();

            for (FilamentEntity f : filaments) {
                System.out.println("Found Filament: " + f.getTitle() + " | Material: " + f.getMaterialType());
            }

            // ==========================================
            // 4. UPDATE: Verify Hibernate's Dirty Checking
            // ==========================================
            if (savedFilamentId != null) {
                em.getTransaction().begin();

                // Retrieve the managed entity by its generated primary key ID
                FilamentEntity managedFilament = em.find(FilamentEntity.class, savedFilamentId);
                System.out.println("\n>>> UPDATE: Found persisted entity: " + managedFilament.getTitle());

                // Modify a unique attribute using a setter inside an active transaction
                System.out.println("Updating material type from " + managedFilament.getMaterialType() + " to Carbon Fiber...");
                managedFilament.setMaterialType("Carbon Fiber");

                // Committing the transaction automatically triggers Hibernate's Dirty Checking mechanism
                em.getTransaction().commit();
                System.out.println(">>> UPDATE: Transaction committed. Check SQL log for automatic UPDATE statement.");
            }

            // ==========================================
            // 5. DELETE: Retrieve the entity and remove it
            // ==========================================
            if (savedFilamentId != null) {
                em.getTransaction().begin();

                // Re-find the updated entity to ensure proper transaction persistence state
                FilamentEntity targetForDeletion = em.find(FilamentEntity.class, savedFilamentId);
                System.out.println("\n>>> DELETE: Removing entity from database: " + targetForDeletion.getTitle());

                // Execute removal
                em.remove(targetForDeletion);

                em.getTransaction().commit();
                System.out.println(">>> DELETE: Transaction committed. Entity successfully removed.");
            }

        } catch (Exception e) {
            // Handle Transaction Integrity constraints via catch block rollback strategy
            if (em.getTransaction().isActive()) {
                System.err.println(">>> ERROR: Transaction failed! Rolling back changes...");
                em.getTransaction().rollback();
            }
            e.printStackTrace();
        } finally {
            // Always clean up database connection resources securely
            em.close();
            emf.close();
            System.out.println("\n>>> Lifecycle execution loop tracking completely finished.");
        }
    }
}