const API_URL = "http://localhost:8080/api/operateurs";

document.addEventListener("DOMContentLoaded", () => {
    chargerChefs();
    chargerPostes();
    chargerOperateurs();

    document.getElementById("operateurForm").addEventListener("submit", ajouterOperateur);
});

// Charger les chefs
async function chargerChefs() {
    const res = await fetch("http://localhost:8080/api/users?role=CHEF_ESCALE");
    const chefs = await res.json();
    const select = document.getElementById("chefId");
    chefs.forEach(chef => {
        select.innerHTML += `<option value="${chef.id}">${chef.username}</option>`;
    });
}

// Charger les postes
async function chargerPostes() {
    const res = await fetch("http://localhost:8080/api/postes");
    const postes = await res.json();
    const select = document.getElementById("posteId");
    postes.forEach(poste => {
        select.innerHTML += `<option value="${poste.id}">${poste.nom}</option>`;
    });
}

// Ajouter un opérateur
async function ajouterOperateur(e) {
    e.preventDefault();

    const dto = {
        matricule: document.getElementById("matricule").value,
        nomComplet: document.getElementById("nomComplet").value,
        adresse: document.getElementById("adresse").value,
        tel: document.getElementById("tel").value,
        dateEmbauche: document.getElementById("dateEmbauche").value,
        chefId: document.getElementById("chefId").value,
        posteId: document.getElementById("posteId").value,
        statut: document.getElementById("statut").value
    };

    const res = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(dto)
    });

    if (res.ok) {
        alert("✅ Opérateur ajouté !");
        chargerOperateurs();
        document.getElementById("operateurForm").reset();
    } else {
        alert("❌ Erreur lors de l’ajout");
    }
}

// Charger tous les opérateurs
async function chargerOperateurs() {
    const res = await fetch(API_URL);
    const data = await res.json();
    const tbody = document.querySelector("#operateursTable tbody");
    tbody.innerHTML = "";

    data.forEach(o => {
        tbody.innerHTML += `
        <tr>
            <td>${o.matricule}</td>
            <td>${o.nomComplet}</td>
            <td>${o.adresse || '-'}</td>
            <td>${o.tel || '-'}</td>
            <td>${o.dateEmbauche}</td>
            <td>${o.chefId || '-'}</td>
            <td>${o.posteId || '-'}</td>
            <td>${o.statut}</td>
            <td>
                <button class="action-btn action-edit" onclick="modifierOperateur(${o.id})">✏️</button>
                <button class="action-btn action-delete" onclick="supprimerOperateur(${o.id})">🗑️</button>
            </td>
        </tr>
        `;
    });
}

// Supprimer un opérateur
async function supprimerOperateur(id) {
    if (!confirm("Voulez-vous vraiment supprimer cet opérateur ?")) return;
    await fetch(`${API_URL}/${id}`, { method: "DELETE" });
    chargerOperateurs();
}
