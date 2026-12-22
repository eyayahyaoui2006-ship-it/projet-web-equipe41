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

// Conseils par destination (Manouba)
const tips = {
  sbs: "Palais El Kobba : prenez une navette ou ligne urbaine, un bus TRANSTU, un taxi individuel ou un taxi collectif / louage vers le centre de la Manouba.",
  carthage:
    "Palais de la Rose : prenez un bus TRANSTU, une navette urbaine, un taxi individuel ou un taxi collectif vers la Manouba.",
  bardo:
    "Vallée de la Medjerda : prenez un bus TRANSTU, un louage ou un taxi vers les zones agricoles et les bords de la Medjerda dans le gouvernorat de la Manouba.",
  medina:
    "Mornaguia : prenez un bus TRANSTU, un louage ou un taxi collectif en direction de Mornaguia.",
  airport:
    "Jedeida : prenez un train SNCFT (ligne du Nord-Ouest / gare de Jedeida), un bus TRANSTU, un louage ou un taxi collectif en direction de Jedeida."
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