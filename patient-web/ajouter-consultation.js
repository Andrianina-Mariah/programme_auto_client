const API_URL = "http://localhost:8080/api";
let medicamentsDisponibles = [];

// Charger les patients
async function chargerPatients() {
    const select = document.getElementById("patient");

    const response = await fetch(`${API_URL}/patients`);
    const patients = await response.json();

    select.innerHTML = '<option value="">Choisir un patient</option>';

    patients.forEach(patient => {
        const option = document.createElement("option");
        option.value = patient.id;
        option.textContent = `${patient.prenom} ${patient.nom}`;
        select.appendChild(option);
    });
}

// Charger les médecins
async function chargerMedecins() {
    const select = document.getElementById("medecin");

    const response = await fetch(`${API_URL}/medecins`);
    const medecins = await response.json();

    select.innerHTML = '<option value="">Choisir un médecin</option>';

    medecins.forEach(medecin => {
        const option = document.createElement("option");
        option.value = medecin.id;
        option.textContent =
            `${medecin.prenom} ${medecin.nom} - ${medecin.specialite}`;
        select.appendChild(option);
    });
}

// Charger les établissements
async function chargerEtablissements() {
    const select = document.getElementById("etablissement");

    const response = await fetch(`${API_URL}/etablissements`);
    const etablissements = await response.json();

    select.innerHTML =
        '<option value="">Choisir un établissement</option>';

    etablissements.forEach(etablissement => {
        const option = document.createElement("option");
        option.value = etablissement.id;
        option.textContent = etablissement.nom;
        select.appendChild(option);
    });
}

// Charger les médicaments
async function chargerMedicaments() {
    const response = await fetch(`${API_URL}/medicaments`);
    const medicaments = await response.json();

    return medicaments;
}

// Initialisation
async function initialiserFormulaire() {
    try {
        await Promise.all([
            chargerPatients(),
            chargerMedecins(),
            chargerEtablissements()
        ]);

        medicamentsDisponibles = await chargerMedicaments();

        document.getElementById("ajouter-medicament")
            .addEventListener("click", ajouterLigneMedicament);

        console.log("Listes chargées avec succès.");

    } catch (error) {
        console.error("Erreur de chargement :", error);
        document.getElementById("message-consultation").textContent =
            "Impossible de charger les données.";
    }
}

// Ajouter une ligne de médicament
function ajouterLigneMedicament() {
    const liste = document.getElementById("liste-medicaments");

    const ligne = document.createElement("div");
    ligne.className = "ligne-medicament";

    // Liste déroulante des médicaments
    const select = document.createElement("select");
    select.required = true;

    const optionVide = document.createElement("option");
    optionVide.value = "";
    optionVide.textContent = "Choisir un médicament";
    select.appendChild(optionVide);

    medicamentsDisponibles.forEach(medicament => {
        const option = document.createElement("option");
        option.value = medicament.id;
        option.textContent = medicament.libelle;
        select.appendChild(option);
    });

    // Champ de posologie
    const posologie = document.createElement("input");
    posologie.type = "text";
    posologie.placeholder = "Ex : 1 comprimé matin et soir";
    posologie.required = true;

    // Bouton supprimer
    const supprimer = document.createElement("button");
    supprimer.type = "button";
    supprimer.textContent = "Retirer";
    supprimer.addEventListener("click", () => {
        ligne.remove();
    });

    ligne.appendChild(select);
    ligne.appendChild(posologie);
    ligne.appendChild(supprimer);

    liste.appendChild(ligne);
}

initialiserFormulaire();

// Enregistrer la consultation complète
document.getElementById("form-consultation").addEventListener("submit", async function (event) {
    event.preventDefault();

    const message = document.getElementById("message-consultation");
    const bouton = this.querySelector('button[type="submit"]');

    bouton.disabled = true;
    message.textContent = "Enregistrement en cours...";

    try {
        // 1. Récupérer les informations de la consultation
        const idPatient = document.getElementById("patient").value;
        const idMedecin = document.getElementById("medecin").value;
        const idEtablissement = document.getElementById("etablissement").value;

        // 2. Créer la consultation
        const responseConsultation = await fetch(
            `${API_URL}/consultations?idMedecin=${idMedecin}&idEtablissement=${idEtablissement}&idPatient=${idPatient}`,
            {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({
                    dateConsultation: document.getElementById("dateConsultation").value,
                    heureConsultation: document.getElementById("heureConsultation").value
                })
            }
        );

        if (!responseConsultation.ok) {
            throw new Error("Erreur lors de la création de la consultation.");
        }

        const consultation = await responseConsultation.json();
        const idConsultation = consultation.id;

        // 3. Enregistrer les paramètres médicaux
        const responseParametre = await fetch(
            `${API_URL}/parametres?idConsultation=${idConsultation}`,
            {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({
                    temperature: document.getElementById("temperature").value,
                    tension: document.getElementById("tension").value,
                    poids: document.getElementById("poids").value,
                    pouls: document.getElementById("pouls").value
                })
            }
        );

        if (!responseParametre.ok) {
            throw new Error("Erreur lors de l'enregistrement des paramètres.");
        }

        // 4. Créer l'ordonnance
        const responseOrdonnance = await fetch(
            `${API_URL}/ordonnances?idConsultation=${idConsultation}`,
            {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({})
            }
        );

        if (!responseOrdonnance.ok) {
            throw new Error("Erreur lors de la création de l'ordonnance.");
        }

        const ordonnance = await responseOrdonnance.json();
        const idOrdonnance = ordonnance.id;

        // 5. Enregistrer les médicaments et leurs posologies
        const lignes = document.querySelectorAll(".ligne-medicament");

        for (const ligne of lignes) {
            const idMedicament = ligne.querySelector("select").value;
            const posologie = ligne.querySelector("input").value;

            const responseMedicament = await fetch(
                `${API_URL}/ordonnance-medicaments?idOrdonnance=${idOrdonnance}&idMedicament=${idMedicament}&posologie=${encodeURIComponent(posologie)}`,
                { method: "POST" }
            );

            if (!responseMedicament.ok) {
                throw new Error("Erreur lors de l'ajout d'un médicament.");
            }
        }

        message.textContent = "Consultation et ordonnance enregistrées avec succès !";
        message.style.color = "green";

        this.reset();
        document.getElementById("liste-medicaments").innerHTML = "";

    } catch (error) {
        console.error("Erreur :", error);
        message.textContent = error.message;
        message.style.color = "red";

    } finally {
        bouton.disabled = false;
    }
});