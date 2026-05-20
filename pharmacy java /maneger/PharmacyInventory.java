package maneger;

import Entity.Medicine;


public class PharmacyInventory implements IPharmacyOperations {

    private Medicine[] medicines = new Medicine[1000];

    public Medicine[] getAllMedicines() {
        return medicines;
    }


  
    public void addMedicine(Medicine m) {
        for (int i = 0; i < medicines.length; i++) {
            if (medicines[i] == null) {
                medicines[i] = m;
                return;
            }
        }
        System.out.println("No space");
    }


    
    public void updateMedicine(Medicine m) {
        for (int i = 0; i < medicines.length; i++) {
            if (medicines[i] != null && medicines[i].getId().equals(m.getId())) {
                medicines[i] = m;
                System.out.println("Updated");
                return;
            }
        }
        System.out.println("Not found");
    }


  
    public void removeMedicine(String id) {
        for (int i = 0; i < medicines.length; i++) {
            if (medicines[i] != null && medicines[i].getId().equals(id)) {
                medicines[i] = null;
                System.out.println("Removed");
                return;
            }
        }
        System.out.println("Not found");
    }

  
    
    public void showAllMedicines() {
        for (int i = 0; i < medicines.length; i++) {
            if (medicines[i] != null) {
                medicines[i]. displayDetails();
            }
        }
    }

    public void clearAll() {
        for (int i = 0; i < medicines.length; i++) {
            medicines[i] = null;
        }
    }


    

}