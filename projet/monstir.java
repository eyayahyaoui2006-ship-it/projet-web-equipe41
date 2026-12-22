// Filtre par type de transport
const buttons = document.querySelectorAll(".tabs button");
const items = document.querySelectorAll("#list .item");

buttons.forEach((btn) => {
  btn.addEventListener("click", () => {
    const f = btn.dataset.f;

    buttons.forEach((b) => {
      b.setAttribute("aria-pressed", b === btn ? "true" : "false");
    });

    items.forEach((it) => {
      it.hidden = !(f === "all" || it.dataset.t === f);
    });
  });
});

// Conseils par destination (Monastir)
const tips = {
  sbs: "Ribat de Monastir : rejoignez le Ribat à pied depuis le centre-ville ou la marina, en taxi individuel (compteur allumé) ou via une navette urbaine.",
  carthage:
    "Marina et Port de Monastir : accédez à la marina à pied depuis le Ribat ou le centre-ville, en taxi individuel (compteur allumé), en navette locale ou via le métro du Sahel (gare de la Marina).",
  bardo:
    "Plages et Corniche de Monastir : déplacez-vous à pied le long du front de mer, en taxi individuel (compteur allumé) ou via une navette urbaine depuis Monastir Ville.",
  medina:
    "Mausolée Habib Bourguiba : rejoignez l'esplanade à pied depuis la presqu'île / la marina ou prenez un taxi individuel (compteur allumé).",
  airport:
    "Centre-ville et avenue de Monastir : déplacez-vous à pied, via une navette urbaine ou en taxi individuel (compteur allumé)."
};

const destSelect = document.getElementById("dest");
const answerEl = document.getElementById("answer");

if (destSelect && answerEl) {
  destSelect.addEventListener("change", (e) => {
    answerEl.textContent = tips[e.target.value] || "";
  });
}

// Afficher le lien Google Maps du restaurant sélectionné
document.querySelectorAll(".restaurant-select").forEach((select) => {
  const idLien = select.dataset.link;
  const lien = document.getElementById(idLien);

  if (lien) {
    select.addEventListener("change", () => {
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
  }
});