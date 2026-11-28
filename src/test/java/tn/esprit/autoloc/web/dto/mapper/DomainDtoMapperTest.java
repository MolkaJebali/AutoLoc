package tn.esprit.autoloc.web.dto.mapper;

import org.junit.jupiter.api.Test;
import tn.esprit.autoloc.domain.*;
import tn.esprit.autoloc.web.dto.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class DomainDtoMapperTest {

    @Test
    void mapsAllEntitiesAndTheirRelationshipsUsingIdentifiers() {
        Agence agence = new Agence(3L, "Centre", "Tunis", "1 rue de Tunis", "71000000",
                List.of(), List.of());
        AgenceDTO agenceDto = DomainDtoMapper.toDto(agence);
        assertEquals(agence.getNom(), agenceDto.getNom());
        assertEquals(agence.getVille(), DomainDtoMapper.toEntity(agenceDto).getVille());

        Client client = new Client(4L, "Ali", "Ben Salem", "ali@example.com",
                "22000000", "P12345", LocalDate.of(2026, 1, 10), List.of());
        ClientDTO clientDto = DomainDtoMapper.toDto(client);
        assertEquals(client.getEmail(), clientDto.getEmail());
        assertEquals(client.getNumPermis(), DomainDtoMapper.toEntity(clientDto).getNumPermis());

        Equipement equipement = new Equipement(5L, "GPS", List.of());
        EquipementDTO equipementDto = DomainDtoMapper.toDto(equipement);
        assertEquals(equipement.getLibelle(), DomainDtoMapper.toEntity(equipementDto).getLibelle());

        Employe employe = new Employe(6L, "Sami", "Trabelsi", RoleEmploye.AGENT, agence);
        EmployeDTO employeDto = DomainDtoMapper.toDto(employe);
        assertEquals(agence.getIdAgence(), employeDto.getIdAgence());
        assertEquals(agence.getIdAgence(), DomainDtoMapper.toEntity(employeDto).getAgence().getIdAgence());

        Vehicule vehicule = new Vehicule(7L, "123TU456", "Toyota", "Yaris",
                CategorieVehicule.CITADINE, new BigDecimal("85.00"), StatutVehicule.DISPONIBLE);
        vehicule.setAgence(agence);
        vehicule.setEquipements(List.of(equipement));
        VehiculeDTO vehiculeDto = DomainDtoMapper.toDto(vehicule);
        assertEquals(List.of(equipement.getIdEquipement()), vehiculeDto.getIdEquipements());
        Vehicule vehiculeEntity = DomainDtoMapper.toEntity(vehiculeDto);
        assertEquals(agence.getIdAgence(), vehiculeEntity.getAgence().getIdAgence());
        assertEquals(equipement.getIdEquipement(), vehiculeEntity.getEquipements().get(0).getIdEquipement());

        Reservation reservation = new Reservation(8L, LocalDate.of(2026, 5, 1),
                LocalDate.of(2026, 5, 3), StatutReservation.CONFIRMEE, client, vehicule, null);
        ReservationDTO reservationDto = DomainDtoMapper.toDto(reservation);
        assertEquals(client.getIdClient(), reservationDto.getIdClient());
        assertEquals(vehicule.getIdVehicule(),
                DomainDtoMapper.toEntity(reservationDto).getVehicule().getIdVehicule());

        Contrat contrat = new Contrat(9L, LocalDate.of(2026, 5, 1),
                new BigDecimal("170.00"), true, reservation, List.of());
        ContratDTO contratDto = DomainDtoMapper.toDto(contrat);
        assertEquals(reservation.getIdReservation(), contratDto.getIdReservation());
        assertEquals(reservation.getIdReservation(),
                DomainDtoMapper.toEntity(contratDto).getReservation().getIdReservation());

        Paiement paiement = new Paiement(10L, new BigDecimal("170.00"),
                LocalDate.of(2026, 5, 1), ModePaiement.CARTE, contrat);
        PaiementDTO paiementDto = DomainDtoMapper.toDto(paiement);
        assertEquals(contrat.getIdContrat(), paiementDto.getIdContrat());
        assertEquals(contrat.getIdContrat(),
                DomainDtoMapper.toEntity(paiementDto).getContrat().getIdContrat());

        Maintenance maintenance = new Maintenance(11L, LocalDate.of(2026, 6, 1),
                LocalDate.of(2026, 6, 2), "Révision", vehicule);
        MaintenanceDTO maintenanceDto = DomainDtoMapper.toDto(maintenance);
        assertEquals(vehicule.getIdVehicule(), maintenanceDto.getIdVehicule());
        assertEquals(vehicule.getIdVehicule(),
                DomainDtoMapper.toEntity(maintenanceDto).getVehicule().getIdVehicule());
    }
}
