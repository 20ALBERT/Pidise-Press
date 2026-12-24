import React, { useState, useEffect } from 'react';
import {
  BookOpen,
  Users,
  MessageSquare,
  HelpCircle,
  Share2,
  Bookmark,
  BookmarkCheck,
  Star,
  ExternalLink,
  Copy,
  Check,
  X,
  ChevronDown,
  Info,
  Send,
  Trash2,
  Flame,
} from 'lucide-react';

interface LocalComment {
  id: string;
  bookId: string;
  authorName: string;
  message: string;
  rating: number;
  createdAt: number;
}

const GENERAL_BOOK_ID = 'general';

export default function App() {
  const [lang, setLang] = useState<'en' | 'fr'>(() => {
    try {
      return (localStorage.getItem('pidise_web_lang') as 'en' | 'fr') || 'en';
    } catch {
      return 'en';
    }
  });

  const [bookFilter, setBookFilter] = useState<'all' | 'en' | 'fr' | 'saved'>('all');
  const [bookmarks, setBookmarks] = useState<Set<string>>(() => {
    try {
      const raw = JSON.parse(localStorage.getItem('pidise_web_bookmarks') || '[]');
      return new Set(Array.isArray(raw) ? raw : []);
    } catch {
      return new Set();
    }
  });

  const [comments, setComments] = useState<LocalComment[]>(() => {
    try {
      const raw = JSON.parse(localStorage.getItem('pidise_web_comments') || '[]');
      return Array.isArray(raw) ? raw : [];
    } catch {
      return [];
    }
  });

  const [commentTarget, setCommentTarget] = useState<string>(GENERAL_BOOK_ID);
  const [commentFilter, setCommentFilter] = useState<string>('all');
  const [rating, setRating] = useState<number>(5);
  const [authorName, setAuthorName] = useState<string>('');
  const [message, setMessage] = useState<string>('');
  const [commentError, setCommentError] = useState<string>('');
  const [toastMsg, setToastMsg] = useState<string | null>(null);

  const [activeBookId, setActiveBookId] = useState<string | null>(null);
  const [openFaqId, setOpenFaqId] = useState<string | null>('order');

  useEffect(() => {
    try {
      localStorage.setItem('pidise_web_lang', lang);
    } catch {}
  }, [lang]);

  useEffect(() => {
    try {
      localStorage.setItem('pidise_web_bookmarks', JSON.stringify([...bookmarks]));
    } catch {}
  }, [bookmarks]);

  useEffect(() => {
    try {
      localStorage.setItem('pidise_web_comments', JSON.stringify(comments));
    } catch {}
  }, [comments]);

  const showToast = (msg: string) => {
    setToastMsg(msg);
    setTimeout(() => setToastMsg(null), 2800);
  };

  const copyText = async (text: string, successMsg: string) => {
    try {
      await navigator.clipboard.writeText(text);
      showToast(successMsg);
    } catch {
      showToast(text);
    }
  };

  const shareContent = async (title: string, text: string, url: string) => {
    if (navigator.share) {
      try {
        await navigator.share({ title, text, url });
        return;
      } catch (err: any) {
        if (err?.name === 'AbortError') return;
      }
    }
    copyText(`${text}\n${url}`, lang === 'en' ? 'Share link copied to clipboard.' : 'Lien de partage copié.');
  };

  const toggleBookmark = (bookId: string) => {
    setBookmarks((prev) => {
      const next = new Set(prev);
      if (next.has(bookId)) {
        next.delete(bookId);
        showToast(lang === 'en' ? 'Bookmark removed.' : 'Retiré des favoris.');
      } else {
        next.add(bookId);
        showToast(lang === 'en' ? 'Book saved.' : 'Livre ajouté aux favoris.');
      }
      return next;
    });
  };

  const BOOKS = [
    {
      id: 'work-wisely-invest-smartly',
      title: 'Work Wisely, Invest Smartly',
      shortTitle: 'Work Wisely, Invest Smartly',
      subtitle: {
        en: 'A Practical Financial Roadmap for Immigrants Who Plan to Build Careers, Protect Their Families, Create Wealth, and Give Back',
        fr: 'Une feuille de route financière pratique pour les immigrants qui souhaitent bâtir une carrière, protéger leur famille, créer de la richesse et redonner',
      },
      lang: 'en',
      badge: { en: 'English', fr: 'Anglais' },
      isbn13: '979-8998033025',
      year: '2026',
      publisher: 'Pidise Press',
      authors: 'Yao P. Ntifafa & Komlan A. Anyinefa',
      amazonUrl: 'https://www.amazon.com/dp/B0HSLPWZCF',
      cover: 'assets/cover_work_wisely.png',
      synopsis: {
        en: 'Written specifically for immigrant professionals and families navigating life in the United States, Work Wisely, Invest Smartly offers a grounded, step-by-step financial roadmap. It connects purposeful career growth with smart protection, disciplined long-term investing, and meaningful community generosity.',
        fr: 'Écrit spécialement pour les professionnels et les familles immigrantes aux États-Unis, Work Wisely, Invest Smartly propose une feuille de route financière concrète et progressive. Le livre relie le développement de carrière, la protection familiale, l’investissement durable et l’esprit de solidarité.',
      },
      audience: {
        en: 'Immigrant professionals, graduates entering the U.S. workforce, and families building generational stability.',
        fr: 'Professionnels immigrants, diplômés intégrant le marché du travail américain et familles bâtissant une stabilité durable.',
      },
      pillars: [
        {
          title: { en: 'Career Growth', fr: 'Carrière durable' },
          desc: { en: 'Building lasting professional momentum and earning power in the U.S.', fr: 'Développer un parcours professionnel solide et durable aux États-Unis.' },
        },
        {
          title: { en: 'Protect Family', fr: 'Protéger sa famille' },
          desc: { en: 'Safeguarding loved ones with thoughtful financial planning and resilience.', fr: 'Sécuriser ses proches grâce à une planification financière avisée.' },
        },
        {
          title: { en: 'Create Wealth', fr: 'Créer de la richesse' },
          desc: { en: 'Disciplined saving, investing habits, and long-term compounding strategies.', fr: 'Épargne disciplinée, habitudes d’investissement et vision à long terme.' },
        },
        {
          title: { en: 'Give Back', fr: 'Redonner' },
          desc: { en: 'Honoring roots through mentorship, generosity, and lasting community impact.', fr: 'Soutenir sa communauté par le mentorat, la générosité et l’entraide.' },
        },
      ],
    },
    {
      id: 'systeme-educatif-americain',
      title: 'Le Système Éducatif Américain pour les Immigrants',
      shortTitle: 'Le Système Éducatif Américain',
      subtitle: {
        en: 'A clear French-language guide to understanding and navigating the American education system from K-12 through higher education',
        fr: 'Un guide clair en français pour comprendre et réussir son parcours au sein du système éducatif américain',
      },
      lang: 'fr',
      badge: { en: 'French', fr: 'Français' },
      isbn13: '979-8998033001',
      year: '2026',
      publisher: 'Pidise Press',
      authors: 'Yao P. Ntifafa et Komlan A. Anyinefa',
      amazonUrl: 'https://www.amazon.com/dp/B0HJTQD21N',
      cover: 'assets/cover_systeme_educatif.png',
      synopsis: {
        en: 'Published in French, Le Système Éducatif Américain pour les Immigrants demystifies American schooling for newcomer parents and students. From how grades and admissions work to choosing degree paths and planning college financing, it provides practical orientation so immigrant families can make confident academic decisions.',
        fr: 'Publié en français, Le Système Éducatif Américain pour les Immigrants démystifie l’école et l’université aux États-Unis pour les parents et les étudiants nouvellement arrivés. Il offre des repères clairs sur les cycles d’études, les admissions, les diplômes et le financement afin de faire des choix éclairés.',
      },
      audience: {
        en: 'Francophone immigrant parents, international students, and mentors guiding learners in the U.S.',
        fr: 'Parents immigrants francophones, étudiants internationaux et mentors accompagnant les apprenants aux États-Unis.',
      },
      pillars: [
        {
          title: { en: 'U.S. School Structure', fr: 'Structure scolaire' },
          desc: { en: 'Understanding K-12, credits, assessments, and academic expectations.', fr: 'Comprendre le parcours K-12, les crédits, les évaluations et les attentes.' },
        },
        {
          title: { en: 'Higher Education Paths', fr: 'Études supérieures' },
          desc: { en: 'Navigating community colleges, universities, and graduate programs.', fr: 'Choisir entre community colleges, universités et programmes avancés.' },
        },
        {
          title: { en: 'Funding & Aid', fr: 'Financement & bourses' },
          desc: { en: 'Exploring tuition planning, scholarships, and financial aid options.', fr: 'Explorer la planification des frais, les bourses et l’aide financière.' },
        },
        {
          title: { en: 'Family Guidance', fr: 'Repères familiaux' },
          desc: { en: 'Helping parents actively partner with schools to support student success.', fr: 'Aider les parents à collaborer efficacement avec les écoles pour la réussite.' },
        },
      ],
    },
  ];

  const AUTHORS = [
    {
      initials: 'YN',
      name: 'Yao P. Ntifafa',
      role: {
        en: 'Co-Author · Ph.D. Researcher & Technology Developer',
        fr: 'Co-auteur · Chercheur Ph.D. & Développeur en technologie',
      },
      bio: {
        en: 'Dr. Yao P. Ntifafa holds a Ph.D. from the University of North Dakota and works as a senior technology developer and published scientific author. Beyond engineering and research, he writes on ethics, global economics, and practical mentorship for immigrant students and families.',
        fr: 'Dr. Yao P. Ntifafa est titulaire d’un doctorat (Ph.D.) de l’University of North Dakota et travaille comme développeur principal en technologie et auteur scientifique. Au-delà de la recherche, il écrit sur l’éthique, l’économie et l’accompagnement des familles immigrantes.',
      },
      highlights: [
        { en: 'Ph.D., University of North Dakota', fr: 'Doctorat (Ph.D.), University of North Dakota' },
        { en: 'Advisor, Togolese Students Community-USA, Inc.', fr: 'Conseiller, Togolese Students Community-USA, Inc.' },
        { en: 'Published in peer-reviewed journals & public essays', fr: 'Publié dans des revues scientifiques et essais publics' },
      ],
    },
    {
      initials: 'KA',
      name: 'Komlan A. Anyinefa',
      role: {
        en: 'Co-Author · Educator & Community Leader',
        fr: 'Co-auteur · Éducateur & Leader communautaire',
      },
      bio: {
        en: 'Komlan A. Anyinefa is a dedicated community leader and President of Togolese Students Community-USA, Inc. Through Pidise Press, he collaborates to produce clear, accessible bilingual guides empowering immigrant students and families to succeed academically and financially.',
        fr: 'Komlan A. Anyinefa est un leader communautaire engagé et président de Togolese Students Community-USA, Inc. À travers Pidise Press, il contribue à publier des guides bilingues accessibles pour la réussite scolaire et financière des familles immigrantes.',
      },
      highlights: [
        { en: 'President, Togolese Students Community-USA, Inc.', fr: 'Président, Togolese Students Community-USA, Inc.' },
        { en: 'Champion for immigrant student orientation & mentoring', fr: 'Engagé dans l’orientation et le mentorat des étudiants immigrants' },
        { en: 'Co-author of bilingual English & French editions', fr: 'Co-auteur d’ouvrages bilingues en anglais et en français' },
      ],
    },
  ];

  const FAQS = [
    {
      id: 'order',
      q: {
        en: 'How do I order a copy of either book?',
        fr: 'Comment commander un exemplaire des deux livres ?',
      },
      a: {
        en: 'Click any "Buy on Amazon" button on this site to open the Amazon listing directly. You can also click any ISBN-13 badge to copy it and search with your preferred bookstore.',
        fr: 'Cliquez sur n’importe quel bouton « Acheter sur Amazon » pour ouvrir directement la page Amazon. Vous pouvez aussi copier l’ISBN-13 pour commander facilement.',
      },
    },
    {
      id: 'languages',
      q: {
        en: 'What languages are the books published in?',
        fr: 'Dans quelles langues les livres sont-ils publiés ?',
      },
      a: {
        en: 'Pidise Press offers a bilingual catalog: Work Wisely, Invest Smartly is published in English (ISBN 979-8998033025), and Le Système Éducatif Américain pour les Immigrants is published in French (ISBN 979-8998033001). Use the EN / FR button anytime to switch the site language.',
        fr: 'Pidise Press propose un catalogue bilingue : Work Wisely, Invest Smartly est en anglais (ISBN 979-8998033025) et Le Système Éducatif Américain pour les Immigrants est en français (ISBN 979-8998033001). Utilisez le bouton EN / FR pour changer la langue.',
      },
    },
    {
      id: 'isbn',
      q: {
        en: 'Why is the ISBN-13 included for each title?',
        fr: 'À quoi sert le numéro ISBN-13 affiché pour chaque titre ?',
      },
      a: {
        en: 'The ISBN-13 uniquely identifies each edition worldwide. Copying it makes it easy to look up the exact edition on Amazon, request a copy through a local library, or share with universities and community organizations.',
        fr: 'L’ISBN-13 identifie de manière unique chaque édition dans le monde. Le copier facilite la recherche exacte sur Amazon, une demande en bibliothèque ou le partage avec des associations et universités.',
      },
    },
    {
      id: 'audience',
      q: {
        en: 'Who are these books written for?',
        fr: 'À qui s’adressent ces deux ouvrages ?',
      },
      a: {
        en: 'Both titles are crafted for immigrant families, students, professionals, and community mentors seeking practical clarity—first in understanding the U.S. education system, and next in building lasting careers, family protection, wealth, and generosity.',
        fr: 'Ces ouvrages s’adressent aux familles immigrantes, étudiants, professionnels et mentors souhaitant des repères concrets : comprendre le système éducatif américain, puis bâtir une carrière durable, protéger sa famille, investir et redonner.',
      },
    },
    {
      id: 'imprint',
      q: {
        en: 'What is Pidise Press Publishing?',
        fr: 'Qu’est-ce que Pidise Press Publishing ?',
      },
      a: {
        en: 'Pidise Press is an independent publishing imprint founded to distribute practical, mission-driven English and French resources that equip immigrant communities with knowledge for lifelong advancement.',
        fr: 'Pidise Press est une maison d’édition indépendante dédiée à la publication de ressources pratiques en anglais et en français afin d’outiller les communautés immigrantes pour leur épanouissement durable.',
      },
    },
  ];

  const activeBook = BOOKS.find((b) => b.id === activeBookId);

  const filteredBooks = BOOKS.filter((b) => {
    if (bookFilter === 'all') return true;
    if (bookFilter === 'saved') return bookmarks.has(b.id);
    return b.lang === bookFilter;
  });

  const filteredComments =
    commentFilter === 'all'
      ? comments
      : comments.filter((c) => c.bookId === commentFilter);

  const handleCommentSubmit = (e: React.FormEvent) => {
    e.preventDefault();
    const cleanMsg = message.trim();
    if (!cleanMsg) {
      setCommentError(lang === 'en' ? 'Please enter a comment before posting.' : 'Veuillez saisir un commentaire.');
      return;
    }
    const cleanName = authorName.trim() || (lang === 'en' ? 'Reader' : 'Lecteur');
    const newComment: LocalComment = {
      id: `${Date.now()}-${Math.random().toString(36).slice(2, 7)}`,
      bookId: commentTarget,
      authorName: cleanName,
      message: cleanMsg,
      rating,
      createdAt: Date.now(),
    };
    setComments([newComment, ...comments]);
    setMessage('');
    setAuthorName('');
    setRating(5);
    setCommentError('');
    showToast(lang === 'en' ? 'Comment saved in this browser.' : 'Commentaire enregistré dans ce navigateur.');
  };

  return (
    <div className="min-h-screen flex flex-col bg-[#F8F9FB] text-[#0F1B2D]">
      {/* Header */}
      <header className="sticky top-0 z-40 bg-white/95 backdrop-blur-md border-b border-[#E2E8F0]">
        <div className="max-w-6xl mx-auto px-5 h-20 flex items-center justify-between gap-4">
          <a href="#top" className="flex items-center gap-3 text-decoration-none">
            <div className="w-10 h-10 rounded-xl bg-gradient-to-br from-[#13294B] to-[#081427] flex items-center justify-center text-[#E5BA5E]">
              <Flame className="w-5 h-5 fill-[#E5BA5E]" />
            </div>
            <div className="flex flex-col leading-tight">
              <strong className="font-serif text-xl tracking-wide text-[#0D1F3C]">PIDISE PRESS</strong>
              <small className="text-[10px] font-bold tracking-[0.2em] text-[#B5862A]">
                {lang === 'en' ? 'PUBLISHING' : 'ÉDITIONS'}
              </small>
            </div>
          </a>

          <nav className="hidden md:flex items-center gap-8 text-sm font-medium text-[#4B5B73]">
            <a href="#books" className="hover:text-[#0D1F3C] transition-colors">
              {lang === 'en' ? 'Books' : 'Livres'}
            </a>
            <a href="#authors" className="hover:text-[#0D1F3C] transition-colors">
              {lang === 'en' ? 'Authors' : 'Auteurs'}
            </a>
            <a href="#comments" className="hover:text-[#0D1F3C] transition-colors">
              {lang === 'en' ? 'Comments' : 'Avis'}
            </a>
            <a href="#faq" className="hover:text-[#0D1F3C] transition-colors">
              FAQ
            </a>
          </nav>

          <div className="flex items-center gap-3">
            <button
              type="button"
              onClick={() => setLang(lang === 'en' ? 'fr' : 'en')}
              className="min-h-[44px] px-3.5 rounded-full border border-[#E2E8F0] bg-[#F1F5F9] text-[#4B5B73] hover:border-[#B5862A] flex items-center gap-1.5 text-xs font-bold transition-colors cursor-pointer"
            >
              <span className={lang === 'en' ? 'text-[#0D1F3C]' : ''}>EN</span>
              <span className="text-[#6B7B93]">/</span>
              <span className={lang === 'fr' ? 'text-[#0D1F3C]' : ''}>FR</span>
            </button>

            <button
              type="button"
              onClick={() =>
                shareContent(
                  'Pidise Press Publishing',
                  lang === 'en'
                    ? 'Explore Pidise Press Publishing’s bilingual books:\n• Work Wisely, Invest Smartly: https://www.amazon.com/dp/B0HSLPWZCF\n• Le Système Éducatif Américain pour les Immigrants: https://www.amazon.com/dp/B0HJTQD21N'
                    : 'Découvrez les livres bilingues de Pidise Press Publishing :\n• Work Wisely, Invest Smartly : https://www.amazon.com/dp/B0HSLPWZCF\n• Le Système Éducatif Américain pour les Immigrants : https://www.amazon.com/dp/B0HJTQD21N',
                  window.location.href
                )
              }
              className="w-11 h-11 rounded-full border border-transparent hover:border-[#E2E8F0] hover:bg-[#F1F5F9] text-[#0D1F3C] flex items-center justify-center transition-colors cursor-pointer"
              title="Share"
            >
              <Share2 className="w-5 h-5 text-[#B5862A]" />
            </button>
          </div>
        </div>
      </header>

      <main className="flex-1">
        {/* Hero Section */}
        <section
          id="top"
          className="relative bg-gradient-to-br from-[#13294B] via-[#0D1F3C] to-[#081427] text-white py-20 lg:py-28 overflow-hidden"
        >
          <div className="absolute inset-0 opacity-15 bg-[radial-gradient(circle_at_75%_40%,#E5BA5E,transparent_50%)] pointer-events-none" />
          <div className="max-w-6xl mx-auto px-5 grid lg:grid-cols-12 gap-12 items-center relative z-10">
            <div className="lg:col-span-7 flex flex-col gap-5 text-center lg:text-left">
              <span className="text-xs font-bold tracking-[0.2em] text-[#E5BA5E] uppercase">
                PIDISE PRESS PUBLISHING
              </span>
              <h1 className="font-serif text-4xl sm:text-5xl lg:text-6xl font-bold leading-[1.08]">
                {lang === 'en'
                  ? 'Two essential bilingual guides for immigrant families.'
                  : 'Deux guides bilingues essentiels pour les familles immigrantes.'}
              </h1>
              <p className="text-base sm:text-lg text-slate-300 max-w-xl mx-auto lg:mx-0">
                {lang === 'en'
                  ? 'Practical, mission-driven books in English and French to help navigate the U.S. education system and build lasting financial stability.'
                  : 'Des ouvrages pratiques en anglais et en français pour comprendre le système éducatif américain et bâtir une stabilité financière durable.'}
              </p>
              <div className="pt-2 flex justify-center lg:justify-start">
                <a
                  href="#books"
                  className="inline-flex items-center gap-2 text-[#E5BA5E] font-semibold text-base border-b border-[#E5BA5E]/40 hover:border-[#E5BA5E] pb-0.5 transition-all"
                >
                  <span>{lang === 'en' ? 'Explore both books' : 'Découvrir les deux livres'}</span>
                  <ChevronDown className="w-4 h-4" />
                </a>
              </div>
            </div>

            <div className="lg:col-span-5 flex items-center justify-center gap-4 sm:gap-6">
              <button
                type="button"
                onClick={() => setActiveBookId('work-wisely-invest-smartly')}
                className="w-40 sm:w-48 aspect-[2/3] rounded-xl overflow-hidden shadow-2xl border border-white/15 transform -rotate-3 translate-y-3 hover:rotate-0 hover:scale-105 transition-all cursor-pointer bg-slate-800"
              >
                <img
                  src="assets/cover_work_wisely.png"
                  alt="Work Wisely, Invest Smartly"
                  className="w-full h-full object-cover"
                />
              </button>
              <button
                type="button"
                onClick={() => setActiveBookId('systeme-educatif-americain')}
                className="w-40 sm:w-48 aspect-[2/3] rounded-xl overflow-hidden shadow-2xl border border-white/15 transform rotate-3 -translate-y-3 hover:rotate-0 hover:scale-105 transition-all cursor-pointer bg-slate-800"
              >
                <img
                  src="assets/cover_systeme_educatif.png"
                  alt="Le Système Éducatif Américain"
                  className="w-full h-full object-cover"
                />
              </button>
            </div>
          </div>
        </section>

        {/* Stats Strip */}
        <section className="bg-white border-b border-[#E2E8F0]">
          <div className="max-w-6xl mx-auto grid grid-cols-2 md:grid-cols-4 divide-y md:divide-y-0 md:divide-x divide-[#E2E8F0]">
            {[
              { val: '02', label: { en: 'Published Works', fr: 'Ouvrages publiés' } },
              { val: 'EN / FR', label: { en: 'Bilingual Catalog', fr: 'Catalogue bilingue' } },
              { val: 'Pidise Press', label: { en: 'Publisher Imprint', fr: 'Maison d’édition' } },
              { val: 'Amazon', label: { en: 'Direct Ordering', fr: 'Commande directe' } },
            ].map((stat, idx) => (
              <div key={idx} className="p-6 text-center">
                <span className="font-serif text-2xl font-bold text-[#0D1F3C] block">{stat.val}</span>
                <span className="text-xs font-medium text-[#4B5B73]">{stat.label[lang]}</span>
              </div>
            ))}
          </div>
        </section>

        {/* Books Catalog */}
        <section id="books" className="py-20 max-w-6xl mx-auto px-5">
          <div className="mb-10 flex flex-col gap-2">
            <span className="text-xs font-bold tracking-[0.16em] text-[#B5862A] uppercase">
              {lang === 'en' ? 'PUBLISHED CATALOG' : 'CATALOGUE PUBLIÉ'}
            </span>
            <h2 className="font-serif text-3xl sm:text-4xl font-bold text-[#0D1F3C]">
              {lang === 'en' ? 'Explore the books.' : 'Explorer les ouvrages.'}
            </h2>
            <p className="text-sm sm:text-base text-[#4B5B73] max-w-2xl">
              {lang === 'en'
                ? 'Select either title for a full overview, core themes, ISBN-13, and direct Amazon ordering.'
                : 'Sélectionnez un livre pour voir la présentation complète, les thèmes clés, l’ISBN-13 et le lien Amazon.'}
            </p>
          </div>

          <div className="flex flex-wrap gap-2.5 mb-8">
            {[
              { id: 'all', label: lang === 'en' ? 'All' : 'Tous' },
              { id: 'en', label: lang === 'en' ? 'English' : 'Anglais' },
              { id: 'fr', label: lang === 'en' ? 'French' : 'Français' },
              { id: 'saved', label: `${lang === 'en' ? 'Saved' : 'Favoris'} (${bookmarks.size})` },
            ].map((tab) => (
              <button
                key={tab.id}
                type="button"
                onClick={() => setBookFilter(tab.id as any)}
                className={`min-h-[44px] px-5 rounded-full border text-sm font-semibold transition-all cursor-pointer ${
                  bookFilter === tab.id
                    ? 'bg-[#0D1F3C] border-[#0D1F3C] text-white shadow-sm'
                    : 'bg-white border-[#E2E8F0] text-[#4B5B73] hover:border-[#B5862A] hover:text-[#0D1F3C]'
                }`}
              >
                {tab.label}
              </button>
            ))}
          </div>

          <div className="grid md:grid-cols-2 gap-8">
            {filteredBooks.length === 0 ? (
              <div className="col-span-2 bg-white border border-[#E2E8F0] rounded-2xl p-12 text-center">
                <p className="text-[#4B5B73]">
                  {lang === 'en'
                    ? 'No saved books yet. Click the bookmark icon on any book to save it.'
                    : 'Aucun livre sauvegardé. Cliquez sur le signet d’un livre pour l’enregistrer.'}
                </p>
              </div>
            ) : (
              filteredBooks.map((book) => {
                const isBookmarked = bookmarks.has(book.id);
                return (
                  <article
                    key={book.id}
                    className="bg-white border border-[#E2E8F0] rounded-2xl p-6 shadow-sm flex flex-col gap-5 justify-between"
                  >
                    <div className="grid sm:grid-cols-[140px_1fr] gap-5 items-start">
                      <button
                        type="button"
                        onClick={() => setActiveBookId(book.id)}
                        className="w-full aspect-[2/3] rounded-lg overflow-hidden shadow-md cursor-pointer hover:opacity-95 transition-opacity bg-slate-100"
                      >
                        <img src={book.cover} alt={book.title} className="w-full h-full object-cover" />
                      </button>

                      <div className="flex flex-col gap-2.5">
                        <div className="flex items-center justify-between gap-2">
                          <span className="px-3 py-1 rounded-full text-xs font-bold bg-[#FBF3E0] text-[#4A3405]">
                            {book.badge[lang]}
                          </span>
                          <button
                            type="button"
                            onClick={() => toggleBookmark(book.id)}
                            className="w-11 h-11 rounded-full hover:bg-slate-100 text-[#0D1F3C] flex items-center justify-center transition-colors cursor-pointer"
                            aria-label="Bookmark"
                          >
                            {isBookmarked ? (
                              <BookmarkCheck className="w-5 h-5 text-[#B5862A] fill-[#B5862A]" />
                            ) : (
                              <Bookmark className="w-5 h-5 text-[#4B5B73]" />
                            )}
                          </button>
                        </div>

                        <h3
                          onClick={() => setActiveBookId(book.id)}
                          className="font-serif text-2xl font-bold text-[#0D1F3C] cursor-pointer hover:text-[#B5862A] transition-colors leading-snug"
                        >
                          {book.title}
                        </h3>
                        <p className="text-xs font-semibold text-[#B5862A]">{book.authors}</p>
                        <p className="text-sm text-[#4B5B73] line-clamp-3">{book.subtitle[lang]}</p>
                      </div>
                    </div>

                    <button
                      type="button"
                      onClick={() => copyText(book.isbn13, lang === 'en' ? `Copied ISBN-13: ${book.isbn13}` : `ISBN-13 copié : ${book.isbn13}`)}
                      className="min-h-[44px] w-full px-4 rounded-xl border border-dashed border-[#D8E0EC] bg-[#F1F5F9] hover:bg-[#FBF3E0] hover:border-[#B5862A] flex items-center justify-between text-xs font-semibold text-[#0D1F3C] transition-colors cursor-pointer"
                    >
                      <span>ISBN-13: {book.isbn13}</span>
                      <span className="flex items-center gap-1.5 text-[#B5862A]">
                        <Copy className="w-3.5 h-3.5" />
                        {lang === 'en' ? 'Copy ISBN-13' : 'Copier ISBN-13'}
                      </span>
                    </button>

                    <div className="grid grid-cols-2 gap-3 pt-1">
                      <button
                        type="button"
                        onClick={() => setActiveBookId(book.id)}
                        className="min-h-[48px] px-4 rounded-xl border border-[#D8E0EC] bg-white text-[#0D1F3C] hover:bg-[#F8F9FB] hover:border-[#B5862A] text-sm font-semibold transition-colors cursor-pointer flex items-center justify-center"
                      >
                        {lang === 'en' ? 'View Details' : 'Voir détails'}
                      </button>
                      <a
                        href={book.amazonUrl}
                        target="_blank"
                        rel="noopener noreferrer"
                        className="min-h-[48px] px-4 rounded-xl bg-[#0D1F3C] hover:bg-[#1E3A63] text-white text-sm font-semibold transition-colors cursor-pointer flex items-center justify-center gap-2"
                      >
                        <span>{lang === 'en' ? 'Buy on Amazon' : 'Acheter sur Amazon'}</span>
                        <ExternalLink className="w-4 h-4" />
                      </a>
                    </div>
                  </article>
                );
              })
            )}
          </div>
        </section>

        {/* Authors Section */}
        <section id="authors" className="py-20 bg-white border-t border-b border-[#E2E8F0]">
          <div className="max-w-6xl mx-auto px-5">
            <div className="mb-10 flex flex-col gap-2">
              <span className="text-xs font-bold tracking-[0.16em] text-[#B5862A] uppercase">
                {lang === 'en' ? 'THE AUTHORS' : 'LES AUTEURS'}
              </span>
              <h2 className="font-serif text-3xl sm:text-4xl font-bold text-[#0D1F3C]">
                {lang === 'en' ? 'Voices behind Pidise Press.' : 'Les voix de Pidise Press.'}
              </h2>
              <p className="text-sm sm:text-base text-[#4B5B73] max-w-2xl">
                {lang === 'en'
                  ? 'Grounded research, education advocacy, and practical guidance for immigrant communities.'
                  : 'Recherche rigoureuse, accompagnement éducatif et conseils concrets pour les communautés immigrantes.'}
              </p>
            </div>

            <div className="bg-gradient-to-br from-[#13294B] to-[#081427] text-white rounded-2xl p-8 lg:p-10 mb-10 flex flex-col lg:flex-row items-start lg:items-center justify-between gap-8">
              <div className="flex flex-col gap-3 max-w-2xl">
                <span className="text-xs font-bold tracking-[0.18em] text-[#E5BA5E] uppercase">
                  {lang === 'en' ? 'OUR MISSION' : 'NOTRE MISSION'}
                </span>
                <h3 className="font-serif text-2xl sm:text-3xl font-bold">
                  {lang === 'en' ? 'Equipping families with clear, actionable knowledge.' : 'Offrir aux familles des repères clairs et pratiques.'}
                </h3>
                <p className="text-sm sm:text-base text-slate-300 leading-relaxed">
                  {lang === 'en'
                    ? 'Pidise Press publishes bilingual English and French guides focused on navigating the American education system and building long-term financial resilience.'
                    : 'Pidise Press publie des guides bilingues anglais et français pour réussir son parcours éducatif aux États-Unis et renforcer sa résilience financière.'}
                </p>
              </div>

              <button
                type="button"
                onClick={() =>
                  shareContent(
                    'Pidise Press Publishing',
                    lang === 'en'
                      ? 'Explore Pidise Press Publishing’s bilingual books:\n• Work Wisely, Invest Smartly: https://www.amazon.com/dp/B0HSLPWZCF\n• Le Système Éducatif Américain pour les Immigrants: https://www.amazon.com/dp/B0HJTQD21N'
                      : 'Découvrez les livres bilingues de Pidise Press Publishing :\n• Work Wisely, Invest Smartly : https://www.amazon.com/dp/B0HSLPWZCF\n• Le Système Éducatif Américain pour les Immigrants : https://www.amazon.com/dp/B0HJTQD21N',
                    window.location.href
                  )
                }
                className="min-h-[48px] px-6 rounded-xl bg-[#E5BA5E] hover:bg-[#f0c975] text-[#081427] font-semibold text-sm transition-colors cursor-pointer flex items-center gap-2 flex-shrink-0"
              >
                <Share2 className="w-4 h-4" />
                <span>{lang === 'en' ? 'Share Catalog' : 'Partager le catalogue'}</span>
              </button>
            </div>

            <div className="grid md:grid-cols-2 gap-8">
              {AUTHORS.map((author, idx) => (
                <div key={idx} className="bg-white border border-[#E2E8F0] rounded-2xl p-7 shadow-sm flex flex-col gap-4">
                  <div className="flex items-center gap-4">
                    <div className="w-14 h-14 rounded-full bg-[#0D1F3C] text-[#E5BA5E] font-serif text-xl font-bold flex items-center justify-center flex-shrink-0">
                      {author.initials}
                    </div>
                    <div>
                      <h3 className="font-serif text-2xl font-bold text-[#0D1F3C]">{author.name}</h3>
                      <p className="text-xs font-semibold text-[#B5862A] mt-0.5">{author.role[lang]}</p>
                    </div>
                  </div>

                  <p className="text-sm text-[#4B5B73] leading-relaxed">{author.bio[lang]}</p>

                  <ul className="mt-2 space-y-2 text-sm text-[#0F1B2D] border-t border-[#E2E8F0] pt-4 pl-4 list-disc">
                    {author.highlights.map((h, hIdx) => (
                      <li key={hIdx}>{h[lang]}</li>
                    ))}
                  </ul>
                </div>
              ))}
            </div>
          </div>
        </section>

        {/* Comments Section */}
        <section id="comments" className="py-20 max-w-4xl mx-auto px-5">
          <div className="mb-10 flex flex-col gap-2">
            <span className="text-xs font-bold tracking-[0.16em] text-[#B5862A] uppercase">
              {lang === 'en' ? 'READER COMMENTS' : 'AVIS DES LECTEURS'}
            </span>
            <h2 className="font-serif text-3xl sm:text-4xl font-bold text-[#0D1F3C]">
              {lang === 'en' ? 'Share your thoughts.' : 'Partagez votre avis.'}
            </h2>
            <p className="text-sm sm:text-base text-[#4B5B73] max-w-xl">
              {lang === 'en'
                ? 'Leave reflections, questions, or reading notes about either Pidise Press book.'
                : 'Laissez vos réflexions, questions ou notes de lecture sur les ouvrages Pidise Press.'}
            </p>
          </div>

          <div className="bg-[#FBF3E0] border border-[#B5862A]/30 rounded-xl p-4 flex items-start gap-3 mb-6 text-[#4A3405]">
            <Info className="w-5 h-5 flex-shrink-0 mt-0.5 text-[#B5862A]" />
            <p className="text-xs sm:text-sm m-0">
              {lang === 'en'
                ? 'Comments are saved locally in this browser only. Cloud sync for sharing comments between readers isn’t enabled.'
                : 'Les commentaires sont enregistrés uniquement dans ce navigateur. La synchronisation cloud entre lecteurs n’est pas activée.'}
            </p>
          </div>

          <form onSubmit={handleCommentSubmit} className="bg-white border border-[#E2E8F0] rounded-2xl p-6 sm:p-8 shadow-sm flex flex-col gap-5 mb-8">
            <h3 className="font-serif text-xl font-bold text-[#0D1F3C]">
              {lang === 'en' ? 'Write a Comment' : 'Écrire un commentaire'}
            </h3>

            <div className="flex flex-col gap-2">
              <label className="text-[11px] font-bold tracking-[0.1em] text-[#4B5B73] uppercase">
                {lang === 'en' ? 'ABOUT' : 'SUJET'}
              </label>
              <div className="flex flex-wrap gap-2">
                {[
                  { id: GENERAL_BOOK_ID, label: lang === 'en' ? 'General' : 'Général' },
                  ...BOOKS.map((b) => ({ id: b.id, label: b.shortTitle })),
                ].map((target) => (
                  <button
                    key={target.id}
                    type="button"
                    onClick={() => setCommentTarget(target.id)}
                    className={`min-h-[44px] px-4 rounded-xl border text-xs font-semibold transition-all cursor-pointer ${
                      commentTarget === target.id
                        ? 'bg-[#FBF3E0] border-[#B5862A] text-[#4A3405]'
                        : 'bg-[#F1F5F9] border-[#E2E8F0] text-[#4B5B73] hover:border-[#B5862A]'
                    }`}
                  >
                    {target.label}
                  </button>
                ))}
              </div>
            </div>

            <div className="flex items-center gap-3">
              <span className="text-xs font-bold tracking-[0.1em] text-[#4B5B73] uppercase">
                {lang === 'en' ? 'Rating:' : 'Note :'}
              </span>
              <div className="flex items-center gap-1">
                {[1, 2, 3, 4, 5].map((star) => (
                  <button
                    key={star}
                    type="button"
                    onClick={() => setRating(star)}
                    className="w-11 h-11 rounded-full hover:bg-slate-100 flex items-center justify-center cursor-pointer text-xl"
                  >
                    {star <= rating ? (
                      <Star className="w-6 h-6 text-[#B5862A] fill-[#B5862A]" />
                    ) : (
                      <Star className="w-6 h-6 text-slate-300" />
                    )}
                  </button>
                ))}
              </div>
            </div>

            <div className="flex flex-col gap-1.5">
              <label htmlFor="cName" className="text-[11px] font-bold tracking-[0.1em] text-[#4B5B73] uppercase">
                {lang === 'en' ? 'Your name (optional)' : 'Votre nom (optionnel)'}
              </label>
              <input
                id="cName"
                type="text"
                maxLength={40}
                value={authorName}
                onChange={(e) => setAuthorName(e.target.value)}
                placeholder={lang === 'en' ? 'Reader' : 'Lecteur'}
                className="min-h-[48px] px-4 rounded-xl border border-[#D8E0EC] bg-white text-sm text-[#0F1B2D] focus:outline-none focus:border-[#B5862A] focus:ring-2 focus:ring-[#B5862A]/20"
              />
            </div>

            <div className="flex flex-col gap-1.5">
              <label htmlFor="cMsg" className="text-[11px] font-bold tracking-[0.1em] text-[#4B5B73] uppercase">
                {lang === 'en' ? 'Your comment' : 'Votre commentaire'}
              </label>
              <textarea
                id="cMsg"
                rows={4}
                maxLength={500}
                value={message}
                onChange={(e) => {
                  setMessage(e.target.value);
                  if (commentError && e.target.value.trim()) setCommentError('');
                }}
                placeholder={lang === 'en' ? 'Share your thoughts, review, or question...' : 'Partagez vos réflexions, avis ou questions...'}
                className="p-4 rounded-xl border border-[#D8E0EC] bg-white text-sm text-[#0F1B2D] focus:outline-none focus:border-[#B5862A] focus:ring-2 focus:ring-[#B5862A]/20 resize-y"
              />
              <div className="flex justify-between items-center text-xs text-[#6B7B93] mt-0.5">
                <span className="text-[#B42318] font-medium">{commentError}</span>
                <span>{message.length}/500</span>
              </div>
            </div>

            <button
              type="submit"
              className="min-h-[48px] w-full rounded-xl bg-[#0D1F3C] hover:bg-[#1E3A63] text-white text-sm font-semibold transition-colors cursor-pointer flex items-center justify-center gap-2 shadow-sm"
            >
              <span>{lang === 'en' ? 'Post Comment' : 'Publier'}</span>
              <Send className="w-4 h-4" />
            </button>
          </form>

          <div className="flex flex-col gap-4">
            <div className="flex items-center justify-between">
              <span className="text-xs font-bold tracking-[0.1em] text-[#4B5B73] uppercase">
                {lang === 'en' ? `SAVED COMMENTS (${filteredComments.length})` : `COMMENTAIRES (${filteredComments.length})`}
              </span>
            </div>

            <div className="flex flex-wrap gap-2">
              {[
                { id: 'all', label: lang === 'en' ? 'All' : 'Tous' },
                ...BOOKS.map((b) => ({ id: b.id, label: b.shortTitle })),
                { id: GENERAL_BOOK_ID, label: lang === 'en' ? 'General' : 'Général' },
              ].map((filt) => (
                <button
                  key={filt.id}
                  type="button"
                  onClick={() => setCommentFilter(filt.id)}
                  className={`min-h-[40px] px-3.5 rounded-full border text-xs font-semibold transition-all cursor-pointer ${
                    commentFilter === filt.id
                      ? 'bg-[#0D1F3C] border-[#0D1F3C] text-white'
                      : 'bg-white border-[#E2E8F0] text-[#4B5B73] hover:border-[#B5862A]'
                  }`}
                >
                  {filt.label}
                </button>
              ))}
            </div>

            <div className="flex flex-col gap-3.5 pt-2">
              {filteredComments.length === 0 ? (
                <div className="bg-white border border-[#E2E8F0] rounded-2xl p-10 text-center flex flex-col items-center gap-2">
                  <MessageSquare className="w-8 h-8 text-slate-300" />
                  <h4 className="font-serif text-lg font-bold text-[#0D1F3C]">
                    {lang === 'en' ? 'No comments yet' : 'Aucun commentaire pour le moment'}
                  </h4>
                  <p className="text-sm text-[#4B5B73]">
                    {lang === 'en'
                      ? 'Use the form above to add your first reading note, review, or question.'
                      : 'Utilisez le formulaire ci-dessus pour ajouter votre première note ou question.'}
                  </p>
                </div>
              ) : (
                filteredComments.map((c) => {
                  const targetLabel =
                    c.bookId === GENERAL_BOOK_ID
                      ? lang === 'en'
                        ? 'General'
                        : 'Général'
                      : BOOKS.find((b) => b.id === c.bookId)?.shortTitle || c.bookId;

                  return (
                    <article key={c.id} className="bg-white border border-[#E2E8F0] rounded-2xl p-5 shadow-sm flex flex-col gap-3">
                      <div className="flex items-center justify-between gap-3">
                        <div className="flex items-center gap-3">
                          <div className="w-10 h-10 rounded-full bg-[#0D1F3C] text-[#E5BA5E] font-serif font-bold text-sm flex items-center justify-center flex-shrink-0">
                            {c.authorName
                              .split(' ')
                              .map((w) => w[0])
                              .join('')
                              .toUpperCase()
                              .slice(0, 2)}
                          </div>
                          <div>
                            <strong className="block text-sm font-semibold text-[#0F1B2D]">{c.authorName}</strong>
                            <span className="block text-xs text-[#6B7B93]">
                              {new Date(c.createdAt).toLocaleDateString(lang === 'fr' ? 'fr-FR' : 'en-US', {
                                dateStyle: 'medium',
                              })}
                            </span>
                          </div>
                        </div>

                        <button
                          type="button"
                          onClick={() => {
                            setComments(comments.filter((item) => item.id !== c.id));
                            showToast(lang === 'en' ? 'Comment deleted.' : 'Commentaire supprimé.');
                          }}
                          className="w-9 h-9 rounded-full hover:bg-slate-100 text-[#6B7B93] hover:text-[#B42318] flex items-center justify-center transition-colors cursor-pointer"
                          title="Delete comment"
                        >
                          <Trash2 className="w-4 h-4" />
                        </button>
                      </div>

                      <div className="flex items-center gap-2">
                        <div className="flex text-[#B5862A]">
                          {[1, 2, 3, 4, 5].map((s) => (
                            <Star
                              key={s}
                              className={`w-3.5 h-3.5 ${s <= c.rating ? 'fill-[#B5862A]' : 'text-slate-300'}`}
                            />
                          ))}
                        </div>
                        <span className="px-2 py-0.5 rounded text-[11px] font-semibold bg-[#F1F5F9] text-[#B5862A]">
                          {targetLabel}
                        </span>
                      </div>

                      <p className="text-sm text-[#0F1B2D] whitespace-pre-wrap border-t border-[#E2E8F0] pt-2.5 m-0">
                        {c.message}
                      </p>
                    </article>
                  );
                })
              )}
            </div>
          </div>
        </section>

        {/* FAQ Section */}
        <section id="faq" className="py-20 bg-white border-t border-[#E2E8F0]">
          <div className="max-w-3xl mx-auto px-5">
            <div className="mb-10 text-center flex flex-col gap-2">
              <span className="text-xs font-bold tracking-[0.16em] text-[#B5862A] uppercase">
                {lang === 'en' ? 'FREQUENTLY ASKED' : 'QUESTIONS FRÉQUENTES'}
              </span>
              <h2 className="font-serif text-3xl sm:text-4xl font-bold text-[#0D1F3C]">
                {lang === 'en' ? 'Helpful answers.' : 'Réponses utiles.'}
              </h2>
              <p className="text-sm sm:text-base text-[#4B5B73]">
                {lang === 'en'
                  ? 'Ordering, bilingual editions, ISBN-13 details, and about Pidise Press Publishing.'
                  : 'Commande, éditions bilingues, détails ISBN-13 et maison d’édition Pidise Press.'}
              </p>
            </div>

            <div className="flex flex-col gap-3">
              {FAQS.map((faq) => {
                const isOpen = openFaqId === faq.id;
                return (
                  <div key={faq.id} className="border border-[#E2E8F0] rounded-xl overflow-hidden bg-white shadow-sm">
                    <button
                      type="button"
                      onClick={() => setOpenFaqId(isOpen ? null : faq.id)}
                      className="min-h-[58px] w-full px-5 py-4 flex items-center justify-between gap-4 text-left font-semibold text-base text-[#0D1F3C] hover:bg-[#F8F9FB] transition-colors cursor-pointer"
                    >
                      <span>{faq.q[lang]}</span>
                      <ChevronDown className={`w-5 h-5 text-[#B5862A] transition-transform flex-shrink-0 ${isOpen ? 'rotate-180' : ''}`} />
                    </button>
                    {isOpen && (
                      <div className="px-5 pb-5 pt-2 text-sm text-[#4B5B73] border-t border-[#E2E8F0] leading-relaxed">
                        {faq.a[lang]}
                      </div>
                    )}
                  </div>
                );
              })}
            </div>

            <div className="mt-10 text-center">
              <a
                href="#books"
                className="inline-flex items-center justify-center min-h-[48px] px-6 rounded-xl bg-[#0D1F3C] hover:bg-[#1E3A63] text-white text-sm font-semibold transition-colors"
              >
                {lang === 'en' ? 'Browse Books' : 'Voir les livres'}
              </a>
            </div>
          </div>
        </section>
      </main>

      {/* Footer */}
      <footer className="bg-[#081427] text-slate-300 py-12">
        <div className="max-w-6xl mx-auto px-5 flex flex-col md:flex-row justify-between items-start gap-8 pb-8 border-b border-white/10">
          <div>
            <strong className="font-serif text-2xl text-white">Pidise Press Publishing</strong>
            <p className="text-sm text-slate-400 mt-2 max-w-md">
              {lang === 'en'
                ? 'Bilingual English & French guides for immigrant students, professionals, and families.'
                : 'Guides bilingues anglais et français pour les étudiants, professionnels et familles immigrantes.'}
            </p>
          </div>
          <div className="flex flex-col gap-2 text-sm">
            <a
              href="https://www.amazon.com/dp/B0HSLPWZCF"
              target="_blank"
              rel="noopener noreferrer"
              className="text-[#E5BA5E] hover:underline"
            >
              Work Wisely, Invest Smartly
            </a>
            <a
              href="https://www.amazon.com/dp/B0HJTQD21N"
              target="_blank"
              rel="noopener noreferrer"
              className="text-[#E5BA5E] hover:underline"
            >
              Le Système Éducatif Américain
            </a>
          </div>
        </div>
        <div className="max-w-6xl mx-auto px-5 pt-6 flex flex-wrap justify-between gap-4 text-xs text-slate-400">
          <span>© {new Date().getFullYear()} Pidise Press.</span>
          <span>{lang === 'en' ? 'Direct ordering via Amazon.' : 'Commande directe sur Amazon.'}</span>
        </div>
      </footer>

      {/* Book Detail Modal */}
      {activeBook && (
        <div
          className="fixed inset-0 z-50 bg-[#081427]/70 backdrop-blur-sm flex items-center justify-center p-4 overflow-y-auto"
          onClick={() => setActiveBookId(null)}
        >
          <div
            className="bg-white rounded-2xl max-w-2xl w-full max-h-[90vh] overflow-hidden shadow-2xl flex flex-col"
            onClick={(e) => e.stopPropagation()}
          >
            <div className="px-5 py-3.5 border-b border-[#E2E8F0] flex items-center justify-between bg-white">
              <span className="text-xs font-bold tracking-[0.16em] text-[#B5862A] uppercase">
                {activeBook.publisher.toUpperCase()}
              </span>
              <div className="flex items-center gap-2">
                <button
                  type="button"
                  onClick={() => toggleBookmark(activeBook.id)}
                  className="w-10 h-10 rounded-full hover:bg-slate-100 flex items-center justify-center transition-colors cursor-pointer"
                  aria-label="Bookmark"
                >
                  {bookmarks.has(activeBook.id) ? (
                    <BookmarkCheck className="w-5 h-5 text-[#B5862A] fill-[#B5862A]" />
                  ) : (
                    <Bookmark className="w-5 h-5 text-[#4B5B73]" />
                  )}
                </button>
                <button
                  type="button"
                  onClick={() =>
                    shareContent(
                      activeBook.title,
                      lang === 'en'
                        ? `${activeBook.title} by ${activeBook.authors} — ${activeBook.amazonUrl}`
                        : `${activeBook.title} — ${activeBook.authors} : ${activeBook.amazonUrl}`,
                      activeBook.amazonUrl
                    )
                  }
                  className="w-10 h-10 rounded-full hover:bg-slate-100 flex items-center justify-center transition-colors cursor-pointer"
                  aria-label="Share"
                >
                  <Share2 className="w-5 h-5 text-[#0D1F3C]" />
                </button>
                <button
                  type="button"
                  onClick={() => setActiveBookId(null)}
                  className="w-10 h-10 rounded-full hover:bg-slate-100 flex items-center justify-center transition-colors cursor-pointer"
                  aria-label="Close"
                >
                  <X className="w-5 h-5 text-[#0D1F3C]" />
                </button>
              </div>
            </div>

            <div className="overflow-y-auto flex-1 p-6 sm:p-8 flex flex-col gap-6">
              <div className="bg-gradient-to-b from-[#13294B] to-[#081427] p-6 rounded-2xl flex flex-col items-center text-center text-white gap-4">
                <img
                  src={activeBook.cover}
                  alt={activeBook.title}
                  className="w-36 sm:w-44 aspect-[2/3] object-cover rounded-lg shadow-2xl"
                />
                <span className="px-3.5 py-1 rounded-full text-xs font-semibold bg-[#E5BA5E]/20 border border-[#E5BA5E]/40 text-[#E5BA5E]">
                  {activeBook.badge[lang]} Edition · {activeBook.publisher} · {activeBook.year}
                </span>
              </div>

              <div className="flex flex-col gap-2">
                <h2 className="font-serif text-3xl font-bold text-[#0D1F3C] leading-snug">{activeBook.title}</h2>
                <p className="text-sm font-semibold text-[#B5862A]">{activeBook.authors}</p>
                <p className="text-sm text-[#4B5B73]">{activeBook.subtitle[lang]}</p>
              </div>

              <button
                type="button"
                onClick={() => copyText(activeBook.isbn13, lang === 'en' ? `Copied ISBN-13: ${activeBook.isbn13}` : `ISBN-13 copié : ${activeBook.isbn13}`)}
                className="min-h-[44px] w-full px-4 rounded-xl border border-dashed border-[#D8E0EC] bg-[#F1F5F9] hover:bg-[#FBF3E0] hover:border-[#B5862A] flex items-center justify-between text-xs font-semibold text-[#0D1F3C] transition-colors cursor-pointer"
              >
                <span>ISBN-13: {activeBook.isbn13}</span>
                <span className="flex items-center gap-1.5 text-[#B5862A]">
                  <Copy className="w-3.5 h-3.5" />
                  {lang === 'en' ? 'Copy ISBN-13' : 'Copier ISBN-13'}
                </span>
              </button>

              <div className="flex flex-col gap-2">
                <span className="text-xs font-bold tracking-[0.1em] text-[#B5862A] uppercase">
                  {lang === 'en' ? 'OVERVIEW' : 'PRÉSENTATION'}
                </span>
                <p className="text-sm text-[#0F1B2D] leading-relaxed">{activeBook.synopsis[lang]}</p>
              </div>

              <div className="bg-[#FBF3E0] border border-[#B5862A]/30 rounded-xl p-4 text-[#4A3405] flex flex-col gap-1.5">
                <span className="text-xs font-bold tracking-[0.1em] text-[#B5862A] uppercase">
                  {lang === 'en' ? 'WHO THIS BOOK IS FOR' : 'À QUI S’ADRESSE CE LIVRE'}
                </span>
                <p className="text-sm m-0">{activeBook.audience[lang]}</p>
              </div>

              <div className="flex flex-col gap-3">
                <span className="text-xs font-bold tracking-[0.1em] text-[#B5862A] uppercase">
                  {lang === 'en' ? 'CORE THEMES' : 'THÈMES CLÉS'}
                </span>
                <div className="grid sm:grid-cols-2 gap-3">
                  {activeBook.pillars.map((pillar, pIdx) => (
                    <div key={pIdx} className="bg-[#F8F9FB] border border-[#E2E8F0] rounded-xl p-3.5 flex flex-col gap-1">
                      <strong className="text-sm font-semibold text-[#0D1F3C]">{pillar.title[lang]}</strong>
                      <span className="text-xs text-[#4B5B73]">{pillar.desc[lang]}</span>
                    </div>
                  ))}
                </div>
              </div>
            </div>

            <div className="px-6 py-4 border-t border-[#E2E8F0] bg-white flex items-center justify-between gap-4">
              <div>
                <span className="text-[10px] font-bold text-[#6B7B93] block">ISBN-13</span>
                <span className="text-sm font-bold text-[#0F1B2D]">{activeBook.isbn13}</span>
              </div>
              <a
                href={activeBook.amazonUrl}
                target="_blank"
                rel="noopener noreferrer"
                className="min-h-[48px] px-6 rounded-xl bg-[#0D1F3C] hover:bg-[#1E3A63] text-white text-sm font-semibold transition-colors cursor-pointer flex items-center gap-2"
              >
                <span>{lang === 'en' ? 'Buy on Amazon' : 'Acheter sur Amazon'}</span>
                <ExternalLink className="w-4 h-4" />
              </a>
            </div>
          </div>
        </div>
      )}

      {/* Toast Notification */}
      {toastMsg && (
        <div className="fixed bottom-6 left-1/2 transform -translate-x-1/2 z-50 bg-[#081427] text-white text-sm font-medium px-5 py-3 rounded-xl shadow-2xl flex items-center gap-2 animate-fade-in">
          <Check className="w-4 h-4 text-[#E5BA5E]" />
          <span>{toastMsg}</span>
        </div>
      )}
    </div>
  );
}
