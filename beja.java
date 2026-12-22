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

  const selectDest = document.getElementById("dest");
const answer = document.getElementById("answer");

selectDest.addEventListener("change", function () {
  if (selectDest.value === "sbs") {
    answer.textContent =
      "Site archéologique de Dougga : prenez un louage ou un bus SRTB depuis Béja vers Téboursouk, puis un taxi jusqu'au site de Dougga.";
  } else if (selectDest.value === "carthage") {
    answer.textContent =
      "Ville andalouse de Testour : prenez un bus SRTB depuis la gare routière ou un louage depuis la station de louages de Béja vers Testour.";
  } else if (selectDest.value === "bardo") {
    answer.textContent =
      "Barrage de Sidi Salem : prenez un louage ou un bus SRTB jusqu'à Testour, puis un taxi local jusqu'au barrage.";
  } else if (selectDest.value === "medina") {
    answer.textContent =
      "Kasbah de Béja : prenez un taxi individuel ou une ligne urbaine SRTB vers le centre-ville de Béja.";
  } else if (selectDest.value === "airport") {
    answer.textContent =
      "Plage de Zouaraa (Nefza) : prenez un bus SRTB ou un louage vers Nefza, puis un taxi jusqu'à la plage de Zouaraa.";
  } else {
    answer.textContent = "";
  }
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
