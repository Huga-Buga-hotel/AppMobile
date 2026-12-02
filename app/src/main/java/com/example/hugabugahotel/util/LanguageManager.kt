package com.example.hugabugahotel.util

import android.app.Activity
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.example.hugabugahotel.R
import com.example.hugabugahotel.data.api.SessionManager

object LanguageManager {

    fun get(context: android.content.Context, key: String): String {
        val lang = SessionManager(context).getLanguage()
        return when (lang) {
            "en" -> getEn(key)
            else -> getPt(key)
        }
    }

    fun updateBottomNavLanguage(activity: Activity, bottomNav: BottomNavigationView?) {
        bottomNav?.menu?.findItem(R.id.nav_home)?.title = get(activity, "nav_home")
        bottomNav?.menu?.findItem(R.id.nav_caverns)?.title = get(activity, "nav_caverns")
        bottomNav?.menu?.findItem(R.id.nav_experiences)?.title = get(activity, "nav_experiences")
        bottomNav?.menu?.findItem(R.id.nav_reservations)?.title = get(activity, "nav_reservations")
        bottomNav?.menu?.findItem(R.id.nav_profile)?.title = get(activity, "nav_profile")
    }

    private fun getPt(key: String): String {
        return when (key) {
            "app_name" -> "Huga Buga Hotel"
            "home_title" -> "Início"
            "caverns_title" -> "Cavernas"
            "bookings_title" -> "Minhas reservas"
            "profile_title" -> "Perfil da tribo"
            "experiences_title" -> "Aventuras"
            "banquet_title" -> "O Banquete"
            "personal_data" -> "Dados pessoais"
            "tribe_members" -> "Membros da tribo"
            "saved_payments" -> "Meus pagamentos"
            "favorite_caverns" -> "Cavernas favoritas"
            "notifications" -> "Notificações"
            "language" -> "Idioma · Português"
            "help" -> "Ajuda da tribo"
            "logout" -> "Sair da caverna"
            "edit" -> "Editar"
            "add" -> "+ Adicionar"
            "saved_payments_title" -> "Meus Pagamentos"
            "favorite_caverns_title" -> "Cavernas Favoritas"
            "notifications_title" -> "Notificações da Tribo"
            "language_title" -> "Idioma da Tribo"
            "help_title" -> "Ajuda da Tribo"
            "empty_payments" -> "Nenhum pagamento feito ainda"
            "empty_favorites" -> "Nenhuma caverna favorita na tribo"
            "empty_notifications" -> "Nenhuma notificação na tribo"
            "save_changes" -> "Salvar Alterações"
            "add_member_title" -> "Adicionar Membro da Tribo"
            "edit_profile_title" -> "Editar Informações"
            "name_label" -> "Nome completo"
            "phone_label" -> "Celular"
            "birth_label" -> "Data de Nascimento (AAAA-MM-DD)"
            "offers_label" -> "Aceito receber ofertas da tribo por e-mail"
            "home_eyebrow" -> "BEM-VINDO AO HOTEL MAIS ANTIGO DO MUNDO"
            "home_title_1" -> "Onde o luxo encontra"
            "home_title_2" -> "a era da pedra"
            "home_desc" -> "Aproveite suítes em cavernas vulcânicas, banheiras termais naturais e fogueira privativa."
            "home_cta" -> "Explorar Cavernas da Tribo"
            "search_dates_label" -> "Período da Estadia"
            "search_tribe_label" -> "Composição da Tribo"
            "search_cta" -> "Procurar Caverna"
            "home_photo_alt" -> "Foto: entrada da caverna com tochas acesas ao entardecer"
            "home_rating" -> "4,9 · 3.200 relatos da tribo"
            "home_badge" -> "Até 5 anos não paga e ganha kit mini-caçador"
            "search_dates_value" -> "12 – 15 out · 3 noites"
            "search_tribe_value" -> "2 adultos · 2 crianças"
            "marquee_text" -> "PROMOÇÃO DA TRIBO: Reserve 3 noites e ganhe 1 banho termal de pedra!"
            "caverns_list_title" -> "Cavernas disponíveis"
            "caverns_list_subtitle" -> "Escolha sua toca e viva como os antigos"
            "chip_all" -> "Todas"
            "chip_toca" -> "Toca"
            "chip_fogueira" -> "Fogueira"
            "chip_price" -> "Menor preço"
            "caverns_alert" -> "Feriado da Tribo: Alta procura por cavernas termais!"
            "fav_added" -> "Adicionada aos favoritos da tribo!"
            "fav_removed" -> "Removida dos favoritos"
            "nav_home" -> "Início"
            "nav_caverns" -> "Cavernas"
            "nav_experiences" -> "Aventuras"
            "nav_reservations" -> "Reservas"
            "nav_profile" -> "Perfil"
            "tab_upcoming" -> "Próximas"
            "tab_past" -> "Passadas"
            "tab_canceled" -> "Canceladas"
            "empty_bookings" -> "Nenhuma reserva encontrada na tribo"
            "specs_format" -> "até %d · %d camas · %d m²"
            "total_suffix" -> "total"
            "btn_view_cavern" -> "Ver Caverna"
            "auth_tab_login" -> "Entrar"
            "auth_tab_register" -> "Criar conta"
            "auth_btn_login" -> "Entrar na caverna"
            "auth_btn_register" -> "Criar conta da Tribo"
            "auth_guest_link" -> "Continuar sem conta (Visitante da Tribo)"
            "detail_location" -> "Huga Buga Hotel · Serra Gaúcha"
            else -> key
        }
    }

    private fun getEn(key: String): String {
        return when (key) {
            "app_name" -> "Huga Buga Stone Hotel"
            "home_title" -> "Home"
            "caverns_title" -> "Caverns"
            "bookings_title" -> "My Bookings"
            "profile_title" -> "Tribe Profile"
            "experiences_title" -> "Adventures"
            "banquet_title" -> "The Banquet"
            "personal_data" -> "Personal Data"
            "tribe_members" -> "Tribe Members"
            "saved_payments" -> "My Payments"
            "favorite_caverns" -> "Favorite Caverns"
            "notifications" -> "Notifications"
            "language" -> "Language · English"
            "help" -> "Tribe Help"
            "logout" -> "Leave Cave"
            "edit" -> "Edit"
            "add" -> "+ Add"
            "saved_payments_title" -> "My Payments"
            "favorite_caverns_title" -> "Favorite Caverns"
            "notifications_title" -> "Tribe Notifications"
            "language_title" -> "Tribe Language"
            "help_title" -> "Tribe Help"
            "empty_payments" -> "No payments yet"
            "empty_favorites" -> "No favorite caverns in the cave"
            "empty_notifications" -> "No notifications in the cave"
            "save_changes" -> "Save Changes"
            "add_member_title" -> "Add Tribe Member"
            "edit_profile_title" -> "Edit Profile Information"
            "name_label" -> "Full Name"
            "phone_label" -> "Mobile Phone"
            "birth_label" -> "Birth Date (YYYY-MM-DD)"
            "offers_label" -> "I want to receive tribe offers by email"
            "home_eyebrow" -> "WELCOME TO THE OLDEST HOTEL IN THE WORLD"
            "home_title_1" -> "Where luxury meets"
            "home_title_2" -> "the stone age"
            "home_desc" -> "Enjoy suites in volcanic caves, natural thermal tubs, and private campfires."
            "home_cta" -> "Explore Tribe Caverns"
            "search_dates_label" -> "Stay Period"
            "search_tribe_label" -> "Tribe Members"
            "search_cta" -> "Search Cavern"
            "home_photo_alt" -> "Photo: cave entrance with lit torches at dusk"
            "home_rating" -> "4,9 · 3,200 tribe stories"
            "home_badge" -> "Children under 5 stay free and get a mini-hunter kit"
            "search_dates_value" -> "Oct 12 – 15 · 3 nights"
            "search_tribe_value" -> "2 adults · 2 children"
            "marquee_text" -> "TRIBE DEAL: Book 3 nights and get 1 thermal stone bath free!"
            "caverns_list_title" -> "Available Caverns"
            "caverns_list_subtitle" -> "Choose your cave and live like the ancients"
            "chip_all" -> "All"
            "chip_toca" -> "Cave"
            "chip_fogueira" -> "Campfire"
            "chip_price" -> "Lowest price"
            "caverns_alert" -> "Tribe Holiday: High demand for thermal caves!"
            "fav_added" -> "Added to tribe favorites!"
            "fav_removed" -> "Removed from favorites"
            "nav_home" -> "Home"
            "nav_caverns" -> "Caverns"
            "nav_experiences" -> "Adventures"
            "nav_reservations" -> "Bookings"
            "nav_profile" -> "Profile"
            "tab_upcoming" -> "Upcoming"
            "tab_past" -> "Past"
            "tab_canceled" -> "Canceled"
            "empty_bookings" -> "No bookings found in the tribe"
            "specs_format" -> "up to %d · %d beds · %d sq m"
            "total_suffix" -> "total"
            "btn_view_cavern" -> "View Cavern"
            "auth_tab_login" -> "Log In"
            "auth_tab_register" -> "Sign Up"
            "auth_btn_login" -> "Enter Cavern"
            "auth_btn_register" -> "Create Tribe Account"
            "auth_guest_link" -> "Continue as Guest"
            "detail_location" -> "Huga Buga Hotel · Serra Gaúcha, Brazil"
            else -> key
        }
    }
}
