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

  // Conseils par destination (Sidi Bouzid)
const tips = {
  sbs: "Parc National de Bouhedma : prenez le train SNCFT jusqu'à Mezzouna / Meknassy, ou un bus (SRTSB / SNTRI) ou louage depuis Sidi Bouzid vers Mezzouna, puis un taxi local jusqu'au parc.",
  carthage:
    "Djebel Mghilla : prenez un bus (SRTSB) ou un louage depuis la station de louages de Sidi Bouzid en direction de Jilma / Sbeïtla, puis un taxi local vers le massif.",
  bardo:
    "Oasis de Sidi Ali Ben Aoun : prenez un bus (SRTSB) ou un louage depuis Sidi Bouzid en direction de Sidi Ali Ben Aoun.",
  medina:
    "Vestiges de Lessouda et Bir El Hafey : prenez un bus (SRTSB) ou un louage depuis Sidi Bouzid en direction de Bir El Hafey.",
  airport:
    "Centre-ville et marché de Sidi Bouzid : déplacez-vous via une navette urbaine, un taxi individuel (compteur allumé) ou à pied."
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