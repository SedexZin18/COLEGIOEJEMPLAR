(() => {
  const API_URL = "http://localhost:8080/api/contactos";
  const $form = document.querySelector(".container form");
  const modal = new bootstrap.Modal(document.getElementById("modalContacto"));
  const modalTitulo = document.getElementById("modalTitulo");
  const modalMensaje = document.getElementById("modalMensaje");

  if (!$form) return;

  const campos = ["nombre", "email", "asunto", "mensaje"];
  const inputs = Object.fromEntries(campos.map(id => [id, document.getElementById(id)]));

  // Mostrar errores visualmente
  const mostrarError = (campo, mensaje) => {
    const input = inputs[campo];
    input.classList.add("is-invalid");
    let feedback = input.parentElement.querySelector(".invalid-feedback");
    if (!feedback) {
      feedback = document.createElement("div");
      feedback.classList.add("invalid-feedback");
      input.parentElement.appendChild(feedback);
    }
    feedback.textContent = mensaje;
  };

  const limpiarErrores = () => {
    campos.forEach(c => {
      inputs[c].classList.remove("is-invalid");
      const fb = inputs[c].parentElement.querySelector(".invalid-feedback");
      if (fb) fb.remove();
    });
  };

  $form.addEventListener("submit", async (e) => {
    e.preventDefault();
    limpiarErrores();

    const datos = Object.fromEntries(campos.map(c => [c, inputs[c].value.trim()]));
    let valido = true;

    // Validaciones frontend
    if (datos.nombre.length < 3) {
      mostrarError("nombre", "El nombre debe tener al menos 3 caracteres.");
      valido = false;
    }
    if (!/^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(datos.email)) {
      mostrarError("email", "Ingresa un correo electrónico válido.");
      valido = false;
    }
    if (datos.asunto.length < 3) {
      mostrarError("asunto", "El asunto debe tener al menos 3 caracteres.");
      valido = false;
    }
    if (datos.mensaje.length < 10) {
      mostrarError("mensaje", "El mensaje debe tener al menos 10 caracteres.");
      valido = false;
    }

    if (!valido) return;

    try {
      const res = await fetch(API_URL, {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(datos),
      });

      const data = await res.json();

      if (Array.isArray(data)) {
        // Errores del backend
        data.forEach(msg => {
          if (msg.includes("nombre")) mostrarError("nombre", msg);
          if (msg.includes("correo") || msg.includes("email")) mostrarError("email", msg);
          if (msg.includes("asunto")) mostrarError("asunto", msg);
          if (msg.includes("mensaje")) mostrarError("mensaje", msg);
        });
        return;
      }

      // Éxito
      $form.reset();
      modalTitulo.textContent = "✅ Mensaje enviado correctamente";
      modalMensaje.textContent = "Gracias por contactarnos. Te responderemos pronto.";
      modal.show();
    } catch (error) {
      console.error(error);
      modalTitulo.textContent = "⚠️ Error al enviar el mensaje";
      modalMensaje.textContent = "No se pudo enviar tu mensaje. Inténtalo más tarde.";
      modal.show();
    }
  });
})();
