document.addEventListener("DOMContentLoaded", () => {
    const form = document.querySelector("form[action$='/registro']");
    if (!form) return;

    const emailField = form.querySelector("#email");
    const pass1 = form.querySelector("#password");
    const pass2 = form.querySelector("#password2");

    const errorBox = document.createElement("div");
    errorBox.className = "form-error-box";
    errorBox.style.color = "red";
    errorBox.style.marginBottom = "1rem";
    form.prepend(errorBox);

    form.addEventListener("submit", (e) => {
        errorBox.textContent = "";

        const name = form.querySelector("#name").value.trim();
        const email = emailField.value.trim();
        const p1 = pass1.value;
        const p2 = pass2.value;

        if (!name || !email || !p1 || !p2) {
            e.preventDefault();
            errorBox.textContent = "Completá todos los campos.";
            return;
        }

        if (!validEmail(email)) {
            e.preventDefault();
            errorBox.textContent = "Correo inválido. Ejemplo: nombre@dominio.com";
            emailField.focus();
            return;
        }

        if (p1.length < 6) {
            e.preventDefault();
            errorBox.textContent = "La contraseña debe tener al menos 6 caracteres.";
            pass1.focus();
            return;
        }

        if (p1 !== p2) {
            e.preventDefault();
            errorBox.textContent = "Las contraseñas no coinciden.";
            pass2.focus();
            return;
        }

    });

    function validEmail(str) {
        return /^[\w.+-]+@[\w.-]+\.[a-zA-Z]{2,}$/.test(str);
    }
});
