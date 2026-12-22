// Conseils par destination (Monastir)
      const tips = {
        sbs: "Ribat de Monastir : rejoignez le Ribat à pied depuis le centre-ville ou la marina, en taxi individuel (compteur allumé) ou via une navette urbaine.",
        carthage:
          "Marina et Port de Monastir : rendez-vous à la marina à pied depuis le centre-ville ou le Ribat, via le Métro du Sahel (gare de la Marina), en navette ou en taxi individuel (compteur allumé).",
        bardo:
          "Plages et Corniche de Monastir : accédez au front de mer et aux plages à pied depuis la corniche, en navette urbaine ou en taxi individuel (compteur allumé).",
        medina:
          "Mausolée Habib Bourguiba : rejoignez le mausolée à pied le long du front de mer / de la presqu'île, en taxi individuel (compteur allumé) ou en navette locale.",
        airport:
          "Centre-ville et avenue de Monastir : déplacez-vous à pied dans le centre, en navette urbaine, en Métro du Sahel ou en taxi individuel (compteur allumé)."
      };

      const destSelect = document.getElementById("dest");
      const answerEl = document.getElementById("answer");

      if (destSelect && answerEl) {
        destSelect.addEventListener("change", (e) => {
          answerEl.textContent = tips[e.target.value] || "";
        });
      }

      // Filtrage des moyens de transport
      const filterButtons = document.querySelectorAll(".tabs button");
      const transportItems = document.querySelectorAll("#list .item");

      filterButtons.forEach((btn) => {
        btn.addEventListener("click", () => {
          const filter = btn.dataset.f;

          filterButtons.forEach((b) => {
            b.setAttribute("aria-pressed", b === btn ? "true" : "false");
          });

          transportItems.forEach((item) => {
            if (filter === "all" || item.dataset.t === filter) {
              item.style.display = "";
            } else {
              item.style.display = "none";
            }
          });
        });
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