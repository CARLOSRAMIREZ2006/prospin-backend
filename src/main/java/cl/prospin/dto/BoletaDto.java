package cl.prospin.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public final class BoletaDto {

    private BoletaDto() {}

    public record BoletaRequest(
            @NotEmpty List<@NotNull @Valid ItemBoleta> items) {}

    public record Despacho(
            @jakarta.validation.constraints.NotBlank @jakarta.validation.constraints.Size(max=100) String nombre,
            @jakarta.validation.constraints.NotBlank @jakarta.validation.constraints.Email @jakarta.validation.constraints.Size(max=150) String email,
            @jakarta.validation.constraints.NotBlank @jakarta.validation.constraints.Pattern(regexp="[+]?([0-9][ -]?){7,11}[0-9]") String telefono,
            @jakarta.validation.constraints.NotBlank @jakarta.validation.constraints.Size(max=200) String direccion,
            @jakarta.validation.constraints.NotBlank @jakarta.validation.constraints.Size(max=100) String comuna) {}

    public record PagoRequest(@NotEmpty List<@NotNull @Valid ItemBoleta> items,
                              @NotNull @Valid Despacho despacho) {}

    public record ItemBoleta(
            @NotNull Long productoId,
            @NotNull @Min(1) @Max(99) Integer cantidad) {}
}
