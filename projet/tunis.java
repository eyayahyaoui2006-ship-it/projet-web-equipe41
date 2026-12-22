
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

  // Conseils par destination
  const tips = {
    sbs: "Prenez le TGM à Tunis Marine, direction La Marsa, et descendez à Sidi Bou Saïd.",
    carthage: "Prenez le TGM à Tunis Marine. Plusieurs stations Carthage sont proches des sites antiques.",
    bardo: "Prenez le métro léger depuis Place de Barcelone vers la station Bardo.",
    medina: "Descendez à Tunis Marine ou Place de Barcelone, puis marchez jusqu'à la médina.",
    airport: "Prenez le bus depuis le centre ou un taxi jaune (compteur allumé).",
    sousse: "Prenez le train à la Gare de Tunis, ou un louage à la station Moncef Bey."
  };
  document.getElementById("dest").addEventListener("change", e => {
    document.getElementById("answer").textContent = tips[e.target.value] || "";
  });<!-- JAVASCRIPT: AFFICHER LE LIEN DU RESTAURANT -->

    document.querySelectorAll(".restaurant-select").forEach(function(select) {

        const idLien = select.dataset.link;
        const lien = document.getElementById(idLien);

        select.addEventListener("change", function() {

            if (select.value !== "") {

                lien.innerHTML =
                    '<a href="' + select.value + '" target="_blank" rel="noopener">' +
                    'Voir le restaurant sur Google Maps' +
                    '</a>';

            } else {

                lien.innerHTML = "";

            }

        });

    });