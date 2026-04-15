

package model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import model.Vehicle1;

public class VehicleDaoImpl implements VehicleDao {
	
	static Map<Integer, Vehicle1> vmap;
	static {
		    vmap = new HashMap<>();
		    vmap.put(12, new Vehicle1(12, "Activa", 80000, "6G", LocalDate.of(2026, 4, 9)));
		    vmap.put(13, new Vehicle1(13, "Vespa", 180000, "vG", LocalDate.of(2026, 4, 9)));
		    vmap.put(15, new Vehicle1(15, "Jupyter", 98000, "jG", LocalDate.of(2026, 4, 9)));
		}

	@Override
	public List<Vehicle1> findAll() {
		List<Vehicle1> vlst = new ArrayList<Vehicle1>();
		for (Integer k : vmap.keySet()) {
			vlst.add(vmap.get(k));
		}
		// return (List<Vehicle>) vmap.values();
		return vlst;
	
	}
}
