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

// Conseils par destination (Le Kef)
const tips = {
  sbs: "Kasbah et Médina du Kef : rendez-vous au centre-ville du Kef via une navette ou liaison urbaine, un taxi individuel ou à pied pour explorer la médina et monter vers la Kasbah.",
  carthage:
    "Table de Jugurtha : prenez un bus (SRTJK / SNTRI) ou un louage depuis la station de louages du Kef en direction de Kalaat Senan / Tajerouine, puis un taxi local jusqu'au site.",
  bardo:
    "Sites historiques du Kef : déplacez-vous au centre-ville du Kef à pied, en navette urbaine ou en taxi individuel pour rejoindre les monuments et sites de la vieille ville.",
  medina:
    "Musée des Arts et Traditions Populaires : rendez-vous au centre-ville du Kef en navette urbaine, taxi individuel ou à pied.",
  airport:
    "Sakiet Sidi Youssef : prenez un bus (SRTJK / SNTRI) ou un louage depuis la station de louages du Kef en direction de Sakiet Sidi Youssef, ou un taxi individuel."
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