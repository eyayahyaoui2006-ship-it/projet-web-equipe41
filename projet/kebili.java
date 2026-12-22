// Conseils par destination (Kébili)
const tips = {
  sbs: "Palmeraie et Sources Thermales de Kébili : rejoignez la palmeraie à pied ou en calèche depuis le centre-ville de Kébili, en taxi individuel (compteur allumé) ou via une navette locale.",
  carthage:
    "Dunes de Douz et Grand Erg Oriental : rendez-vous à Douz en louage ou en bus régional (SRTG) depuis Kébili, puis poursuivez vers les dunes en excursion 4x4 ou à dos de dromadaire.",
  bardo:
    "Musée du Sahara de Douz : prenez un louage depuis la station de louages de Kébili ou un bus régional vers Douz, puis rejoignez le musée à pied ou en taxi individuel (compteur allumé).",
  medina:
    "Ksour Sahariens de Sabria : accessibles en voiture, via une excursion 4x4 au départ de Kébili ou Douz, ou en transport local selon l'itinéraire.",
  airport:
    "Centre-ville et marché de Kébili : déplacez-vous à pied dans le centre, en navette locale ou en taxi individuel (compteur allumé)."
};

const destSelect = document.getElementById("dest");
const answerEl = document.getElementById("answer");

if (destSelect && answerEl) {
  destSelect.addEventListener("change", (e) => {
    answerEl.textContent = tips[e.target.value] || "";
  });
}

// Filtrage des moyens de transport
const filterButtons = document.querySelectorAll(".tabs button");
const transportItems = document.querySelectorAll("#list .item");

filterButtons.forEach((btn) => {
  btn.addEventListener("click", () => {
    const filter = btn.dataset.f;

    filterButtons.forEach((b) => {
      b.setAttribute("aria-pressed", b === btn ? "true" : "false");
    });

    transportItems.forEach((item) => {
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