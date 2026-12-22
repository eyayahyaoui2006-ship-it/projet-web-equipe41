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

// Conseils par destination (Gafsa)
const tips = {
  sbs: "Piscines Romaines et Médina de Gafsa : rendez-vous au centre-ville de Gafsa via une navette urbaine, un taxi individuel (compteur allumé) ou à pied pour explorer la médina et les bassins historiques.",
  carthage:
    "Gorges de Selja et Métlaoui : prenez le train SNCFT (ligne de Métlaoui) ou un bus (SRTG / SNTRI) ou un louage depuis la station de louages de Gafsa vers Métlaoui, puis un taxi local jusqu'aux gorges.",
  bardo:
    "Oasis de Gafsa : déplacez-vous au cœur de l'oasis à pied depuis la médina, en navette urbaine ou en taxi individuel.",
  medina:
    "Kasbah et Musée Archéologique de Gafsa : rejoignez le centre-ville de Gafsa en navette urbaine, en taxi individuel ou à pied.",
  airport:
    "Centre-ville et avenue de Gafsa : déplacez-vous à pied, via une navette urbaine ou en taxi individuel (compteur allumé)."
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