const API_URL = "http://localhost:8080/api/patients";
let patientId = 1;

async function chargerPatient() {
    try {
        const response = await fetch(`${API_URL}/${patientId}/consultations`);

        if (!response.ok) {
            throw new Error("Patient introuvable");
        }

        const patient = await response.json();

        document.getElementById("patient-informations").textContent =
            "Chargement...";

        document.getElementById("qr-image").src = "";

        document.getElementById("liste-consultations").textContent =
            "Chargement...";

        // Afficher les informations personnelles
        document.getElementById("patient-informations").innerHTML = `
            <p><strong>Nom :</strong> ${patient.nom}</p>
            <p><strong>Prénom :</strong> ${patient.prenom}</p>
            <p><strong>Email :</strong> ${patient.email}</p>
            <p><strong>Date de naissance :</strong> ${patient.dateNaissance}</p>
            <p><strong>Sexe :</strong> ${patient.sexe}</p>
            <p><strong>Téléphone :</strong> ${patient.telephone}</p>
        `;

        // Afficher le QR code
        document.getElementById("qr-image").src =
            `/cdn/patient/${patientId}/qr-code.jpeg?v=${Date.now()}`;

        // Afficher les consultations
        const liste = document.getElementById("liste-consultations");

        if (!patient.consultations || patient.consultations.length === 0) {
            liste.textContent = "Aucune consultation enregistrée.";
            return;
        }
        
        liste.innerHTML = patient.consultations.map(consultation => `
            <article class="consultation-card">

                <div class="consultation-header">
                    <div>
                        <span class="eyebrow">CONSULTATION MÉDICALE</span>
                        <h3>${consultation.dateConsultation}</h3>
                        <p class="consultation-time">
                            Heure : ${consultation.heureConsultation}
                        </p>
                    </div>
                    <span class="consultation-status">Enregistrée</span>
                </div>

                <div class="consultation-details">
                    <div class="detail-box">
                        <span class="detail-icon">♙</span>
                        <div>
                            <small>MÉDECIN</small>
                            <p>${consultation.medecin.prenom} ${consultation.medecin.nom}</p>
                            <small>${consultation.medecin.specialite}</small>
                        </div>
                    </div>

                    <div class="detail-box">
                        <span class="detail-icon">⌖</span>
                        <div>
                            <small>ÉTABLISSEMENT</small>
                            <p>${consultation.etablissement.nom}</p>
                            <small>${consultation.etablissement.adresse}</small>
                        </div>
                    </div>
                </div>

                <div class="medical-section">
                    <h4>Paramètres médicaux</h4>

                    <div class="parameter-grid">
                        <div class="parameter-box">
                            <small>Température</small>
                            <strong>${consultation.parametre?.temperature ?? "—"} <span>°C</span></strong>
                        </div>

                        <div class="parameter-box">
                            <small>Tension</small>
                            <strong>${consultation.parametre?.tension ?? "—"}</strong>
                        </div>

                        <div class="parameter-box">
                            <small>Poids</small>
                            <strong>${consultation.parametre?.poids ?? "—"} <span>kg</span></strong>
                        </div>

                        <div class="parameter-box">
                            <small>Pouls</small>
                            <strong>${consultation.parametre?.pouls ?? "—"} <span>bpm</span></strong>
                        </div>
                    </div>
                </div>

                <div class="medical-section prescription">
                    <h4>Ordonnance</h4>

                    ${
                        consultation.ordonnance?.medicaments?.length
                        ? `
                            <div class="medicine-list">
                                ${consultation.ordonnance.medicaments.map(item => `
                                    <div class="medicine-item">
                                        <div>
                                            <strong>${item.medicament.libelle}</strong>
                                            <small>Posologie</small>
                                        </div>
                                        <p>${item.posologie}</p>
                                    </div>
                                `).join("")}
                            </div>
                        `
                        : '<p class="empty-message">Aucun médicament prescrit.</p>'
                    }
                </div>

            </article>
        `).join("");

    } catch (error) {
        document.getElementById("patient-informations").textContent =
            "Erreur : " + error.message;

        document.getElementById("qr-image").src = "";

        document.getElementById("liste-consultations").textContent =
            "Aucune consultation disponible.";
    }
}

async function rechercherPatient() {
    const id = document.getElementById("patient-id").value;

    if (!id || id <= 0) {
        alert("Veuillez saisir un identifiant valide.");
        return;
    }

    patientId = id;
    await chargerPatient();
}

async function chargerListePatients() {
    const select = document.getElementById("patient-select");

    try {
        const response = await fetch("http://localhost:8080/api/patients");

        if (!response.ok) {
            throw new Error("Impossible de charger les patients");
        }

        const patients = await response.json();

        select.innerHTML = '<option value="">-- Choisir un patient --</option>';

        patients.forEach(patient => {
            const option = document.createElement("option");
            option.value = patient.id;
            option.textContent = `${patient.prenom} ${patient.nom} (ID : ${patient.id})`;
            select.appendChild(option);
        });

    } catch (error) {
        select.innerHTML = '<option value="">Erreur de chargement</option>';
        console.error(error);
    }
}

function selectionnerPatient() {
    const select = document.getElementById("patient-select");
    const id = select.value;

    if (id) {
        patientId = id;
        chargerPatient();
    }
}

chargerPatient();
chargerListePatients();