(() => {
  const STORAGE_KEYS = {
    lang: "pidise_web_lang",
    bookmarks: "pidise_web_bookmarks",
    comments: "pidise_web_comments",
  };

  const GENERAL_BOOK_ID = "general";
  const MAX_NAME = 40;
  const MAX_MESSAGE = 500;

  const UI_COPY = {
    en: {
      brandTagline: "PUBLISHING",
      navBooks: "Books",
      navAuthors: "Authors",
      navComments: "Comments",
      navFaq: "FAQ",
      heroEyebrow: "PIDISE PRESS PUBLISHING",
      heroTitle: "Two essential bilingual guides for immigrant families.",
      heroSubtitle:
        "Practical, mission-driven books in English and French to help navigate the U.S. education system and build lasting financial stability.",
      heroExplore: "Explore both books",
      catalogEyebrow: "PUBLISHED CATALOG",
      catalogTitle: "Explore the books.",
      catalogSubtitle:
        "Select either title for a full overview, core themes, ISBN-13, and direct Amazon ordering.",
      authorsEyebrow: "THE AUTHORS",
      authorsTitle: "Voices behind Pidise Press.",
      authorsSubtitle:
        "Grounded research, education advocacy, and practical guidance for immigrant communities.",
      missionEyebrow: "OUR MISSION",
      missionTitle: "Equipping families with clear, actionable knowledge.",
      missionBody:
        "Pidise Press publishes bilingual English and French guides focused on navigating the American education system and building long-term financial resilience.",
      shareCatalogBtn: "Share Catalog",
      commentsEyebrow: "READER COMMENTS",
      commentsTitle: "Share your thoughts.",
      commentsSubtitle:
        "Leave reflections, questions, or reading notes about either Pidise Press book.",
      commentsLocalNotice:
        "Comments are saved locally in this browser only. Cloud sync for sharing comments between readers isn't enabled.",
      writeCommentHeading: "Write a Comment",
      aboutLabel: "ABOUT",
      ratingLabel: "RATING",
      nameLabel: "Your name (optional)",
      namePlaceholder: "Reader",
      messageLabel: "Your comment",
      messagePlaceholder: "Share your thoughts, review, or question...",
      postCommentBtn: "Post Comment",
      emptyCommentError: "Please enter a comment before posting.",
      savedComments: (n) => `SAVED COMMENTS (${n})`,
      noCommentsTitle: "No comments yet",
      noCommentsBody:
        "Use the form above to add your first reading note, review, or question.",
      commentSavedToast: "Comment saved in this browser.",
      commentDeletedToast: "Comment deleted.",
      faqEyebrow: "FREQUENTLY ASKED",
      faqTitle: "Helpful answers.",
      faqSubtitle:
        "Ordering, bilingual editions, ISBN-13 details, and about Pidise Press Publishing.",
      browseBooksBtn: "Browse Books",
      footerCopy:
        "Bilingual English & French guides for immigrant students, professionals, and families.",
      footerOrderNote: "Direct ordering via Amazon.",
      filterAll: "All",
      filterEn: "English",
      filterFr: "French",
      filterSaved: "Saved",
      general: "General",
      viewDetails: "View Details",
      buyOnAmazon: "Buy on Amazon",
      copyIsbn: "Copy ISBN-13",
      copiedIsbn: (isbn) => `Copied ISBN-13: ${isbn}`,
      linkCopiedToast: "Share link copied to clipboard.",
      savedToast: "Book saved.",
      removedToast: "Bookmark removed.",
      noSavedBooks: "No saved books yet. Tap the bookmark icon on any book to save it.",
      overviewLabel: "OVERVIEW",
      audienceLabel: "WHO THIS BOOK IS FOR",
      themesLabel: "CORE THEMES",
      readerNotesLabel: (n) => `READER COMMENTS (${n})`,
      writeCommentCta: "Write a Comment",
      viewCommentsCta: "View All Comments",
      deleteLabel: "Delete comment",
      readerFallback: "Reader",
      editionSuffix: "Edition",
      shareBookText: (book) => `${book.title} by ${book.authors} — ${book.amazonUrl}`,
      shareCatalogText: () =>
        `Explore Pidise Press Publishing's bilingual books:\n• Work Wisely, Invest Smartly: https://www.amazon.com/dp/B0HSLPWZCF\n• Le Système Éducatif Américain pour les Immigrants: https://www.amazon.com/dp/B0HJTQD21N`,
    },
    fr: {
      brandTagline: "ÉDITIONS",
      navBooks: "Livres",
      navAuthors: "Auteurs",
      navComments: "Avis",
      navFaq: "FAQ",
      heroEyebrow: "PIDISE PRESS PUBLISHING",
      heroTitle: "Deux guides bilingues essentiels pour les familles immigrantes.",
      heroSubtitle:
        "Des ouvrages pratiques en anglais et en français pour comprendre le système éducatif américain et bâtir une stabilité financière durable.",
      heroExplore: "Découvrir les deux livres",
      catalogEyebrow: "CATALOGUE PUBLIÉ",
      catalogTitle: "Explorer les ouvrages.",
      catalogSubtitle:
        "Sélectionnez un livre pour voir la présentation complète, les thèmes clés, l'ISBN-13 et le lien Amazon.",
      authorsEyebrow: "LES AUTEURS",
      authorsTitle: "Les voix de Pidise Press.",
      authorsSubtitle:
        "Recherche rigoureuse, accompagnement éducatif et conseils concrets pour les communautés immigrantes.",
      missionEyebrow: "NOTRE MISSION",
      missionTitle: "Offrir aux familles des repères clairs et pratiques.",
      missionBody:
        "Pidise Press publie des guides bilingues anglais et français pour réussir son parcours éducatif aux États-Unis et renforcer sa résilience financière.",
      shareCatalogBtn: "Partager le catalogue",
      commentsEyebrow: "AVIS DES LECTEURS",
      commentsTitle: "Partagez votre avis.",
      commentsSubtitle:
        "Laissez vos réflexions, questions ou notes de lecture sur les ouvrages Pidise Press.",
      commentsLocalNotice:
        "Les commentaires sont enregistrés uniquement dans ce navigateur. La synchronisation cloud entre lecteurs n'est pas activée.",
      writeCommentHeading: "Écrire un commentaire",
      aboutLabel: "SUJET",
      ratingLabel: "NOTE",
      nameLabel: "Votre nom (optionnel)",
      namePlaceholder: "Lecteur",
      messageLabel: "Votre commentaire",
      messagePlaceholder: "Partagez vos réflexions, avis ou questions...",
      postCommentBtn: "Publier",
      emptyCommentError: "Veuillez saisir un commentaire.",
      savedComments: (n) => `COMMENTAIRES (${n})`,
      noCommentsTitle: "Aucun commentaire pour le moment",
      noCommentsBody:
        "Utilisez le formulaire ci-dessus pour ajouter votre première note ou question.",
      commentSavedToast: "Commentaire enregistré dans ce navigateur.",
      commentDeletedToast: "Commentaire supprimé.",
      faqEyebrow: "QUESTIONS FRÉQUENTES",
      faqTitle: "Réponses utiles.",
      faqSubtitle:
        "Commande, éditions bilingues, détails ISBN-13 et maison d'édition Pidise Press.",
      browseBooksBtn: "Voir les livres",
      footerCopy:
        "Guides bilingues anglais et français pour les étudiants, professionnels et familles immigrantes.",
      footerOrderNote: "Commande directe sur Amazon.",
      filterAll: "Tous",
      filterEn: "Anglais",
      filterFr: "Français",
      filterSaved: "Favoris",
      general: "Général",
      viewDetails: "Voir détails",
      buyOnAmazon: "Acheter sur Amazon",
      copyIsbn: "Copier ISBN-13",
      copiedIsbn: (isbn) => `ISBN-13 copié : ${isbn}`,
      linkCopiedToast: "Lien de partage copié.",
      savedToast: "Livre ajouté aux favoris.",
      removedToast: "Retiré des favoris.",
      noSavedBooks: "Aucun livre sauvegardé. Touchez le signet d'un livre pour l'enregistrer.",
      overviewLabel: "PRÉSENTATION",
      audienceLabel: "À QUI S'ADRESSE CE LIVRE",
      themesLabel: "THÈMES CLÉS",
      readerNotesLabel: (n) => `AVIS DES LECTEURS (${n})`,
      writeCommentCta: "Écrire un commentaire",
      viewCommentsCta: "Voir les commentaires",
      deleteLabel: "Supprimer le commentaire",
      readerFallback: "Lecteur",
      editionSuffix: "Édition",
      shareBookText: (book) => `${book.title} — ${book.authors} : ${book.amazonUrl}`,
      shareCatalogText: () =>
        `Découvrez les livres bilingues de Pidise Press Publishing :\n• Work Wisely, Invest Smartly : https://www.amazon.com/dp/B0HSLPWZCF\n• Le Système Éducatif Américain pour les Immigrants : https://www.amazon.com/dp/B0HJTQD21N`,
    },
  };

  const STATS = [
    { value: "02", label: { en: "Published Works", fr: "Ouvrages publiés" } },
    { value: "EN / FR", label: { en: "Bilingual Catalog", fr: "Catalogue bilingue" } },
    { value: "Pidise Press", label: { en: "Publisher Imprint", fr: "Maison d'édition" } },
    { value: "Amazon", label: { en: "Direct Ordering", fr: "Commande directe" } },
  ];

  const BOOKS = [
    {
      id: "work-wisely-invest-smartly",
      title: "Work Wisely, Invest Smartly",
      shortTitle: "Work Wisely, Invest Smartly",
      subtitle: {
        en: "A Practical Financial Roadmap for Immigrants Who Plan to Build Careers, Protect Their Families, Create Wealth, and Give Back",
        fr: "Une feuille de route financière pratique pour les immigrants qui souhaitent bâtir une carrière, protéger leur famille, créer de la richesse et redonner",
      },
      lang: "en",
      badge: { en: "English", fr: "Anglais" },
      isbn13: "979-8998033025",
      year: "2026",
      publisher: "Pidise Press",
      authors: "Yao P. Ntifafa & Komlan A. Anyinefa",
      amazonUrl: "https://www.amazon.com/dp/B0HSLPWZCF",
      cover: "assets/cover_work_wisely.png",
      synopsis: {
        en: "Written specifically for immigrant professionals and families navigating life in the United States, Work Wisely, Invest Smartly offers a grounded, step-by-step financial roadmap. It connects purposeful career growth with smart protection, disciplined long-term investing, and meaningful community generosity.",
        fr: "Écrit spécialement pour les professionnels et les familles immigrantes aux États-Unis, Work Wisely, Invest Smartly propose une feuille de route financière concrète et progressive. Le livre relie le développement de carrière, la protection familiale, l'investissement durable et l'esprit de solidarité.",
      },
      audience: {
        en: "Immigrant professionals, graduates entering the U.S. workforce, and families building generational stability.",
        fr: "Professionnels immigrants, diplômés intégrant le marché du travail américain et familles bâtissant une stabilité durable.",
      },
      pillars: [
        {
          title: { en: "Career Growth", fr: "Carrière durable" },
          desc: {
            en: "Building lasting professional momentum and earning power in the U.S.",
            fr: "Développer un parcours professionnel solide et durable aux États-Unis.",
          },
        },
        {
          title: { en: "Protect Family", fr: "Protéger sa famille" },
          desc: {
            en: "Safeguarding loved ones with thoughtful financial planning and resilience.",
            fr: "Sécuriser ses proches grâce à une planification financière avisée.",
          },
        },
        {
          title: { en: "Create Wealth", fr: "Créer de la richesse" },
          desc: {
            en: "Disciplined saving, investing habits, and long-term compounding strategies.",
            fr: "Épargne disciplinée, habitudes d'investissement et vision à long terme.",
          },
        },
        {
          title: { en: "Give Back", fr: "Redonner" },
          desc: {
            en: "Honoring roots through mentorship, generosity, and lasting community impact.",
            fr: "Soutenir sa communauté par le mentorat, la générosité et l'entraide.",
          },
        },
      ],
    },
    {
      id: "systeme-educatif-americain",
      title: "Le Système Éducatif Américain pour les Immigrants",
      shortTitle: "Le Système Éducatif Américain",
      subtitle: {
        en: "A clear French-language guide to understanding and navigating the American education system from K-12 through higher education",
        fr: "Un guide clair en français pour comprendre et réussir son parcours au sein du système éducatif américain",
      },
      lang: "fr",
      badge: { en: "French", fr: "Français" },
      isbn13: "979-8998033001",
      year: "2026",
      publisher: "Pidise Press",
      authors: "Yao P. Ntifafa et Komlan A. Anyinefa",
      amazonUrl: "https://www.amazon.com/dp/B0HJTQD21N",
      cover: "assets/cover_systeme_educatif.png",
      synopsis: {
        en: "Published in French, Le Système Éducatif Américain pour les Immigrants demystifies American schooling for newcomer parents and students. From how grades and admissions work to choosing degree paths and planning college financing, it provides practical orientation so immigrant families can make confident academic decisions.",
        fr: "Publié en français, Le Système Éducatif Américain pour les Immigrants démystifie l'école et l'université aux États-Unis pour les parents et les étudiants nouvellement arrivés. Il offre des repères clairs sur les cycles d'études, les admissions, les diplômes et le financement afin de faire des choix éclairés.",
      },
      audience: {
        en: "Francophone immigrant parents, international students, and mentors guiding learners in the U.S.",
        fr: "Parents immigrants francophones, étudiants internationaux et mentors accompagnant les apprenants aux États-Unis.",
      },
      pillars: [
        {
          title: { en: "U.S. School Structure", fr: "Structure scolaire" },
          desc: {
            en: "Understanding K-12, credits, assessments, and academic expectations.",
            fr: "Comprendre le parcours K-12, les crédits, les évaluations et les attentes.",
          },
        },
        {
          title: { en: "Higher Education Paths", fr: "Études supérieures" },
          desc: {
            en: "Navigating community colleges, universities, and graduate programs.",
            fr: "Choisir entre community colleges, universités et programmes avancés.",
          },
        },
        {
          title: { en: "Funding & Aid", fr: "Financement & bourses" },
          desc: {
            en: "Exploring tuition planning, scholarships, and financial aid options.",
            fr: "Explorer la planification des frais, les bourses et l'aide financière.",
          },
        },
        {
          title: { en: "Family Guidance", fr: "Repères familiaux" },
          desc: {
            en: "Helping parents actively partner with schools to support student success.",
            fr: "Aider les parents à collaborer efficacement avec les écoles pour la réussite.",
          },
        },
      ],
    },
  ];

  const AUTHORS = [
    {
      initials: "YN",
      name: "Yao P. Ntifafa",
      role: {
        en: "Co-Author · Ph.D. Researcher & Technology Developer",
        fr: "Co-auteur · Chercheur Ph.D. & Développeur en technologie",
      },
      bio: {
        en: "Dr. Yao P. Ntifafa holds a Ph.D. from the University of North Dakota and works as a senior technology developer and published scientific author. Beyond engineering and research, he writes on ethics, global economics, and practical mentorship for immigrant students and families.",
        fr: "Dr. Yao P. Ntifafa est titulaire d'un doctorat (Ph.D.) de l'University of North Dakota et travaille comme développeur principal en technologie et auteur scientifique. Au-delà de la recherche, il écrit sur l'éthique, l'économie et l'accompagnement des familles immigrantes.",
      },
      highlights: [
        { en: "Ph.D., University of North Dakota", fr: "Doctorat (Ph.D.), University of North Dakota" },
        { en: "Advisor, Togolese Students Community-USA, Inc.", fr: "Conseiller, Togolese Students Community-USA, Inc." },
        { en: "Published in peer-reviewed journals & public essays", fr: "Publié dans des revues scientifiques et essais publics" },
      ],
    },
    {
      initials: "KA",
      name: "Komlan A. Anyinefa",
      role: {
        en: "Co-Author · Educator & Community Leader",
        fr: "Co-auteur · Éducateur & Leader communautaire",
      },
      bio: {
        en: "Komlan A. Anyinefa is a dedicated community leader and President of Togolese Students Community-USA, Inc. Through Pidise Press, he collaborates to produce clear, accessible bilingual guides empowering immigrant students and families to succeed academically and financially.",
        fr: "Komlan A. Anyinefa est un leader communautaire engagé et président de Togolese Students Community-USA, Inc. À travers Pidise Press, il contribue à publier des guides bilingues accessibles pour la réussite scolaire et financière des familles immigrantes.",
      },
      highlights: [
        { en: "President, Togolese Students Community-USA, Inc.", fr: "Président, Togolese Students Community-USA, Inc." },
        { en: "Champion for immigrant student orientation & mentoring", fr: "Engagé dans l'orientation et le mentorat des étudiants immigrants" },
        { en: "Co-author of bilingual English & French editions", fr: "Co-auteur d'ouvrages bilingues en anglais et en français" },
      ],
    },
  ];

  const FAQS = [
    {
      id: "order",
      q: {
        en: "How do I order a copy of either book?",
        fr: "Comment commander un exemplaire des deux livres ?",
      },
      a: {
        en: 'Click any "Buy on Amazon" button on this site to open the Amazon listing directly. You can also click any ISBN-13 badge to copy it and search with your preferred bookstore.',
        fr: "Cliquez sur n'importe quel bouton « Acheter sur Amazon » pour ouvrir directement la page Amazon. Vous pouvez aussi copier l'ISBN-13 pour commander facilement.",
      },
    },
    {
      id: "languages",
      q: {
        en: "What languages are the books published in?",
        fr: "Dans quelles langues les livres sont-ils publiés ?",
      },
      a: {
        en: "Pidise Press offers a bilingual catalog: Work Wisely, Invest Smartly is published in English (ISBN 979-8998033025), and Le Système Éducatif Américain pour les Immigrants is published in French (ISBN 979-8998033001). Use the EN / FR button anytime to switch the site language.",
        fr: "Pidise Press propose un catalogue bilingue : Work Wisely, Invest Smartly est en anglais (ISBN 979-8998033025) et Le Système Éducatif Américain pour les Immigrants est en français (ISBN 979-8998033001). Utilisez le bouton EN / FR pour changer la langue.",
      },
    },
    {
      id: "isbn",
      q: {
        en: "Why is the ISBN-13 included for each title?",
        fr: "À quoi sert le numéro ISBN-13 affiché pour chaque titre ?",
      },
      a: {
        en: "The ISBN-13 uniquely identifies each edition worldwide. Copying it makes it easy to look up the exact edition on Amazon, request a copy through a local library, or share with universities and community organizations.",
        fr: "L'ISBN-13 identifie de manière unique chaque édition dans le monde. Le copier facilite la recherche exacte sur Amazon, une demande en bibliothèque ou le partage avec des associations et universités.",
      },
    },
    {
      id: "audience",
      q: {
        en: "Who are these books written for?",
        fr: "À qui s'adressent ces deux ouvrages ?",
      },
      a: {
        en: "Both titles are crafted for immigrant families, students, professionals, and community mentors seeking practical clarity—first in understanding the U.S. education system, and next in building lasting careers, family protection, wealth, and generosity.",
        fr: "Ces ouvrages s'adressent aux familles immigrantes, étudiants, professionnels et mentors souhaitant des repères concrets : comprendre le système éducatif américain, puis bâtir une carrière durable, protéger sa famille, investir et redonner.",
      },
    },
    {
      id: "imprint",
      q: {
        en: "What is Pidise Press Publishing?",
        fr: "Qu'est-ce que Pidise Press Publishing ?",
      },
      a: {
        en: "Pidise Press is an independent publishing imprint founded to distribute practical, mission-driven English and French resources that equip immigrant communities with knowledge for lifelong advancement.",
        fr: "Pidise Press est une maison d'édition indépendante dédiée à la publication de ressources pratiques en anglais et en français afin d'outiller les communautés immigrantes pour leur épanouissement durable.",
      },
    },
  ];

  // State
  const state = {
    lang: loadLang(),
    bookFilter: "all",
    bookmarks: loadSet(STORAGE_KEYS.bookmarks),
    comments: loadComments(),
    commentTarget: GENERAL_BOOK_ID,
    commentFilter: "all",
    rating: 5,
    openFaqId: "order",
    activeBookId: null,
  };

  let toastTimer = null;

  function loadLang() {
    try {
      const val = localStorage.getItem(STORAGE_KEYS.lang);
      return val === "fr" ? "fr" : "en";
    } catch {
      return "en";
    }
  }

  function loadSet(key) {
    try {
      const raw = JSON.parse(localStorage.getItem(key) || "[]");
      return new Set(Array.isArray(raw) ? raw : []);
    } catch {
      return new Set();
    }
  }

  function saveBookmarks() {
    try {
      localStorage.setItem(STORAGE_KEYS.bookmarks, JSON.stringify([...state.bookmarks]));
    } catch {
      // Ignore storage quota errors
    }
  }

  function loadComments() {
    try {
      const raw = JSON.parse(localStorage.getItem(STORAGE_KEYS.comments) || "[]");
      return Array.isArray(raw) ? raw : [];
    } catch {
      return [];
    }
  }

  function saveComments() {
    try {
      localStorage.setItem(STORAGE_KEYS.comments, JSON.stringify(state.comments));
    } catch {
      // Ignore storage quota errors
    }
  }

  function t() {
    return UI_COPY[state.lang];
  }

  function el(tag, className, text) {
    const node = document.createElement(tag);
    if (className) node.className = className;
    if (text !== undefined && text !== null) node.textContent = text;
    return node;
  }

  function showToast(message) {
    const toast = document.getElementById("toast");
    toast.textContent = message;
    toast.hidden = false;
    if (toastTimer) clearTimeout(toastTimer);
    toastTimer = setTimeout(() => {
      toast.hidden = true;
    }, 2600);
  }

  async function copyText(value, successMsg) {
    try {
      if (navigator.clipboard && navigator.clipboard.writeText) {
        await navigator.clipboard.writeText(value);
      } else {
        const temp = document.createElement("textarea");
        temp.value = value;
        temp.style.position = "fixed";
        temp.style.opacity = "0";
        document.body.appendChild(temp);
        temp.select();
        document.execCommand("copy");
        document.body.removeChild(temp);
      }
      showToast(successMsg);
    } catch {
      showToast(value);
    }
  }

  async function shareContent(title, text, url) {
    if (navigator.share) {
      try {
        await navigator.share({ title, text, url });
        return;
      } catch (err) {
        if (err && err.name === "AbortError") return;
      }
    }
    const combined = url ? `${text}\n${url}` : text;
    await copyText(combined, t().linkCopiedToast);
  }

  function toggleBookmark(bookId) {
    if (state.bookmarks.has(bookId)) {
      state.bookmarks.delete(bookId);
      showToast(t().removedToast);
    } else {
      state.bookmarks.add(bookId);
      showToast(t().savedToast);
    }
    saveBookmarks();
    renderBooks();
    if (state.activeBookId === bookId) renderModalBookmark();
  }

  function bookmarkSvg(filled) {
    const svgNS = "http://www.w3.org/2000/svg";
    const svg = document.createElementNS(svgNS, "svg");
    svg.setAttribute("viewBox", "0 0 24 24");
    svg.setAttribute("width", "20");
    svg.setAttribute("height", "20");
    svg.setAttribute("fill", filled ? "#B5862A" : "none");
    svg.setAttribute("stroke", filled ? "#B5862A" : "currentColor");
    svg.setAttribute("stroke-width", "2");
    svg.setAttribute("stroke-linecap", "round");
    svg.setAttribute("stroke-linejoin", "round");
    svg.setAttribute("aria-hidden", "true");
    const path = document.createElementNS(svgNS, "path");
    path.setAttribute("d", "M19 21l-7-5-7 5V5a2 2 0 0 1 2-2h10a2 2 0 0 1 2 2z");
    svg.appendChild(path);
    return svg;
  }

  function bookLabel(bookId) {
    if (bookId === GENERAL_BOOK_ID) return t().general;
    const found = BOOKS.find((b) => b.id === bookId);
    return found ? found.shortTitle : bookId;
  }

  function initials(name) {
    const parts = (name || "").trim().split(/\s+/).filter(Boolean).slice(0, 2);
    return parts.map((p) => p[0].toUpperCase()).join("") || "R";
  }

  function formatDate(ts) {
    try {
      return new Intl.DateTimeFormat(state.lang === "fr" ? "fr-FR" : "en-US", {
        dateStyle: "medium",
      }).format(new Date(ts));
    } catch {
      return "";
    }
  }

  // Rendering
  function renderI18n() {
    document.documentElement.lang = state.lang;
    const copy = t();
    document.querySelectorAll("[data-i18n]").forEach((node) => {
      const key = node.getAttribute("data-i18n");
      if (typeof copy[key] === "string") {
        node.textContent = copy[key];
      }
    });
    document.querySelectorAll(".lang-pill .lang-option").forEach((opt) => {
      opt.classList.toggle("active", opt.getAttribute("data-lang") === state.lang);
    });
    document.getElementById("commentName").placeholder = copy.namePlaceholder;
    document.getElementById("commentMessage").placeholder = copy.messagePlaceholder;
  }

  function renderStats() {
    const grid = document.getElementById("statsGrid");
    grid.replaceChildren();
    STATS.forEach((s) => {
      const item = el("div", "stat-item");
      item.appendChild(el("span", "stat-value", s.value));
      item.appendChild(el("span", "stat-label", s.label[state.lang]));
      grid.appendChild(item);
    });
  }

  function renderBookFilters() {
    const copy = t();
    const wrap = document.getElementById("bookFilters");
    wrap.replaceChildren();
    const filters = [
      ["all", copy.filterAll],
      ["en", copy.filterEn],
      ["fr", copy.filterFr],
      ["saved", `${copy.filterSaved} (${state.bookmarks.size})`],
    ];
    filters.forEach(([key, label]) => {
      const btn = el("button", `chip${state.bookFilter === key ? " active" : ""}`, label);
      btn.type = "button";
      btn.setAttribute("role", "tab");
      btn.setAttribute("aria-selected", String(state.bookFilter === key));
      btn.addEventListener("click", () => {
        state.bookFilter = key;
        renderBookFilters();
        renderBooks();
      });
      wrap.appendChild(btn);
    });
  }

  function renderBooks() {
    const copy = t();
    const grid = document.getElementById("booksGrid");
    grid.replaceChildren();

    const visible = BOOKS.filter((b) => {
      if (state.bookFilter === "all") return true;
      if (state.bookFilter === "saved") return state.bookmarks.has(b.id);
      return b.lang === state.bookFilter;
    });

    if (visible.length === 0) {
      const empty = el("div", "card empty-state");
      empty.style.gridColumn = "1 / -1";
      empty.appendChild(el("p", "", copy.noSavedBooks));
      grid.appendChild(empty);
      return;
    }

    visible.forEach((book) => {
      const card = el("article", "card book-card");

      const top = el("div", "book-card-top");
      const img = el("img", "book-cover-thumb");
      img.src = book.cover;
      img.alt = `${book.title} cover`;
      img.width = 160;
      img.height = 240;
      img.addEventListener("click", () => openBookModal(book.id));
      top.appendChild(img);

      const meta = el("div", "book-meta");
      const badgeRow = el("div", "book-badge-row");
      badgeRow.appendChild(el("span", "badge", book.badge[state.lang]));

      const secondary = el("div", "book-card-secondary");
      const bmBtn = el("button", "icon-btn");
      bmBtn.type = "button";
      bmBtn.setAttribute("aria-label", state.bookmarks.has(book.id) ? "Remove bookmark" : "Save book");
      bmBtn.appendChild(bookmarkSvg(state.bookmarks.has(book.id)));
      bmBtn.addEventListener("click", () => toggleBookmark(book.id));
      secondary.appendChild(bmBtn);
      badgeRow.appendChild(secondary);
      meta.appendChild(badgeRow);

      const title = el("h3", "book-title", book.title);
      title.addEventListener("click", () => openBookModal(book.id));
      meta.appendChild(title);
      meta.appendChild(el("p", "book-authors", book.authors));
      meta.appendChild(el("p", "book-subtitle", book.subtitle[state.lang]));
      top.appendChild(meta);
      card.appendChild(top);

      const isbnBtn = el("button", "isbn-chip");
      isbnBtn.type = "button";
      isbnBtn.appendChild(el("span", "", `ISBN-13: ${book.isbn13}`));
      isbnBtn.appendChild(el("span", "", copy.copyIsbn));
      isbnBtn.addEventListener("click", () => copyText(book.isbn13, copy.copiedIsbn(book.isbn13)));
      card.appendChild(isbnBtn);

      const actions = el("div", "book-card-actions");
      const detailsBtn = el("button", "btn btn-outline", copy.viewDetails);
      detailsBtn.type = "button";
      detailsBtn.addEventListener("click", () => openBookModal(book.id));
      actions.appendChild(detailsBtn);

      const buyLink = el("a", "btn btn-primary", copy.buyOnAmazon);
      buyLink.href = book.amazonUrl;
      buyLink.target = "_blank";
      buyLink.rel = "noopener noreferrer";
      actions.appendChild(buyLink);

      card.appendChild(actions);
      grid.appendChild(card);
    });
  }

  function renderAuthors() {
    const grid = document.getElementById("authorsGrid");
    grid.replaceChildren();
    AUTHORS.forEach((author) => {
      const card = el("article", "card author-card");
      const head = el("div", "author-head");
      head.appendChild(el("div", "avatar", author.initials));
      const headText = el("div");
      headText.appendChild(el("h3", "", author.name));
      headText.appendChild(el("p", "author-role", author.role[state.lang]));
      head.appendChild(headText);
      card.appendChild(head);
      card.appendChild(el("p", "author-bio", author.bio[state.lang]));

      const ul = el("ul", "author-highlights");
      author.highlights.forEach((h) => {
        ul.appendChild(el("li", "", h[state.lang]));
      });
      card.appendChild(ul);
      grid.appendChild(card);
    });
  }

  function renderCommentTargetChips() {
    const wrap = document.getElementById("commentTargetChips");
    wrap.replaceChildren();
    const options = [
      [GENERAL_BOOK_ID, t().general],
      ...BOOKS.map((b) => [b.id, b.shortTitle]),
    ];
    options.forEach(([id, label]) => {
      const btn = el(
        "button",
        `chip chip-soft${state.commentTarget === id ? " active" : ""}`,
        label
      );
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.commentTarget = id;
        renderCommentTargetChips();
      });
      wrap.appendChild(btn);
    });
  }

  function renderStarsPicker() {
    const wrap = document.getElementById("starsPicker");
    wrap.replaceChildren();
    for (let i = 1; i <= 5; i += 1) {
      const btn = el("button", `star-btn${i > state.rating ? " empty" : ""}`, i <= state.rating ? "★" : "☆");
      btn.type = "button";
      btn.setAttribute("aria-label", `${i} / 5`);
      btn.addEventListener("click", () => {
        state.rating = i;
        renderStarsPicker();
      });
      wrap.appendChild(btn);
    }
  }

  function renderCommentFilterChips() {
    const wrap = document.getElementById("commentFilterChips");
    wrap.replaceChildren();
    const options = [
      ["all", t().filterAll],
      ...BOOKS.map((b) => [b.id, b.shortTitle]),
      [GENERAL_BOOK_ID, t().general],
    ];
    options.forEach(([id, label]) => {
      const btn = el("button", `chip${state.commentFilter === id ? " active" : ""}`, label);
      btn.type = "button";
      btn.addEventListener("click", () => {
        state.commentFilter = id;
        renderCommentFilterChips();
        renderCommentsList();
      });
      wrap.appendChild(btn);
    });
  }

  function renderCommentsList() {
    const copy = t();
    const filtered =
      state.commentFilter === "all"
        ? state.comments
        : state.comments.filter((c) => c.bookId === state.commentFilter);

    document.getElementById("commentsCountLabel").textContent = copy.savedComments(filtered.length);
    const list = document.getElementById("commentsList");
    list.replaceChildren();

    if (filtered.length === 0) {
      const empty = el("div", "card empty-state");
      empty.appendChild(el("h3", "", copy.noCommentsTitle));
      empty.appendChild(el("p", "", copy.noCommentsBody));
      list.appendChild(empty);
      return;
    }

    filtered.forEach((comment) => {
      const card = el("article", "card comment-card");
      const head = el("div", "comment-head");
      head.appendChild(el("div", "avatar avatar-sm", initials(comment.authorName)));

      const authorBox = el("div", "comment-author");
      authorBox.appendChild(el("strong", "", comment.authorName));
      authorBox.appendChild(el("span", "", formatDate(comment.createdAt)));
      head.appendChild(authorBox);

      const delBtn = el("button", "icon-btn");
      delBtn.type = "button";
      delBtn.setAttribute("aria-label", copy.deleteLabel);
      delBtn.title = copy.deleteLabel;
      delBtn.textContent = "×";
      delBtn.style.fontSize = "22px";
      delBtn.addEventListener("click", () => {
        state.comments = state.comments.filter((c) => c.id !== comment.id);
        saveComments();
        renderCommentsList();
        showToast(copy.commentDeletedToast);
      });
      head.appendChild(delBtn);
      card.appendChild(head);

      const metaRow = el("div", "comment-meta-row");
      const starsStr = "★".repeat(comment.rating) + "☆".repeat(5 - comment.rating);
      metaRow.appendChild(el("span", "stars-static", starsStr));
      metaRow.appendChild(el("span", "comment-tag", bookLabel(comment.bookId)));
      card.appendChild(metaRow);

      card.appendChild(el("p", "comment-body", comment.message));
      list.appendChild(card);
    });
  }

  function renderFaqs() {
    const list = document.getElementById("faqList");
    list.replaceChildren();
    FAQS.forEach((item) => {
      const isOpen = state.openFaqId === item.id;
      const box = el("div", `card faq-item${isOpen ? " open" : ""}`);

      const btn = el("button", "faq-trigger");
      btn.type = "button";
      btn.setAttribute("aria-expanded", String(isOpen));
      btn.appendChild(el("span", "", item.q[state.lang]));
      btn.appendChild(el("span", "faq-chevron", "▾"));
      btn.addEventListener("click", () => {
        state.openFaqId = state.openFaqId === item.id ? null : item.id;
        renderFaqs();
      });

      box.appendChild(btn);
      box.appendChild(el("div", "faq-answer", item.a[state.lang]));
      list.appendChild(box);
    });
  }

  function renderModalBookmark() {
    const btn = document.getElementById("modalBookmarkBtn");
    btn.replaceChildren();
    if (!state.activeBookId) return;
    btn.appendChild(bookmarkSvg(state.bookmarks.has(state.activeBookId)));
  }

  function openBookModal(bookId) {
    const book = BOOKS.find((b) => b.id === bookId);
    if (!book) return;
    state.activeBookId = bookId;
    const copy = t();

    document.getElementById("modalPublisher").textContent = book.publisher.toUpperCase();
    renderModalBookmark();

    const body = document.getElementById("modalBody");
    body.replaceChildren();

    const hero = el("div", "modal-hero");
    const img = el("img");
    img.src = book.cover;
    img.alt = `${book.title} cover`;
    hero.appendChild(img);
    hero.appendChild(
      el(
        "span",
        "modal-edition-pill",
        `${book.badge[state.lang]} ${copy.editionSuffix} · ${book.publisher} · ${book.year}`
      )
    );
    body.appendChild(hero);

    const content = el("div", "modal-content");
    const titleEl = el("h2", "", book.title);
    titleEl.id = "modalTitle";
    content.appendChild(titleEl);
    content.appendChild(el("p", "book-authors", book.authors));
    content.appendChild(el("p", "section-subtitle", book.subtitle[state.lang]));

    const isbnBtn = el("button", "isbn-chip");
    isbnBtn.type = "button";
    isbnBtn.appendChild(el("span", "", `ISBN-13: ${book.isbn13}`));
    isbnBtn.appendChild(el("span", "", copy.copyIsbn));
    isbnBtn.addEventListener("click", () => copyText(book.isbn13, copy.copiedIsbn(book.isbn13)));
    content.appendChild(isbnBtn);

    content.appendChild(el("span", "eyebrow", copy.overviewLabel));
    content.appendChild(el("p", "author-bio", book.synopsis[state.lang]));

    const callout = el("div", "modal-callout");
    callout.appendChild(el("span", "field-label", copy.audienceLabel));
    callout.appendChild(el("p", "", book.audience[state.lang]));
    content.appendChild(callout);

    content.appendChild(el("span", "eyebrow", copy.themesLabel));
    const pillarsGrid = el("div", "pillars-grid");
    book.pillars.forEach((p) => {
      const pCard = el("div", "pillar-card");
      pCard.appendChild(el("strong", "", p.title[state.lang]));
      pCard.appendChild(el("span", "", p.desc[state.lang]));
      pillarsGrid.appendChild(pCard);
    });
    content.appendChild(pillarsGrid);

    const bookComments = state.comments.filter((c) => c.bookId === book.id);
    content.appendChild(el("span", "eyebrow", copy.readerNotesLabel(bookComments.length)));
    const commentJump = el(
      "button",
      "btn btn-outline btn-full",
      bookComments.length === 0 ? copy.writeCommentCta : copy.viewCommentsCta
    );
    commentJump.type = "button";
    commentJump.addEventListener("click", () => {
      state.commentTarget = book.id;
      state.commentFilter = book.id;
      closeBookModal();
      renderCommentTargetChips();
      renderCommentFilterChips();
      renderCommentsList();
      document.getElementById("comments").scrollIntoView({ behavior: "smooth" });
    });
    content.appendChild(commentJump);

    body.appendChild(content);

    const footer = document.getElementById("modalFooter");
    footer.replaceChildren();
    const isbnBox = el("div");
    isbnBox.appendChild(el("span", "modal-isbn-label", "ISBN-13"));
    isbnBox.appendChild(el("span", "modal-isbn-value", book.isbn13));
    footer.appendChild(isbnBox);

    const buyLink = el("a", "btn btn-primary", copy.buyOnAmazon);
    buyLink.href = book.amazonUrl;
    buyLink.target = "_blank";
    buyLink.rel = "noopener noreferrer";
    footer.appendChild(buyLink);

    const modal = document.getElementById("bookModal");
    modal.hidden = false;
    modal.setAttribute("aria-hidden", "false");
    document.body.style.overflow = "hidden";
  }

  function closeBookModal() {
    state.activeBookId = null;
    const modal = document.getElementById("bookModal");
    modal.hidden = true;
    modal.setAttribute("aria-hidden", "true");
    document.body.style.overflow = "";
  }

  function renderAll() {
    renderI18n();
    renderStats();
    renderBookFilters();
    renderBooks();
    renderAuthors();
    renderCommentTargetChips();
    renderStarsPicker();
    renderCommentFilterChips();
    renderCommentsList();
    renderFaqs();
    if (state.activeBookId) openBookModal(state.activeBookId);
  }

  // Event Listeners
  document.getElementById("langToggleBtn").addEventListener("click", () => {
    state.lang = state.lang === "en" ? "fr" : "en";
    try {
      localStorage.setItem(STORAGE_KEYS.lang, state.lang);
    } catch {
      // Ignore
    }
    renderAll();
  });

  document.getElementById("headerShareBtn").addEventListener("click", () => {
    shareContent("Pidise Press Publishing", t().shareCatalogText(), window.location.href);
  });

  document.getElementById("missionShareBtn").addEventListener("click", () => {
    shareContent("Pidise Press Publishing", t().shareCatalogText(), window.location.href);
  });

  document.querySelectorAll("[data-open-book]").forEach((btn) => {
    btn.addEventListener("click", () => openBookModal(btn.getAttribute("data-open-book")));
  });

  document.getElementById("modalCloseBtn").addEventListener("click", closeBookModal);
  document.getElementById("bookModal").addEventListener("click", (e) => {
    if (e.target.id === "bookModal") closeBookModal();
  });
  document.addEventListener("keydown", (e) => {
    if (e.key === "Escape" && state.activeBookId) closeBookModal();
  });

  document.getElementById("modalBookmarkBtn").addEventListener("click", () => {
    if (state.activeBookId) toggleBookmark(state.activeBookId);
  });

  document.getElementById("modalShareBtn").addEventListener("click", () => {
    const book = BOOKS.find((b) => b.id === state.activeBookId);
    if (book) shareContent(book.title, t().shareBookText(book), book.amazonUrl);
  });

  const msgInput = document.getElementById("commentMessage");
  const nameInput = document.getElementById("commentName");
  const charCount = document.getElementById("charCount");
  const errorEl = document.getElementById("commentError");

  msgInput.addEventListener("input", () => {
    charCount.textContent = `${msgInput.value.length}/${MAX_MESSAGE}`;
    if (msgInput.value.trim()) errorEl.textContent = "";
  });

  document.getElementById("commentForm").addEventListener("submit", (e) => {
    e.preventDefault();
    const message = msgInput.value.trim().slice(0, MAX_MESSAGE);
    if (!message) {
      errorEl.textContent = t().emptyCommentError;
      msgInput.focus();
      return;
    }
    const authorName = nameInput.value.trim().slice(0, MAX_NAME) || t().readerFallback;
    const entry = {
      id: `${Date.now()}-${Math.random().toString(36).slice(2, 7)}`,
      bookId: state.commentTarget,
      authorName,
      message,
      rating: state.rating,
      createdAt: Date.now(),
    };
    state.comments.unshift(entry);
    saveComments();
    msgInput.value = "";
    charCount.textContent = `0/${MAX_MESSAGE}`;
    state.rating = 5;
    errorEl.textContent = "";
    renderStarsPicker();
    renderCommentsList();
    showToast(t().commentSavedToast);
  });

  document.getElementById("year").textContent = String(new Date().getFullYear());
  renderAll();
})();
