// Filtre par type de transport
const buttons = document.querySelectorAll(".tabs button");
const items = document.querySelectorAll(".item");
buttons.forEach((btn) => {
  btn.addEventListener("click", () => {
    buttons.forEach((b) => b.setAttribute("aria-pressed", b === btn));
    const f = btn.dataset.f;
    items.forEach((it) => {
      it.hidden = !(f === "all" || it.dataset.t === f);
    });
  });
});

// Conseils par destination (Ben Arous)
const tips = {
  sbs: "Parc National de Boukornine : prenez le train de la Banlieue Sud (SNCFT) jusqu'à la gare de Hammam Lif, puis marchez ou prenez un taxi vers l'entrée du parc.",
  carthage:
    "Hammam Lif et sa Corniche : prenez le train de la Banlieue Sud (SNCFT) jusqu'à Hammam Lif, ou un taxi collectif en direction de Hammam Lif.",
  bardo:
    "Plage d'Ezzahra : prenez le train de la Banlieue Sud (SNCFT) jusqu'à la gare d'Ezzahra, puis rejoignez la plage à pied.",
  medina:
    "Cité Olympique de Radès : prenez le train de la Banlieue Sud (SNCFT) jusqu'à Radès, un bus TRANSTU ou un taxi individuel.",
  airport:
    "Mornag et Djebel Ressas : prenez un bus TRANSTU ou un taxi collectif en direction de Mornag, puis un taxi local vers Djebel Ressas."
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