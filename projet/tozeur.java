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

// Conseils par destination (Tozeur)
const tips = {
  sbs: "Palmeraie et Médina Ouled El Hadef : rejoignez la médina à pied depuis le centre-ville de Tozeur, en taxi individuel (compteur allumé) ou optez pour une balade en calèche dans la palmeraie.",
  carthage:
    "Chott el-Jérid : accessible en voiture, via une excursion 4x4 organisée depuis Tozeur, ou en bus / louage empruntant la route vers Kébili et Douz.",
  bardo:
    "Oasis de Montagne (Chebika, Tamerza et Midès) : prenez un louage depuis la station de louages de Tozeur, un bus régional (SRTG) vers Tamerza ou réservez une excursion en 4x4.",
  medina:
    "Ong Jmel et Décor Star Wars : l'accès se fait à travers les pistes sablonneuses uniquement en 4x4 avec chauffeur ou via une excursion au départ de Tozeur ou Nefta.",
  airport:
    "La Corbeille de Nefta : prenez un louage depuis la station de louages de Tozeur (environ 20 min de trajet) ou un bus régional (SRTG) en direction de Nefta."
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

// JAVASCRIPT: FILTRER LES MOYENS DE TRANSPORT (.tabs)
document.querySelectorAll(".tabs button").forEach((btn) => {
  btn.addEventListener("click", () => {
    document
      .querySelectorAll(".tabs button")
      .forEach((b) => b.setAttribute("aria-pressed", "false"));
    btn.setAttribute("aria-pressed", "true");

    const filter = btn.dataset.f;
    document.querySelectorAll("#list .item").forEach((item) => {
      if (filter === "all" || item.dataset.t === filter) {
        item.style.display = "";
      } else {
        item.style.display = "none";
      }
    });
  });
});