package tn.esprit.autoloc.web.dto.mapper;

import tn.esprit.autoloc.domain.Agence;
import tn.esprit.autoloc.domain.Client;
import tn.esprit.autoloc.domain.Contrat;
import tn.esprit.autoloc.domain.Employe;
import tn.esprit.autoloc.domain.Equipement;
import tn.esprit.autoloc.domain.Maintenance;
import tn.esprit.autoloc.domain.Paiement;
import tn.esprit.autoloc.domain.Reservation;
import tn.esprit.autoloc.domain.Vehicule;
import tn.esprit.autoloc.web.dto.AgenceDTO;
import tn.esprit.autoloc.web.dto.ClientDTO;
import tn.esprit.autoloc.web.dto.ContratDTO;
import tn.esprit.autoloc.web.dto.EmployeDTO;
import tn.esprit.autoloc.web.dto.EquipementDTO;
import tn.esprit.autoloc.web.dto.MaintenanceDTO;
import tn.esprit.autoloc.web.dto.PaiementDTO;
import tn.esprit.autoloc.web.dto.ReservationDTO;
import tn.esprit.autoloc.web.dto.VehiculeDTO;

import java.util.ArrayList;
import java.util.List;

public final class DomainDtoMapper {

    private DomainDtoMapper() {
    }

    public static AgenceDTO toDto(Agence agence) {
        return agence == null ? null : new AgenceDTO(
                agence.getIdAgence(), agence.getNom(), agence.getVille(),
                agence.getAdresse(), agence.getTelephone());
    }

    public static Agence toEntity(AgenceDTO dto) {
        if (dto == null) {
            return null;
        }
        Agence agence = new Agence();
        agence.setIdAgence(dto.getIdAgence());
        agence.setNom(dto.getNom());
        agence.setVille(dto.getVille());
        agence.setAdresse(dto.getAdresse());
        agence.setTelephone(dto.getTelephone());
        return agence;
    }

    public static ClientDTO toDto(Client client) {
        return client == null ? null : new ClientDTO(
                client.getIdClient(), client.getNom(), client.getPrenom(),
                client.getEmail(), client.getTelephone(), client.getNumPermis(),
                client.getDateInscription());
    }

    public static Client toEntity(ClientDTO dto) {
        if (dto == null) {
            return null;
        }
        Client client = new Client();
        client.setIdClient(dto.getIdClient());
        client.setNom(dto.getNom());
        client.setPrenom(dto.getPrenom());
        client.setEmail(dto.getEmail());
        client.setTelephone(dto.getTelephone());
        client.setNumPermis(dto.getNumPermis());
        client.setDateInscription(dto.getDateInscription());
        return client;
    }

    public static ContratDTO toDto(Contrat contrat) {
        return contrat == null ? null : new ContratDTO(
                contrat.getIdContrat(), contrat.getDateSignature(),
                contrat.getMontantTotal(), contrat.getValide(),
                contrat.getReservation() == null ? null : contrat.getReservation().getIdReservation());
    }

    public static Contrat toEntity(ContratDTO dto) {
        if (dto == null) {
            return null;
        }
        Contrat contrat = new Contrat();
        contrat.setIdContrat(dto.getIdContrat());
        contrat.setDateSignature(dto.getDateSignature());
        contrat.setMontantTotal(dto.getMontantTotal());
        contrat.setValide(dto.getValide());
        if (dto.getIdReservation() != null) {
            Reservation reservation = new Reservation();
            reservation.setIdReservation(dto.getIdReservation());
            contrat.setReservation(reservation);
        }
        return contrat;
    }

    public static EmployeDTO toDto(Employe employe) {
        return employe == null ? null : new EmployeDTO(
                employe.getIdEmploye(), employe.getNom(), employe.getPrenom(),
                employe.getRole(), employe.getAgence() == null ? null : employe.getAgence().getIdAgence());
    }

    public static Employe toEntity(EmployeDTO dto) {
        if (dto == null) {
            return null;
        }
        Employe employe = new Employe();
        employe.setIdEmploye(dto.getIdEmploye());
        employe.setNom(dto.getNom());
        employe.setPrenom(dto.getPrenom());
        employe.setRole(dto.getRole());
        if (dto.getIdAgence() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(dto.getIdAgence());
            employe.setAgence(agence);
        }
        return employe;
    }

    public static EquipementDTO toDto(Equipement equipement) {
        return equipement == null ? null
                : new EquipementDTO(equipement.getIdEquipement(), equipement.getLibelle());
    }

    public static Equipement toEntity(EquipementDTO dto) {
        if (dto == null) {
            return null;
        }
        Equipement equipement = new Equipement();
        equipement.setIdEquipement(dto.getIdEquipement());
        equipement.setLibelle(dto.getLibelle());
        return equipement;
    }

    public static MaintenanceDTO toDto(Maintenance maintenance) {
        return maintenance == null ? null : new MaintenanceDTO(
                maintenance.getIdMaintenance(), maintenance.getDateDebut(),
                maintenance.getDateFin(), maintenance.getDescription(),
                maintenance.getVehicule() == null ? null : maintenance.getVehicule().getIdVehicule());
    }

    public static Maintenance toEntity(MaintenanceDTO dto) {
        if (dto == null) {
            return null;
        }
        Maintenance maintenance = new Maintenance();
        maintenance.setIdMaintenance(dto.getIdMaintenance());
        maintenance.setDateDebut(dto.getDateDebut());
        maintenance.setDateFin(dto.getDateFin());
        maintenance.setDescription(dto.getDescription());
        if (dto.getIdVehicule() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(dto.getIdVehicule());
            maintenance.setVehicule(vehicule);
        }
        return maintenance;
    }

    public static PaiementDTO toDto(Paiement paiement) {
        return paiement == null ? null : new PaiementDTO(
                paiement.getIdPaiement(), paiement.getMontant(), paiement.getDatePaiement(),
                paiement.getModePaiement(),
                paiement.getContrat() == null ? null : paiement.getContrat().getIdContrat());
    }

    public static Paiement toEntity(PaiementDTO dto) {
        if (dto == null) {
            return null;
        }
        Paiement paiement = new Paiement();
        paiement.setIdPaiement(dto.getIdPaiement());
        paiement.setMontant(dto.getMontant());
        paiement.setDatePaiement(dto.getDatePaiement());
        paiement.setModePaiement(dto.getModePaiement());
        if (dto.getIdContrat() != null) {
            Contrat contrat = new Contrat();
            contrat.setIdContrat(dto.getIdContrat());
            paiement.setContrat(contrat);
        }
        return paiement;
    }

    public static ReservationDTO toDto(Reservation reservation) {
        return reservation == null ? null : new ReservationDTO(
                reservation.getIdReservation(), reservation.getDateDebut(),
                reservation.getDateFin(), reservation.getStatut(),
                reservation.getClient() == null ? null : reservation.getClient().getIdClient(),
                reservation.getVehicule() == null ? null : reservation.getVehicule().getIdVehicule(),
                reservation.getContrat() == null ? null : reservation.getContrat().getIdContrat());
    }

    public static Reservation toEntity(ReservationDTO dto) {
        if (dto == null) {
            return null;
        }
        Reservation reservation = new Reservation();
        reservation.setIdReservation(dto.getIdReservation());
        reservation.setDateDebut(dto.getDateDebut());
        reservation.setDateFin(dto.getDateFin());
        reservation.setStatut(dto.getStatut());
        if (dto.getIdClient() != null) {
            Client client = new Client();
            client.setIdClient(dto.getIdClient());
            reservation.setClient(client);
        }
        if (dto.getIdVehicule() != null) {
            Vehicule vehicule = new Vehicule();
            vehicule.setIdVehicule(dto.getIdVehicule());
            reservation.setVehicule(vehicule);
        }
        return reservation;
    }

    public static VehiculeDTO toDto(Vehicule vehicule) {
        return vehicule == null ? null : new VehiculeDTO(
                vehicule.getIdVehicule(), vehicule.getImmatriculation(), vehicule.getMarque(),
                vehicule.getModele(), vehicule.getCategorie(), vehicule.getTarifJournalier(),
                vehicule.getStatut(),
                vehicule.getAgence() == null ? null : vehicule.getAgence().getIdAgence(),
                vehicule.getEquipements() == null ? List.of()
                        : vehicule.getEquipements().stream().map(Equipement::getIdEquipement).toList());
    }

    public static Vehicule toEntity(VehiculeDTO dto) {
        if (dto == null) {
            return null;
        }
        Vehicule vehicule = new Vehicule();
        vehicule.setIdVehicule(dto.getIdVehicule());
        vehicule.setImmatriculation(dto.getImmatriculation());
        vehicule.setMarque(dto.getMarque());
        vehicule.setModele(dto.getModele());
        vehicule.setCategorie(dto.getCategorie());
        vehicule.setTarifJournalier(dto.getTarifJournalier());
        vehicule.setStatut(dto.getStatut());
        if (dto.getIdAgence() != null) {
            Agence agence = new Agence();
            agence.setIdAgence(dto.getIdAgence());
            vehicule.setAgence(agence);
        }
        List<Equipement> equipements = new ArrayList<>();
        if (dto.getIdEquipements() != null) {
            dto.getIdEquipements().stream().distinct().forEach(id -> {
                Equipement equipement = new Equipement();
                equipement.setIdEquipement(id);
                equipements.add(equipement);
            });
        }
        vehicule.setEquipements(equipements);
        return vehicule;
    }
}
