/* =====================================================
   script.js : tout le JavaScript du site
   ===================================================== */

const REGIONS = [
  "Nord-Est",
  "Nord-Ouest",
  "Centre-Est",
  "Centre-Ouest",
  "Sud-Est",
  "Sud-Ouest"
];

const GOUVERNORATS = [
  { nom: "Tunis",       ar: "تونس",       icone: "🏛️", region: 0, info: "Capitale, médina classée à l’UNESCO" },
  { nom: "Ariana",      ar: "أريانة",      icone: "🌹", region: 0, info: "Ville des roses" },
  { nom: "Ben Arous",   ar: "بن عروس",    icone: "🏭", region: 0, info: "Pôle industriel du Grand Tunis" },
  { nom: "Manouba",     ar: "منوبة",      icone: "🎓", region: 0, info: "Pôle universitaire et agricole" },
  { nom: "Nabeul",      ar: "نابل",       icone: "🏺", region: 0, info: "Poterie, fleurs d’oranger, Cap Bon" },
  { nom: "Zaghouan",    ar: "زغوان",      icone: "💧", region: 0, info: "Temple des Eaux et aqueduc romain" },
  { nom: "Bizerte",     ar: "بنزرت",      icone: "⚓", region: 0, info: "Port le plus au nord de l’Afrique" },
  { nom: "Béja",        ar: "باجة",       icone: "🌾", region: 1, info: "Grenier à blé de la Tunisie" },
  { nom: "Jendouba",    ar: "جندوبة",     icone: "🌲", region: 1, info: "Forêts d’Aïn Draham, site de Bulla Regia" },
  { nom: "Le Kef",      ar: "الكاف",      icone: "🏰", region: 1, info: "Kasbah et patrimoine historique" },
  { nom: "Siliana",     ar: "سليانة",     icone: "🫒", region: 1, info: "Oliviers et site de Makthar" },
  { nom: "Sousse",      ar: "سوسة",       icone: "🏖️", region: 2, info: "Perle du Sahel, médina et plages" },
  { nom: "Monastir",    ar: "المنستير",   icone: "🏯", region: 2, info: "Ribat et mausolée Bourguiba" },
  { nom: "Mahdia",      ar: "المهدية",    icone: "🐟", region: 2, info: "Pêche, tissage, ancienne capitale fatimide" },
  { nom: "Sfax",        ar: "صفاقس",      icone: "🫒", region: 2, info: "Capitale économique du sud, huile d’olive" },
  { nom: "Kairouan",    ar: "القيروان",   icone: "🕌", region: 3, info: "Quatrième ville sainte de l’islam" },
  { nom: "Kasserine",   ar: "القصرين",    icone: "⛰️", region: 3, info: "Jebel Chaambi, plus haut sommet du pays" },
  { nom: "Sidi Bouzid", ar: "سيدي بوزيد", icone: "🍅", region: 3, info: "Grande région agricole" },
  { nom: "Gabès",       ar: "قابس",       icone: "🌴", region: 4, info: "Seule oasis maritime d’Afrique" },
  { nom: "Médenine",    ar: "مدنين",      icone: "🏝️", region: 4, info: "Île de Djerba et ksour" },
  { nom: "Tataouine",   ar: "تطاوين",     icone: "🏜️", region: 4, info: "Ksour berbères et désert" },
  { nom: "Gafsa",       ar: "قفصة",       icone: "⛏️", region: 5, info: "Bassin minier des phosphates" },
  { nom: "Tozeur",      ar: "توزر",       icone: "🌴", region: 5, info: "Palmeraies et dattes Deglet Nour" },
  { nom: "Kébili",      ar: "قبلي",       icone: "🐪", region: 5, info: "Porte du Sahara, Douz" }
];

/* ============ FONCTIONS COMMUNES ============ */

function nettoyerTexte(nom, separateurEspace) {
  return nom
    .toLowerCase()
    .normalize("NFD")
    .replace(/[\u0300-\u036f]/g, "")
    .replace(/\s+/g, separateurEspace);
}

function creerId(nom) {
  return nettoyerTexte(nom, "-");
}

function lienPage(nom) {
  return nettoyerTexte(nom, "_") + ".html";
}

/* ============ CARTE INTERACTIVE (index.html) ============ */

function initialiserCarte() {
  const svg = document.getElementById("svg");
  const groupeZones = document.getElementById("cells");
  const groupeIcones = document.getElementById("pins");
  const liste = document.getElementById("sel");
  const fiche = document.getElementById("card");
  const caseNoms = document.getElementById("tg");
  const legende = document.getElementById("legend");
  const zones = document.querySelectorAll(".cell");
  const icones = document.querySelectorAll(".pin");

  function choisir(index) {
    GOUVERNORATS.forEach((g, k) => {
      const actif = k === index;
      zones[k].setAttribute("class", `cell r${g.region}${actif ? " on" : ""}`);
      icones[k].setAttribute("class", `pin${actif ? " on" : ""}`);
    });

    groupeZones.appendChild(zones[index]);
    groupeIcones.appendChild(icones[index]);
    liste.value = index;

    const g = GOUVERNORATS[index];
    fiche.innerHTML = `
      <div class="big">${g.icone}</div>
      <h3>${g.nom}</h3>
      <div class="ar" dir="rtl">${g.ar}</div>
      <div class="row"><b>Chef-lieu :</b> ${g.nom}</div>
      <div class="row"><b>Région :</b> <span class="chip r${g.region}">${REGIONS[g.region]}</span></div>
      <div class="row"><b>À savoir :</b> ${g.info}</div>
      <a class="lien" href="${lienPage(g.nom)}">Voir la page →</a>
    `;
  }

  GOUVERNORATS.forEach((g, i) => {
    zones[i].addEventListener("click", () => choisir(i));
    icones[i].addEventListener("click", () => choisir(i));
    icones[i].addEventListener("keydown", (e) => {
      if (e.key === "Enter" || e.key === " ") {
        e.preventDefault();
        choisir(i);
      }
    });
    liste.insertAdjacentHTML("beforeend", `<option value="${i}">${g.nom}</option>`);
  });

  liste.addEventListener("change", () => {
    if (liste.value !== "") choisir(Number(liste.value));
  });

  caseNoms.addEventListener("change", () => {
    svg.setAttribute("class", caseNoms.checked ? "names" : "");
  });

  REGIONS.forEach((nomRegion, i) => {
    legende.insertAdjacentHTML("beforeend", `<span><i class="z${i}"></i>${nomRegion}</span>`);
  });
}

/* ============ LISTE DES GOUVERNORATS (gouvernorats.html) ============ */

function afficherListe() {
  const conteneur = document.getElementById("listeGouv");
  const recherche = document.getElementById("recherche").value.toLowerCase().trim();
  const regionChoisie = document.getElementById("filtreRegion").value;

  const filtres = GOUVERNORATS.filter((g) => {
    const matchNom = recherche === "" || g.nom.toLowerCase().includes(recherche);
    const matchRegion = regionChoisie === "" || g.region === Number(regionChoisie);
    return matchNom && matchRegion;
  });

  conteneur.innerHTML = filtres
    .map((g) => `
      <article class="carte-service" id="${creerId(g.nom)}">
        <p class="icone">${g.icone}</p>
        <h2>${g.nom}</h2>
        <p class="ar" dir="rtl">${g.ar}</p>
        <p><span class="chip r${g.region}">${REGIONS[g.region]}</span></p>
        <p>${g.info}</p>
      </article>
    `)
    .join("");

  document.getElementById("compteur").textContent = `${filtres.length} gouvernorat(s) affiché(s)`;
}

function initialiserListe() {
  const filtre = document.getElementById("filtreRegion");
  REGIONS.forEach((nomRegion, i) => {
    filtre.insertAdjacentHTML("beforeend", `<option value="${i}">${nomRegion}</option>`);
  });

  document.getElementById("recherche").addEventListener("input", afficherListe);
  filtre.addEventListener("change", afficherListe);
  afficherListe();

  if (window.location.hash) {
    const cible = document.getElementById(window.location.hash.slice(1));
    if (cible) cible.scrollIntoView();
  }
}

/* ============ FORMULAIRE DE CONTACT (contact.html) ============ */

function afficherResultat(idChamp, idErreur, valide, message) {
  document.getElementById(idErreur).textContent = valide ? "" : message;
  document.getElementById(idChamp).className = valide ? "valide" : "invalide";
}

function nomValide(valeur) {
  return valeur.length >= 3 && /^[\p{L} -]+$/u.test(valeur);
}

function verifierNom() {
  const nomOk = nomValide(document.getElementById("nom").value.trim());
  const prenomOk = nomValide(document.getElementById("prenom").value.trim());
  afficherResultat("nom", "erreurNom", nomOk, "Nom invalide : 3 lettres minimum, sans chiffres.");
  afficherResultat("prenom", "erreurPrenom", prenomOk, "Prénom invalide : 3 lettres minimum, sans chiffres.");
  return nomOk && prenomOk;
}

function verifierEmail() {
  const email = document.getElementById("email").value.trim();
  const ok = /^[^\s@]+@[^\s@]+\.[^\s@]+$/.test(email);
  afficherResultat("email", "erreurEmail", ok, "Adresse e-mail invalide (exemple@site.com).");
  return ok;
}

function verifierTelephone() {
  const tel = document.getElementById("telephone").value.trim();
  const ok = /^\d{8}$/.test(tel);
  afficherResultat("telephone", "erreurTelephone", ok, "Le numéro doit contenir exactement 8 chiffres.");
  return ok;
}

function verifierDate() {
  const valeur = document.getElementById("naissance").value;
  let ok = true;
  let message = "";

  if (!valeur) {
    ok = false;
    message = "Choisissez votre date de naissance.";
  } else if (new Date(valeur) > new Date()) {
    ok = false;
    message = "La date ne peut pas être dans le futur.";
  }

  afficherResultat("naissance", "erreurNaissance", ok, message);
  return ok;
}

function getValeursCoches(nomChamp) {
  return Array.from(document.getElementsByName(nomChamp))
    .filter((input) => input.checked)
    .map((input) => input.value);
}

function verifierGenre() {
  const ok = getValeursCoches("genre").length > 0;
  document.getElementById("erreurGenre").textContent = ok ? "" : "Choisissez un genre.";
  return ok;
}

function verifierInterets() {
  const ok = getValeursCoches("interets").length > 0;
  document.getElementById("erreurInterets").textContent = ok ? "" : "Cochez au moins un centre d'intérêt.";
  return ok;
}

function verifierMessage() {
  const longueur = document.getElementById("message").value.trim().length;
  const ok = longueur >= 10 && longueur <= 300;
  afficherResultat(
    "message",
    "erreurMessage",
    ok,
    `Le message doit contenir entre 10 et 300 caractères (${longueur} actuellement).`
  );
  return ok;
}

function afficherDansTableau() {
  const tableau = document.getElementById("tableResultats");
  const ligne = tableau.insertRow(-1);

  const genre = getValeursCoches("genre")[0] || "";
  const interets = getValeursCoches("interets").join(", ");

  const valeurs = [
    document.getElementById("nom").value.trim(),
    document.getElementById("prenom").value.trim(),
    document.getElementById("email").value.trim(),
    document.getElementById("telephone").value.trim(),
    document.getElementById("naissance").value,
    genre,
    interets,
    document.getElementById("message").value.trim()
  ];

  valeurs.forEach((val, idx) => {
    ligne.insertCell(idx).textContent = val;
  });

  const celluleAction = ligne.insertCell(valeurs.length);
  const boutonSupprimer = document.createElement("button");
  boutonSupprimer.type = "button";
  boutonSupprimer.className = "bouton danger";
  boutonSupprimer.textContent = "Supprimer";
  boutonSupprimer.addEventListener("click", () => {
    tableau.deleteRow(ligne.sectionRowIndex);
  });
  celluleAction.appendChild(boutonSupprimer);
}

function viderFormulaire() {
  document.getElementById("formContact").reset();

  ["nom", "prenom", "email", "telephone", "naissance", "message"].forEach((id) => {
    document.getElementById(id).className = "";
  });

  ["Nom", "Prenom", "Email", "Telephone", "Naissance", "Genre", "Interets", "Message"].forEach((champ) => {
    document.getElementById(`erreur${champ}`).textContent = "";
  });
}

function validerFormulaire(event) {
  event.preventDefault();

  const validations = [
    verifierNom(),
    verifierEmail(),
    verifierTelephone(),
    verifierDate(),
    verifierGenre(),
    verifierInterets(),
    verifierMessage()
  ];

  if (validations.every(Boolean)) {
    afficherDansTableau();
    viderFormulaire();
    document.getElementById("succes").textContent = "Message ajouté au tableau.";
  } else {
    document.getElementById("succes").textContent = "";
  }
}

function initialiserFormulaire() {
  document.getElementById("formContact").addEventListener("submit", validerFormulaire);
  document.getElementById("btnVider").addEventListener("click", viderFormulaire);

  ["nom", "prenom"].forEach((id) => document.getElementById(id).addEventListener("blur", verifierNom));
  document.getElementById("email").addEventListener("blur", verifierEmail);
  document.getElementById("telephone").addEventListener("blur", verifierTelephone);
  document.getElementById("naissance").addEventListener("blur", verifierDate);
  document.getElementById("message").addEventListener("blur", verifierMessage);
}

/* ============ DÉMARRAGE ============ */

if (document.getElementById("svg")) initialiserCarte();
if (document.getElementById("listeGouv")) initialiserListe();
if (document.getElementById("formContact")) initialiserFormulaire();
