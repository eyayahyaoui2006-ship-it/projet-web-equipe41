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

// Conseils par destination (Kasserine)
const tips = {
  sbs: "Site archéologique de Sbeïtla : prenez le train SNCFT (ligne Tunis – Kasserine), un bus (SRTK / SNTRI) ou un louage depuis la station de louages de Kasserine en direction de Sbeïtla.",
  carthage:
    "Parc National du Djebel Chambi : rendez-vous au centre-ville de Kasserine puis prenez un taxi individuel ou un louage en direction du massif du Chambi.",
  bardo:
    "Site archéologique de Haïdra : prenez un bus (SRTK / SNTRI) ou un louage depuis Kasserine en direction de Thala / Haïdra, puis un taxi local jusqu'au site antique.",
  medina:
    "Vestiges romains de Cillium : rendez-vous aux abords de Kasserine Ville via une navette urbaine ou un taxi individuel.",
  airport:
    "Monts de Thala et Sbiba : prenez un bus (SRTK / SNTRI) ou un louage depuis la station de louages de Kasserine en direction de Thala ou Sbiba."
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