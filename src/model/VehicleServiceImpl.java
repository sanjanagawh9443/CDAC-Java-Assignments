package model;

import java.util.List;


public class VehicleServiceImpl implements VehicleService {

    private VehicleDao vdao;

    public VehicleServiceImpl() {
        vdao = new VehicleDaoImpl();
    }

    @Override
    public List<Vehicle1> getAll() { // CHANGE THIS FROM Vehicle2 TO Vehicle1
        return vdao.findAll(); // This returns List<Vehicle1>, so it will now work!
    }
}
