// Conseils par destination (Médenine)
const tips = {
  sbs: "Les Ksour de Médenine : situés au centre-ville de Médenine, accessibles à pied depuis la station de louages ou en taxi individuel (compteur allumé).",
  carthage:
    "L'Île de Djerba (Houmt Souk / Djerbahood) : rejoignez Houmt Souk ou Midoun en louage ou en bus régional (SRTM) via la chaussée romaine d'El Kantara, ou traversez par le bac entre Jorf et Ajim.",
  bardo:
    "Ksar Hallouf et Béni Khedache : prenez un louage depuis la station de louages de Médenine vers Béni Khedache, puis un transport local ou un véhicule jusqu'à Ksar Hallouf.",
  medina:
    "Les Plages de Zarzis : accessibles directement en louage ou en bus régional (SRTM) depuis Médenine, puis en taxi individuel (compteur allumé) vers la zone touristique.",
  airport:
    "La Lagune de Bou Ghrara et El Kantara : accessible en voiture, en taxi individuel ou en empruntant les louages et bus reliant Médenine ou Zarzis à Djerba via la chaussée romaine."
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