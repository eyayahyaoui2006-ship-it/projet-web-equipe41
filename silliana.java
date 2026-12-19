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
    sbs: "Makthar (≈ 160 km de Tunis, 2 h 30 en voiture) : prenez un louage à Bab Saadoun en demandant « Makthar ? ». Sinon, allez d'abord à Siliana puis prenez un louage ou un taxi vers Makthar.",
    carthage: "Kesra : allez d'abord à Siliana ou à Makthar, puis prenez un louage ou un taxi vers Kesra. Les liaisons sont rares, partez tôt et prévoyez le retour.",
    bardo: "Bargou : allez d'abord à Siliana (louage à Bab Saadoun), puis prenez un louage ou un taxi vers Bargou. Renseignez-vous sur place pour les horaires.",
    medina: "Siliana (≈ 130 km de Tunis, 2 h) : prenez un louage à Bab Saadoun, ou un bus à la gare routière de Tunis. Le train va jusqu'à Sidi Bou Rouis, puis il faut un taxi.",
    airport: "Depuis Siliana, prenez un louage vers Tunis (Bab Saadoun), puis un taxi ou un bus jusqu'à l'aéroport. Prévoyez une grande marge avant votre vol.",
    sousse: "Depuis Siliana, prenez un bus vers Kairouan puis vers Sousse, ou rejoignez Tunis et prenez le train. Vérifiez les horaires avant de partir."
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