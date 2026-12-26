const API_URL = "http://localhost:8080/api/patients";

const formulaire = document.getElementById("form-patient");
const message = document.getElementById("message-patient");

formulaire.addEventListener("submit", async function (event) {
    event.preventDefault();

    const patient = {
        nom: document.getElementById("nom").value,
        prenom: document.getElementById("prenom").value,
        dateNaissance: document.getElementById("dateNaissance").value,
        sexe: document.getElementById("sexe").value,
        email: document.getElementById("email").value,
        telephone: document.getElementById("telephone").value
    };

    try {
        const response = await fetch(API_URL, {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(patient)
        });

        if (!response.ok) {
            throw new Error("Impossible d'enregistrer le patient.");
        }

        const patientEnregistre = await response.json();

        message.textContent =
            `Patient ${patientEnregistre.prenom} ${patientEnregistre.nom} enregistré avec succès !`;

        message.style.color = "green";

        formulaire.reset();

    } catch (error) {
        message.textContent = error.message;
        message.style.color = "red";
    }
});
