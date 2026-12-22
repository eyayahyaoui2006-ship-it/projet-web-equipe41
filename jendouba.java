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

// Conseils par destination (Jendouba)
const tips = {
  sbs: "Site archéologique de Bulla Regia : rendez-vous au centre-ville de Jendouba puis prenez un taxi individuel ou un louage en direction de Bulla Regia.",
  carthage:
    "Tabarka et ses Aiguilles : prenez un bus (SRTJ / SNTRI) ou un louage depuis la station de louages de Jendouba en direction de Tabarka.",
  bardo:
    "Aïn Draham et Khroumirie : prenez un bus (SRTJ / SNTRI) ou un louage depuis Jendouba vers Aïn Draham, puis un taxi local ou la marche pour explorer la Khroumirie.",
  medina:
    "Site archéologique de Chemtou : prenez un bus ou un louage en direction de Chemtou / Fernana depuis Jendouba, puis un taxi local jusqu'au site.",
  airport:
    "Barrage de Beni Mtir : prenez un bus ou un louage vers Aïn Draham / Fernana depuis Jendouba, puis un taxi individuel jusqu'au barrage."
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