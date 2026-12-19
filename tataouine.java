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
    sbs: "Chenini (environ 15 km de Tataouine) : prenez un taxi ou un louage depuis Tataouine. Les liaisons sont peu fréquentes, mettez-vous d'accord sur le prix du retour.",
    carthage: "Douiret (environ 20 km de Tataouine) : prenez un taxi ou un louage depuis Tataouine. Renseignez-vous sur place pour les horaires et prévoyez le retour.",
    bardo: "Ksar Ouled Soltane (à une vingtaine de km de Tataouine) : le plus simple est le taxi, ou un chauffeur à la journée pour visiter aussi d'autres ksour.",
    medina: "Tataouine (≈ 490 km de Tunis, 7 h de route) : pas de bus direct, passez par Sfax. Vous pouvez aussi prendre le train jusqu'à Mahres puis un bus, ou voler jusqu'à Djerba.",
    airport: "Pour l'aéroport de Djerba-Zarzis, prenez un bus ou un taxi depuis Tataouine. Prévoyez une grande marge avant votre vol.",
    
  };
  document.getElementById("dest").addEventListener("change", e => {
    document.getElementById("answer").textContent = tips[e.target.value] || "";
  });
  <!-- JAVASCRIPT: AFFICHER LE LIEN DU RESTAURANT -->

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