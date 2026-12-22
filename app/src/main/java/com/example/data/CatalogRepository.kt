package com.example.data

import android.content.Context
import android.content.SharedPreferences
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.TrendingUp
import androidx.compose.material.icons.rounded.AccountBalance
import androidx.compose.material.icons.rounded.AutoStories
import androidx.compose.material.icons.rounded.Groups
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Shield
import androidx.compose.material.icons.rounded.VolunteerActivism
import androidx.compose.material.icons.rounded.WorkOutline
import com.example.R
import com.example.model.AppLanguage
import com.example.model.Author
import com.example.model.Book
import com.example.model.BookPillar
import com.example.model.FaqItem
import com.example.model.LocalizedText
import com.example.model.PublisherStat

class CatalogRepository(context: Context) {
    private val prefs: SharedPreferences =
        context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    fun loadLanguage(): AppLanguage {
        val code = prefs.getString(KEY_LANGUAGE, AppLanguage.EN.code)
        return if (code == AppLanguage.FR.code) AppLanguage.FR else AppLanguage.EN
    }

    fun saveLanguage(language: AppLanguage) {
        prefs.edit().putString(KEY_LANGUAGE, language.code).apply()
    }

    fun loadBookmarkedIds(): Set<String> {
        return prefs.getStringSet(KEY_BOOKMARKS, emptySet())?.toSet() ?: emptySet()
    }

    fun saveBookmarkedIds(ids: Set<String>) {
        prefs.edit().putStringSet(KEY_BOOKMARKS, ids.toSet()).apply()
    }

    fun getStats(): List<PublisherStat> = listOf(
        PublisherStat(
            value = "02",
            label = LocalizedText(en = "Published Works", fr = "Ouvrages publiés"),
        ),
        PublisherStat(
            value = "EN / FR",
            label = LocalizedText(en = "Bilingual Catalog", fr = "Catalogue bilingue"),
        ),
        PublisherStat(
            value = "Pidise Press",
            label = LocalizedText(en = "Publisher Imprint", fr = "Maison d'édition"),
        ),
        PublisherStat(
            value = "Amazon",
            label = LocalizedText(en = "Direct Ordering", fr = "Commande directe"),
        ),
    )

    fun getBooks(): List<Book> = listOf(
        Book(
            id = "work-wisely-invest-smartly",
            title = "Work Wisely, Invest Smartly",
            shortTitle = "Work Wisely, Invest Smartly",
            subtitle = LocalizedText(
                en = "A Practical Financial Roadmap for Immigrants Who Plan to Build Careers, Protect Their Families, Create Wealth, and Give Back",
                fr = "Une feuille de route financière pratique pour les immigrants qui souhaitent bâtir une carrière, protéger leur famille, créer de la richesse et redonner",
            ),
            bookLanguage = AppLanguage.EN,
            languageBadge = LocalizedText(en = "English", fr = "Anglais"),
            isbn13 = "979-8998033025",
            isbnRaw = "9798998033025",
            publicationYear = "2026",
            publisher = "Pidise Press",
            authors = "Yao P. Ntifafa & Komlan A. Anyinefa",
            amazonUrl = WORK_WISELY_AMAZON_URL,
            coverRes = R.drawable.cover_work_wisely,
            synopsis = LocalizedText(
                en = "Written specifically for immigrant professionals and families navigating life in the United States, Work Wisely, Invest Smartly offers a grounded, step-by-step financial roadmap. It connects purposeful career growth with smart protection, disciplined long-term investing, and meaningful community generosity.",
                fr = "Écrit spécialement pour les professionnels et les familles immigrantes aux États-Unis, Work Wisely, Invest Smartly propose une feuille de route financière concrète et progressive. Le livre relie le développement de carrière, la protection familiale, l'investissement durable et l'esprit de solidarité.",
            ),
            audience = LocalizedText(
                en = "Immigrant professionals, graduates entering the U.S. workforce, and families building generational stability.",
                fr = "Professionnels immigrants, diplômés intégrant le marché du travail américain et familles bâtissant une stabilité durable.",
            ),
            pillars = listOf(
                BookPillar(
                    icon = Icons.Rounded.WorkOutline,
                    title = LocalizedText(en = "Career Growth", fr = "Carrière durable"),
                    description = LocalizedText(
                        en = "Building lasting professional momentum and earning power in the U.S.",
                        fr = "Développer un parcours professionnel solide et durable aux États-Unis.",
                    ),
                ),
                BookPillar(
                    icon = Icons.Rounded.Shield,
                    title = LocalizedText(en = "Protect Family", fr = "Protéger sa famille"),
                    description = LocalizedText(
                        en = "Safeguarding loved ones with thoughtful financial planning and resilience.",
                        fr = "Sécuriser ses proches grâce à une planification financière avisée.",
                    ),
                ),
                BookPillar(
                    icon = Icons.AutoMirrored.Rounded.TrendingUp,
                    title = LocalizedText(en = "Create Wealth", fr = "Créer de la richesse"),
                    description = LocalizedText(
                        en = "Disciplined saving, investing habits, and long-term compounding strategies.",
                        fr = "Épargne disciplinée, habitudes d'investissement et vision à long terme.",
                    ),
                ),
                BookPillar(
                    icon = Icons.Rounded.VolunteerActivism,
                    title = LocalizedText(en = "Give Back", fr = "Redonner"),
                    description = LocalizedText(
                        en = "Honoring roots through mentorship, generosity, and lasting community impact.",
                        fr = "Soutenir sa communauté par le mentorat, la générosité et l'entraide.",
                    ),
                ),
            ),
        ),
        Book(
            id = "systeme-educatif-americain",
            title = "Le Système Éducatif Américain pour les Immigrants",
            shortTitle = "Le Système Éducatif Américain",
            subtitle = LocalizedText(
                en = "A clear French-language guide to understanding and navigating the American education system from K-12 through higher education",
                fr = "Un guide clair en français pour comprendre et réussir son parcours au sein du système éducatif américain",
            ),
            bookLanguage = AppLanguage.FR,
            languageBadge = LocalizedText(en = "French", fr = "Français"),
            isbn13 = "979-8998033001",
            isbnRaw = "9798998033001",
            publicationYear = "2026",
            publisher = "Pidise Press",
            authors = "Yao P. Ntifafa et Komlan A. Anyinefa",
            amazonUrl = SYSTEME_EDUCATIF_AMAZON_URL,
            coverRes = R.drawable.cover_systeme_educatif,
            synopsis = LocalizedText(
                en = "Published in French, Le Système Éducatif Américain pour les Immigrants demystifies American schooling for newcomer parents and students. From how grades and admissions work to choosing degree paths and planning college financing, it provides practical orientation so immigrant families can make confident academic decisions.",
                fr = "Publié en français, Le Système Éducatif Américain pour les Immigrants démystifie l'école et l'université aux États-Unis pour les parents et les étudiants nouvellement arrivés. Il offre des repères clairs sur les cycles d'études, les admissions, les diplômes et le financement afin de faire des choix éclairés.",
            ),
            audience = LocalizedText(
                en = "Francophone immigrant parents, international students, and mentors guiding learners in the U.S.",
                fr = "Parents immigrants francophones, étudiants internationaux et mentors accompagnant les apprenants aux États-Unis.",
            ),
            pillars = listOf(
                BookPillar(
                    icon = Icons.Rounded.School,
                    title = LocalizedText(en = "U.S. School Structure", fr = "Structure scolaire"),
                    description = LocalizedText(
                        en = "Understanding K-12, credits, assessments, and academic expectations.",
                        fr = "Comprendre le parcours K-12, les crédits, les évaluations et les attentes.",
                    ),
                ),
                BookPillar(
                    icon = Icons.Rounded.AutoStories,
                    title = LocalizedText(en = "Higher Education Paths", fr = "Études supérieures"),
                    description = LocalizedText(
                        en = "Navigating community colleges, universities, and graduate programs.",
                        fr = "Choisir entre community colleges, universités et programmes avancés.",
                    ),
                ),
                BookPillar(
                    icon = Icons.Rounded.AccountBalance,
                    title = LocalizedText(en = "Funding & Aid", fr = "Financement & bourses"),
                    description = LocalizedText(
                        en = "Exploring tuition planning, scholarships, and financial aid options.",
                        fr = "Explorer la planification des frais, les bourses et l'aide financière.",
                    ),
                ),
                BookPillar(
                    icon = Icons.Rounded.Groups,
                    title = LocalizedText(en = "Family Guidance", fr = "Repères familiaux"),
                    description = LocalizedText(
                        en = "Helping parents actively partner with schools to support student success.",
                        fr = "Aider les parents à collaborer efficacement avec les écoles pour la réussite.",
                    ),
                ),
            ),
        ),
    )

    fun getAuthors(): List<Author> = listOf(
        Author(
            id = "yao-ntifafa",
            initials = "YN",
            name = "Yao P. Ntifafa",
            role = LocalizedText(
                en = "Co-Author · Ph.D. Researcher & Technology Developer",
                fr = "Co-auteur · Chercheur Ph.D. & Développeur en technologie",
            ),
            bio = LocalizedText(
                en = "Dr. Yao P. Ntifafa holds a Ph.D. from the University of North Dakota and works as a senior technology developer and published scientific author. Beyond engineering and research, he writes on ethics, global economics, and practical mentorship for immigrant students and families.",
                fr = "Dr. Yao P. Ntifafa est titulaire d'un doctorat (Ph.D.) de l'University of North Dakota et travaille comme développeur principal en technologie et auteur scientifique. Au-delà de la recherche, il écrit sur l'éthique, l'économie et l'accompagnement des familles immigrantes.",
            ),
            highlights = listOf(
                LocalizedText(
                    en = "Ph.D., University of North Dakota",
                    fr = "Doctorat (Ph.D.), University of North Dakota",
                ),
                LocalizedText(
                    en = "Advisor, Togolese Students Community-USA, Inc.",
                    fr = "Conseiller, Togolese Students Community-USA, Inc.",
                ),
                LocalizedText(
                    en = "Published in peer-reviewed journals & public essays",
                    fr = "Publié dans des revues scientifiques et essais publics",
                ),
            ),
        ),
        Author(
            id = "komlan-anyinefa",
            initials = "KA",
            name = "Komlan A. Anyinefa",
            role = LocalizedText(
                en = "Co-Author · Educator & Community Leader",
                fr = "Co-auteur · Éducateur & Leader communautaire",
            ),
            bio = LocalizedText(
                en = "Komlan A. Anyinefa is a dedicated community leader and President of Togolese Students Community-USA, Inc. Through Pidise Press, he collaborates to produce clear, accessible bilingual guides empowering immigrant students and families to succeed academically and financially.",
                fr = "Komlan A. Anyinefa est un leader communautaire engagé et président de Togolese Students Community-USA, Inc. À travers Pidise Press, il contribue à publier des guides bilingues accessibles pour la réussite scolaire et financière des familles immigrantes.",
            ),
            highlights = listOf(
                LocalizedText(
                    en = "President, Togolese Students Community-USA, Inc.",
                    fr = "Président, Togolese Students Community-USA, Inc.",
                ),
                LocalizedText(
                    en = "Champion for immigrant student orientation & mentoring",
                    fr = "Engagé dans l'orientation et le mentorat des étudiants immigrants",
                ),
                LocalizedText(
                    en = "Co-author of bilingual English & French editions",
                    fr = "Co-auteur d'ouvrages bilingues en anglais et en français",
                ),
            ),
        ),
    )

    fun getFaqs(): List<FaqItem> = listOf(
        FaqItem(
            id = "order",
            question = LocalizedText(
                en = "How do I order a copy of either book?",
                fr = "Comment commander un exemplaire des deux livres ?",
            ),
            answer = LocalizedText(
                en = "Tap any \"Buy on Amazon\" button in this app to open the Amazon listing directly in your browser. You can also tap any ISBN-13 badge to copy it and search directly on Amazon or with your preferred bookstore.",
                fr = "Appuyez sur n'importe quel bouton « Acheter sur Amazon » dans l'application pour ouvrir la recherche Amazon dans votre navigateur. Vous pouvez aussi copier l'ISBN-13 pour commander facilement.",
            ),
        ),
        FaqItem(
            id = "languages",
            question = LocalizedText(
                en = "What languages are the books published in?",
                fr = "Dans quelles langues les livres sont-ils publiés ?",
            ),
            answer = LocalizedText(
                en = "Pidise Press offers a bilingual catalog: Work Wisely, Invest Smartly is published in English (ISBN 979-8998033025), and Le Système Éducatif Américain pour les Immigrants is published in French (ISBN 979-8998033001). Use the EN / FR button anytime to browse this app in either language.",
                fr = "Pidise Press propose un catalogue bilingue : Work Wisely, Invest Smartly est en anglais (ISBN 979-8998033025) et Le Système Éducatif Américain pour les Immigrants est en français (ISBN 979-8998033001). Utilisez le bouton EN / FR pour changer la langue de l'application.",
            ),
        ),
        FaqItem(
            id = "isbn",
            question = LocalizedText(
                en = "Why is the ISBN-13 included for each title?",
                fr = "À quoi sert le numéro ISBN-13 affiché pour chaque titre ?",
            ),
            answer = LocalizedText(
                en = "The ISBN-13 uniquely identifies each edition worldwide. Copying it makes it easy to look up the exact edition on Amazon, request a copy through a local library, or share with universities and community organizations.",
                fr = "L'ISBN-13 identifie de manière unique chaque édition dans le monde. Le copier facilite la recherche exacte sur Amazon, une demande en bibliothèque ou le partage avec des associations et universités.",
            ),
        ),
        FaqItem(
            id = "audience",
            question = LocalizedText(
                en = "Who are these books written for?",
                fr = "À qui s'adressent ces deux ouvrages ?",
            ),
            answer = LocalizedText(
                en = "Both titles are crafted for immigrant families, students, professionals, and community mentors seeking practical clarity—first in understanding the U.S. education system, and next in building lasting careers, family protection, wealth, and generosity.",
                fr = "Ces ouvrages s'adressent aux familles immigrantes, étudiants, professionnels et mentors souhaitant des repères concrets : comprendre le système éducatif américain, puis bâtir une carrière durable, protéger sa famille, investir et redonner.",
            ),
        ),
        FaqItem(
            id = "imprint",
            question = LocalizedText(
                en = "What is Pidise Press Publishing?",
                fr = "Qu'est-ce que Pidise Press Publishing ?",
            ),
            answer = LocalizedText(
                en = "Pidise Press is an independent publishing imprint founded to distribute practical, mission-driven English and French resources that equip immigrant communities with knowledge for lifelong advancement.",
                fr = "Pidise Press est une maison d'édition indépendante dédiée à la publication de ressources pratiques en anglais et en français afin d'outiller les communautés immigrantes pour leur épanouissement durable.",
            ),
        ),
    )

    companion object {
        private const val WORK_WISELY_AMAZON_URL = "https://www.amazon.com/dp/B0HSLPWZCF"
        private const val SYSTEME_EDUCATIF_AMAZON_URL = "https://www.amazon.com/dp/B0HJTQD21N"
        private const val PREFS_NAME = "pidise_press_prefs"
        private const val KEY_LANGUAGE = "ui_language"
        private const val KEY_BOOKMARKS = "bookmarked_ids"
    }
}
