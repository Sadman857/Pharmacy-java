package maneger;

import Entity.Medicine;

public interface IPharmacyOperations {

    public abstract void addMedicine(Medicine m);

    public abstract void updateMedicine(Medicine m);

    public abstract void removeMedicine(String id);

    public abstract void showAllMedicines();



}