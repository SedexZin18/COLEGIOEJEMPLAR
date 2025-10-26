(() => {
  const API_URL = "http://localhost:8080/api/comentarios";

  const $lista = document.getElementById("lista-comentarios");
  const $form = document.getElementById("form-comentario");
  const $nombre = document.getElementById("nombre-comentario");
  const $comentario = document.getElementById("comentario");

  if (!$lista || !$form) return;

  // Escapar texto para evitar XSS
  const esc = (s) =>
    (s || "").replace(/[&<>"']/g, (m) => ({
      "&": "&amp;",
      "<": "&lt;",
      ">": "&gt;",
      '"': "&quot;",
      "'": "&#39;",
    }[m]));

  const updateCount = (n) => {
    const badge = document.getElementById("contador-comentarios");
    if (badge) badge.textContent = `${n} comentario${n === 1 ? "" : "s"}`;
  };

  // Cargar comentarios desde la API
  async function cargar() {
    const res = await fetch(API_URL);
    const datos = await res.json();

    if (!datos.length) {
      $lista.innerHTML = '<div class="p-3 text-center text-muted">Aún no hay comentarios. ¡Sé el primero en opinar!</div>';
      updateCount(0);
      return;
    }

    $lista.innerHTML = datos.reverse().map((c) => `
      <div class="comment-item d-flex align-items-start p-3 border-bottom" data-id="${c.id}">
        <div class="comment-avatar me-3">${esc((c.nombre || "A").charAt(0).toUpperCase())}</div>
        <div class="comment-body flex-grow-1">
          <div class="d-flex justify-content-between align-items-start">
            <h6 class="mb-1">${esc(c.nombre || "Anónimo")}</h6>
            <div class="d-flex align-items-center gap-2">
              <small class="comment-meta">${new Date(c.fecha).toLocaleString("es-PE")}</small>
              <button type="button" class="btn-close btn-delete" aria-label="Eliminar"></button>
            </div>
          </div>
          <p class="mb-0">${esc(c.texto)}</p>
        </div>
      </div>
    `).join("");

    updateCount(datos.length);
  }

  // Enviar nuevo comentario
  $form.addEventListener("submit", async (e) => {
    e.preventDefault();
    const nombre = $nombre.value.trim();
    const texto = $comentario.value.trim();

    if (!texto) {
      $form.classList.add("was-validated");
      return;
    }

    await fetch(API_URL, {
      method: "POST",
      headers: { "Content-Type": "application/json" },
      body: JSON.stringify({ nombre, texto }),
    });

    $comentario.value = "";
    $form.classList.remove("was-validated");
    cargar();
  });

  // Eliminar comentario
  $lista.addEventListener("click", async (e) => {
    const btn = e.target.closest(".btn-delete");
    if (!btn) return;

    const id = btn.closest(".comment-item")?.dataset.id;
    if (!id) return;

    if (!confirm("¿Eliminar este comentario?")) return;

    await fetch(`${API_URL}/${id}`, { method: "DELETE" });
    cargar();
  });

  cargar();
})();
