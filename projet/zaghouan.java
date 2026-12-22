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

 // Conseils par destination (Zaghouan)
const tips = {
  sbs: "Temple des Eaux : prenez un taxi individuel ou une ligne urbaine locale vers les hauteurs de Zaghouan, puis marchez jusqu'au site.",
  carthage:
    "Village de Zriba Olia : prenez un bus (SRTGN / SNTRI) ou un louage depuis la station de louages de Zaghouan vers Zriba, puis un taxi local vers le village.",
  bardo:
    "Parc National du Djebel Zaghouan : prenez un taxi individuel ou un transport local vers Djebel Zaghouan.",
  medina:
    "Thuburbo Majus : prenez un train régional SNCFT (ligne Tunis – Bir Mcherga – El Fahs), un bus ou un louage vers El Fahs, puis un taxi jusqu'au site archéologique.",
  airport:
    "Médina de Zaghouan : prenez une ligne urbaine locale ou un taxi individuel vers le centre-ville de Zaghouan."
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