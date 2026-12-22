// Filtre par type de transport
const buttons = document.querySelectorAll(".tabs button");
const items = document.querySelectorAll(".item");
buttons.forEach(btn => {
  btn.addEventListener("click", () => {
    buttons.forEach(b => b.setAttribute("aria-pressed", b === btn));
    const f = btn.dataset.f;
    items.forEach(it => { it.hidden = !(f === "all" || it.dataset.t === f); });
  });
});

// Conseils par destination (Gabès)
const tips = {
  sbs: "Oasis Maritime de Gabès (Chenini / El Mdou) : rejoignez l'oasis à pied depuis le centre-ville ou Jara, en taxi individuel (compteur allumé) ou via une navette locale.",
  carthage:
    "Jara et Médina de Gabès : déplacez-vous à pied depuis le centre-ville, en navette urbaine ou en taxi individuel (compteur allumé) pour découvrir la médina, les souks et le port artisanal.",
  bardo:
    "Matmata et Villages Troglodytes : prenez un bus (SRTG / SNTRI) ou un louage depuis la station de louages de Gabès en direction de Matmata, ou louez / prenez un taxi local.",
  medina:
    "Corniche et Plages de Gabès : rejoignez le littoral en taxi individuel (compteur allumé), en navette urbaine ou à pied depuis les zones proches de la mer.",
  airport:
    "Centre-ville et avenue de Gabès : déplacez-vous à pied, via une navette urbaine ou en taxi individuel (compteur allumé)."
};

document.getElementById("dest").addEventListener("change", (e) => {
  document.getElementById("answer").textContent = tips[e.target.value] || "";
});
// JAVASCRIPT: AFFICHER LE LIEN DU RESTAURANT
document.querySelectorAll(".restaurant-select").forEach(function (select) {
  const idLien = select.dataset.link;
  const lien = document.getElementById(idLien);

  select.addEventListener("change", function () {
    if (select.value !== "") {
      lien.innerHTML =
        '<a href="' +
        select.value +
        '" target="_blank" rel="noopener">' +
        "Voir le restaurant sur Google Maps" +
        "</a>";
    } else {
      lien.innerHTML = "";
    }
  });
});