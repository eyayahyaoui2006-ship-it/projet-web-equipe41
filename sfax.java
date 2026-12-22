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
// Conseils par destination (Sfax)
const tips = {
  sbs: "Médina et Remparts de Sfax : rejoignez Bab Diwan et la médina à pied depuis le centre-ville, en taxi individuel (compteur allumé) ou via une navette urbaine.",
  carthage:
    "Îles Kerkennah : rendez-vous au port / embarcadère de Sfax en taxi individuel (compteur allumé) ou en navette locale, puis prenez le ferry (SONODEEP) vers Kerkennah.",
  bardo:
    "Dar Jellouli et Musée : accédez au cœur de la médina à pied depuis Bab Diwan ou en taxi individuel (compteur allumé) jusqu'aux abords de la médina.",
  medina:
    "Kasbah et Fort de Sfax : rejoignez le fort à pied depuis la médina ou le centre-ville, ou prenez un taxi individuel (compteur allumé).",
  airport:
    "Centre-ville et avenue de Sfax : déplacez-vous à pied, via une navette urbaine ou en taxi individuel (compteur allumé)."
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
