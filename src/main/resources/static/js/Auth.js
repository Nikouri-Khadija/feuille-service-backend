document.getElementById("loginForm").addEventListener("submit", async function (e) {
    e.preventDefault();
    const username = document.getElementById("username").value;
    const password = document.getElementById("password").value;
    const errorMessage = document.getElementById("errorMessage");

    try {
        const response = await fetch("/auth/login", {
            method: "POST",
            headers: { "Content-Type": "application/json" },
            body: JSON.stringify({ username, password })
        });

        const data = await response.json();

        if (response.ok) {
            const token = data.token;
            const payload = JSON.parse(atob(token.split(".")[1]));
            const role = payload.role;

            // Sauvegarde du token
            localStorage.setItem("token", token);

            // Redirection selon le rôle
            window.location.href = `/${role.toLowerCase()}.html`;
        } else {
            errorMessage.textContent = data.message || "Nom d'utilisateur ou mot de passe incorrect";
            errorMessage.style.display = "block";
        }
    } catch (error) {
        errorMessage.textContent = "Erreur de connexion au serveur.";
        errorMessage.style.display = "block";
    }
});
