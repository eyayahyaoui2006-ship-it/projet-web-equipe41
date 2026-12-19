
      /* ============ 1. LES DONNÉES ============ */

      // Les 6 régions (region = 0 à 5 dans la liste d'en dessous)
      let regions = [
        "Nord-Est",
        "Nord-Ouest",
        "Centre-Est",
        "Centre-Ouest",
        "Sud-Est",
        "Sud-Ouest",
      ];

      // Un objet par gouvernorat, dans le MÊME ORDRE que les zones (<path>) et les icônes (<g class="pin">) de index.html
      let gouvernorats = [
        {
          nom: "Tunis",
          ar: "تونس",
          icone: "🏛️",
          region: 0,
          info: "Capitale, médina classée à l’UNESCO",
        },
        {
          nom: "Ariana",
          ar: "أريانة",
          icone: "🌹",
          region: 0,
          info: "Ville des roses",
        },
        {
          nom: "Ben Arous",
          ar: "بن عروس",
          icone: "🏭",
          region: 0,
          info: "Pôle industriel du Grand Tunis",
        },
        {
          nom: "Manouba",
          ar: "منوبة",
          icone: "🎓",
          region: 0,
          info: "Pôle universitaire et agricole",
        },
        {
          nom: "Nabeul",
          ar: "نابل",
          icone: "🏺",
          region: 0,
          info: "Poterie, fleurs d’oranger, Cap Bon",
        },
        {
          nom: "Zaghouan",
          ar: "زغوان",
          icone: "💧",
          region: 0,
          info: "Temple des Eaux et aqueduc romain",
        },
        {
          nom: "Bizerte",
          ar: "بنزرت",
          icone: "⚓",
          region: 0,
          info: "Port le plus au nord de l’Afrique",
        },
        {
          nom: "Béja",
          ar: "باجة",
          icone: "🌾",
          region: 1,
          info: "Grenier à blé de la Tunisie",
        },
        {
          nom: "Jendouba",
          ar: "جندوبة",
          icone: "🌲",
          region: 1,
          info: "Forêts d’Aïn Draham, site de Bulla Regia",
        },
        {
          nom: "Le Kef",
          ar: "الكاف",
          icone: "🏰",
          region: 1,
          info: "Kasbah et patrimoine historique",
        },
        {
          nom: "Siliana",
          ar: "سليانة",
          icone: "🫒",
          region: 1,
          info: "Oliviers et site de Makthar",
        },
        {
          nom: "Sousse",
          ar: "سوسة",
          icone: "🏖️",
          region: 2,
          info: "Perle du Sahel, médina et plages",
        },
        {
          nom: "Monastir",
          ar: "المنستير",
          icone: "🏯",
          region: 2,
          info: "Ribat et mausolée Bourguiba",
        },
        {
          nom: "Mahdia",
          ar: "المهدية",
          icone: "🐟",
          region: 2,
          info: "Pêche, tissage, ancienne capitale fatimide",
        },
        {
          nom: "Sfax",
          ar: "صفاقس",
          icone: "🫒",
          region: 2,
          info: "Capitale économique du sud, huile d’olive",
        },
        {
          nom: "Kairouan",
          ar: "القيروان",
          icone: "🕌",
          region: 3,
          info: "Quatrième ville sainte de l’islam",
        },
        {
          nom: "Kasserine",
          ar: "القصرين",
          icone: "⛰️",
          region: 3,
          info: "Jebel Chaambi, plus haut sommet du pays",
        },
        {
          nom: "Sidi Bouzid",
          ar: "سيدي بوزيد",
          icone: "🍅",
          region: 3,
          info: "Grande région agricole",
        },
        {
          nom: "Gabès",
          ar: "قابس",
          icone: "🌴",
          region: 4,
          info: "Seule oasis maritime d’Afrique",
        },
        {
          nom: "Médenine",
          ar: "مدنين",
          icone: "🏝️",
          region: 4,
          info: "Île de Djerba et ksour",
        },
        {
          nom: "Tataouine",
          ar: "تطاوين",
          icone: "🏜️",
          region: 4,
          info: "Ksour berbères et désert",
        },
        {
          nom: "Gafsa",
          ar: "قفصة",
          icone: "⛏️",
          region: 5,
          info: "Bassin minier des phosphates",
        },
        {
          nom: "Tozeur",
          ar: "توزر",
          icone: "🌴",
          region: 5,
          info: "Palmeraies et dattes Deglet Nour",
        },
        {
          nom: "Kébili",
          ar: "قبلي",
          icone: "🐪",
          region: 5,
          info: "Porte du Sahara, Douz",
        },
      ];

      /* ============ 2. LES ÉLÉMENTS DE LA PAGE ============ */

      let svg = document.getElementById("svg");
      let groupeZones = document.getElementById("cells");
      let groupeIcones = document.getElementById("pins");
      let liste = document.getElementById("sel");
      let fiche = document.getElementById("card");
      let caseNoms = document.getElementById("tg");
      let legende = document.getElementById("legend");

      let zones = document.querySelectorAll(".cell"); // les 24 zones cliquables
      let icones = document.querySelectorAll(".pin"); // les 24 icônes

      /* ============ 3. LE LIEN DE LA PAGE (automatique) ============ */

      // "Ben Arous" donne "ben-arous.html", "Béja" donne "beja.html"
      function lienPage(nom) {
        let accents = "éèêëàâîïôùûç"; // lettres avec accent
        let sans = "eeeeaaiiouuc"; // la même lettre sans accent (même ordre)
        let texte = nom.toLowerCase();
        let resultat = "";

        for (let i = 0; i < texte.length; i++) {
          let lettre = texte.charAt(i);
          if (lettre == " ") {
            resultat = resultat + "-"; // espace => tiret
          } else if (accents.indexOf(lettre) != -1) {
            resultat = resultat + sans.charAt(accents.indexOf(lettre)); // enlever l'accent
          } else {
            resultat = resultat + lettre;
          }
        }
        return resultat + ".html";
      }

      /* ============ 4. AFFICHER LA FICHE D'UN GOUVERNORAT ============ */

      function choisir(i) {
        // tout redevient normal...
        for (let k = 0; k < gouvernorats.length; k++) {
          zones[k].setAttribute("class", "cell r" + gouvernorats[k].region);
          icones[k].setAttribute("class", "pin");
        }
        // ...sauf le gouvernorat choisi ("on" = contour rouge)
        zones[i].setAttribute(
          "class",
          "cell r" + gouvernorats[i].region + " on"
        );
        icones[i].setAttribute("class", "pin on");
        groupeZones.appendChild(zones[i]); // on le remet en dernier pour qu'il passe au-dessus
        groupeIcones.appendChild(icones[i]);
        liste.value = i;

        let g = gouvernorats[i];
        fiche.innerHTML =
          '<div class="big">' +
          g.icone +
          "</div>" +
          "<h2>" +
          g.nom +
          "</h2>" +
          '<div class="ar" dir="rtl">' +
          g.ar +
          "</div>" +
          '<div class="row"><b>Chef-lieu :</b> ' +
          g.nom +
          "</div>" +
          '<div class="row"><b>Région :</b> <span class="chip" style="background:var(--z' +
          g.region +
          ')">' +
          regions[g.region] +
          "</span></div>" +
          '<div class="row"><b>À savoir :</b> ' +
          g.info +
          "</div>" +
          '<a class="lien" href="' +
          lienPage(g.nom) +
          '">Voir la page →</a>';
      }

      /* ============ 5. LES ÉVÉNEMENTS ============ */

      for (let i = 0; i < gouvernorats.length; i++) {
        // clic sur la zone ou sur l'icône
        zones[i].onclick = function () {
          choisir(i);
        };
        icones[i].onclick = function () {
          choisir(i);
        };
        // touche Entrée sur une icône (clavier)
        icones[i].onkeydown = function (e) {
          if (e.key == "Enter" || e.key == " ") {
            e.preventDefault();
            choisir(i);
          }
        };

        // l'option dans la liste déroulante
        let option = document.createElement("option");
        option.value = i;
        option.textContent = gouvernorats[i].nom;
        liste.appendChild(option);
      }

      // choisir dans la liste
      liste.onchange = function () {
        if (liste.value != "") {
          choisir(Number(liste.value));
        }
      };

      // case "Afficher les noms"
      caseNoms.onchange = function () {
        if (caseNoms.checked) {
          svg.setAttribute("class", "names");
        } else {
          svg.setAttribute("class", "");
        }
      };

      /* ============ 6. LA LÉGENDE DES RÉGIONS ============ */

      for (let i = 0; i < regions.length; i++) {
        legende.innerHTML +=
          '<span><i style="background:var(--z' +
          i +
          ')"></i>' +
          regions[i] +
          "</span>";
      }
      
