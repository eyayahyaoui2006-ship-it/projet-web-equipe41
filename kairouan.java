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

// Conseils par destination (Kairouan)
const tips = {
  sbs: "Grande Mosquée de Kairouan : rejoignez la médina à pied depuis le centre-ville, en taxi individuel (compteur allumé) ou via une navette locale vers le centre de Kairouan.",
  carthage:
    "Bassins des Aghlabides : prenez un taxi individuel (compteur allumé) ou une navette urbaine depuis le centre-ville ou la médina de Kairouan.",
  bardo:
    "Médina et Souks de Kairouan : accessibles facilement à pied depuis le centre-ville ou en taxi individuel jusqu'aux portes de la médina.",
  medina:
    "Zaouïa de Sidi Sahbi : prenez un taxi individuel (compteur allumé) ou une navette locale depuis le centre-ville de Kairouan.",
  airport:
    "Centre-ville et avenue de Kairouan : déplacez-vous à pied, via une navette urbaine ou en taxi individuel (compteur allumé)."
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