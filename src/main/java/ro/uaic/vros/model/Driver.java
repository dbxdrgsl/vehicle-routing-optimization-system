package ro.uaic.vros.model;

import jakarta.persistence.*;

@Entity
@Table(name = "drivers")
public class Driver extends ContactPerson {
    @OneToOne(mappedBy = "driver", fetch = FetchType.LAZY)
    private Vehicle vehicle;

    protected Driver() {}
    public Driver(String name, String email, String phone) {
        super(name, email, phone);
    }
    public Vehicle getVehicle() { return vehicle; }
}
