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

 // Conseils par destination (Nabeul)
const tips = {
  sbs: "Ateliers de poterie et souk de Nabeul : rendez-vous au centre de Nabeul via une navette ou ligne urbaine, un bus (SRTCN / SNTRI), un taxi individuel ou un louage.",
  carthage:
    "Médina et fort de Hammamet : prenez le train SNCFT (ligne Tunis – Grombalia – Nabeul) jusqu'à Hammamet, un bus, un louage ou un taxi individuel.",
  bardo:
    "Fort de Kélibia : prenez un bus (SRTCN / SNTRI) ou un louage depuis la station de louages de Nabeul en direction de Kélibia, puis un taxi ou la marche jusqu'au fort.",
  medina:
    "Site punique de Kerkouane : prenez un bus ou un louage en direction de Kélibia / El Haouaria, puis un taxi local jusqu'au site archéologique.",
  airport:
    "El Haouaria et Cap Bon : prenez un bus (SRTCN / SNTRI) ou un louage vers El Haouaria depuis Nabeul, ou un taxi individuel."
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