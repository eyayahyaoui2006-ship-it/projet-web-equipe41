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

// Conseils par destination (Sousse)
const tips = {
  sbs: "Médina et Ribat de Sousse : rejoignez la médina à pied depuis le centre-ville ou la corniche, en taxi individuel (compteur allumé) ou via une navette urbaine vers Sousse Ville.",
  carthage:
    "Port El Kantaoui : prenez un taxi individuel (compteur allumé), une navette locale ou un bus (SRS) depuis le centre-ville de Sousse en direction de Port El Kantaoui.",
  bardo:
    "Corniche et Plages de Sousse : déplacez-vous à pied le long du front de mer, en taxi individuel (compteur allumé) ou via une navette urbaine depuis le centre-ville.",
  medina:
    "Musée Archéologique de Sousse : rejoignez la Kasbah à pied depuis la médina ou le centre-ville, ou prenez un taxi individuel (compteur allumé).",
  airport:
    "Centre-ville et avenue de Sousse : déplacez-vous à pied, via une navette urbaine ou en taxi individuel (compteur allumé)."
};

document.getElementById("dest").addEventListener("change", (e) => {
  document.getElementById("answer").textContent = tips[e.target.value] || "";
});

// Filtrage des moyens de transport
document.querySelectorAll(".tabs button").forEach((btn) => {
  btn.addEventListener("click", () => {
    const filter = btn.dataset.f;

    document.querySelectorAll(".tabs button").forEach((b) => {
      b.setAttribute("aria-pressed", b === btn ? "true" : "false");
    });

    document.querySelectorAll("#list .item").forEach((item) => {
      if (filter === "all" || item.dataset.t === filter) {
        item.style.display = "";
      } else {
        item.style.display = "none";
      }
    });
  });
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