package pl.wsb.seansownik.rental.dto;

import jakarta.validation.constraints.NotNull;
import pl.wsb.seansownik.rental.entity.RentalStatus;

public class UpdateRentalStatusRequestDTO {

    @NotNull
    private RentalStatus status;

    public RentalStatus getStatus() {
        return status;
    }

    public void setStatus(RentalStatus status) {
        this.status = status;
    }
}
