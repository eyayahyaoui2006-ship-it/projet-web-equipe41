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



// Conseils par destination à l'Ariana
const tips = {
  sbs: "Prenez le métro léger (Ligne 2), un bus TRANSTU, un taxi individuel ou un taxi collectif vers le centre-ville de l'Ariana pour rejoindre le Parc Bir Hassan.",
  carthage:
    "Prenez un bus TRANSTU (ligne vers Raoued), un taxi individuel ou un taxi collectif en direction de la plage et du port de Raoued.",
  bardo:
    "Prenez un bus TRANSTU ou un taxi collectif / louage en direction de Kalâat el-Andalous.",
  medina:
    "Prenez un bus TRANSTU, un taxi collectif ou un taxi individuel vers la localité de Sidi Thabet.",
  airport:
    "Prenez un taxi individuel, un taxi collectif ou un bus TRANSTU desservant La Soukra et Ennasr."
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