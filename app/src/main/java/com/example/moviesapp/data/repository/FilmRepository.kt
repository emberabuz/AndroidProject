package com.example.moviesapp.data.repository

import com.example.moviesapp.data.model.*

class FilmRepository {

    fun getAllFilms(): List<Film> = mockFilms

    fun getFilmById(id: String): Film? = mockFilms.find { it.id == id }

    companion object {
        val mockFilms = listOf(
            // Бесславные ублюдки
            Film(
                id = "tt0361748",
                type = "movie",
                title = "Бесславные ублюдки",
                originalTitle = "Inglourious Basterds",
                image = Image(
                    url = "https://avatars.mds.yandex.net/i?id=3b448678c08abf039bfffe592cae0716_l-5911735-images-thumbs&n=13"
                ),
                year = 2009,
                runtimeSeconds = 9120, // 2ч 32мин
                genres = listOf("Боевик", "Драма", "Военный"),
                rating = Rating(aggregateRating = 8.3, voteCount = 1600000),
                plot = "Во время Второй мировой войны отряд еврейских солдат охотится на нацистов на территории Франции, а владелец кинотеатра планирует свою месть.",
                directors = listOf(
                    Person(id = "nm0000233", displayName = "Квентин Тарантино")
                ),
                stars = listOf(
                    Person(id = "nm0000093", displayName = "Брэд Питт"),
                    Person(id = "nm0001456", displayName = "Кристоф Вальц"),
                    Person(id = "nm0488953", displayName = "Мелани Лоран")
                ),
                countries = listOf(Country(code = "US", name = "США"), Country(code = "DE", name = "Германия"))
            ),
            // Джентльмены
            Film(
                id = "tt8367814",
                type = "movie",
                title = "Джентльмены",
                originalTitle = "The Gentlemen",
                image = Image(
                    url = "https://avatars.mds.yandex.net/get-mpic/16307252/2a0000019bb0962167003ff7a0e2259850ef/orig"
                ),
                year = 2019,
                runtimeSeconds = 6780, // 1ч 53мин
                genres = listOf("Боевик", "Комедия", "Криминал"),
                rating = Rating(aggregateRating = 7.8, voteCount = 380000),
                plot = "Американский эмигрант, построивший в Лондоне империю по выращиванию марихуаны, пытается продать бизнес, но сталкивается с шантажом и предательством.",
                directors = listOf(
                    Person(id = "nm0005363", displayName = "Гай Ричи")
                ),
                stars = listOf(
                    Person(id = "nm0000190", displayName = "Мэттью МакКонахи"),
                    Person(id = "nm0001584", displayName = "Чарли Ханнэм"),
                    Person(id = "nm0001043", displayName = "Колин Фаррелл")
                ),
                countries = listOf(Country(code = "US", name = "США"), Country(code = "GB", name = "Великобритания"))
            ),
            // Ганстер, коп и дьявол
            Film(
                id = "tt10207618",
                type = "movie",
                title = "Ганстер, коп и дьявол",
                originalTitle = "The Gangster, The Cop, The Devil",
                image = Image(
                    url = "https://resizing.flixster.com/s5T0iqlOpUkMz_tVFrh5A71Y-mg=/ems.cHJkLWVtcy1hc3NldHMvbW92aWVzL2YyMDlmZTczLTRmMzctNDc1YS04NDJmLWFiYTZlNzUzM2MxYi53ZWJw"
                ),
                year = 2019,
                runtimeSeconds = 6540, // 1ч 49мин
                genres = listOf("Боевик", "Криминал", "Триллер"),
                rating = Rating(aggregateRating = 7.0, voteCount = 22000),
                plot = "Гангстер и полицейский объединяются, чтобы поймать серийного убийцу, который напал на гангстера и остался безнаказанным.",
                directors = listOf(
                    Person(id = "nm0000000", displayName = "Ли Вон-тхэ") // placeholder
                ),
                stars = listOf(
                    Person(id = "nm0000001", displayName = "Ма Дон-сок"),
                    Person(id = "nm0000002", displayName = "Ким Му-ёль"),
                    Person(id = "nm0000003", displayName = "Ким Сон-гю")
                ),
                countries = listOf(Country(code = "KR", name = "Южная Корея"))
            ),
            // Драйв
            Film(
                id = "tt0780504",
                type = "movie",
                title = "Драйв",
                originalTitle = "Drive",
                image = Image(
                    url = "https://m.media-amazon.com/images/M/MV5BZjY5ZjQyMjMtMmEwOC00Nzc2LTllYTItMmU2MzJjNTg1NjY0XkEyXkFqcGdeQXVyNjQ1MTMzMDQ@._V1_SX300.jpg"
                ),
                year = 2011,
                runtimeSeconds = 6000, // 1ч 40мин
                genres = listOf("Боевик", "Драма", "Триллер"),
                rating = Rating(aggregateRating = 7.8, voteCount = 700000),
                plot = "Таинственный водитель-каскадёр днём работает в автомастерской, а ночью помогает грабителям скрываться. Однажды он соглашается помочь своему соседу и его жене, что приводит к череде опасных событий.",
                directors = listOf(
                    Person(id = "nm0005346", displayName = "Николас Виндинг Рефн")
                ),
                stars = listOf(
                    Person(id = "nm0000354", displayName = "Райан Гослинг"),
                    Person(id = "nm0001490", displayName = "Кэри Маллиган"),
                    Person(id = "nm0001821", displayName = "Брайан Крэнстон")
                ),
                countries = listOf(Country(code = "US", name = "США"))
            ),
            // Джон Уик
            Film(
                id = "tt2911666",
                type = "movie",
                title = "Джон Уик",
                originalTitle = "John Wick",
                image = Image(
                    url = "https://m.media-amazon.com/images/M/MV5BMTU2NjA1ODgzMF5BMl5BanBnXkFtZTgwMTM2MTI4MjE@._V1_SX300.jpg"
                ),
                year = 2014,
                runtimeSeconds = 6060, // 1ч 41мин
                genres = listOf("Боевик", "Криминал", "Триллер"),
                rating = Rating(aggregateRating = 7.4, voteCount = 750000),
                plot = "Бывший наёмный убийца Джон Уик возвращается к криминальному миру, чтобы отомстить русской мафии за убийство его собаки и кражу машины.",
                directors = listOf(
                    Person(id = "nm0000004", displayName = "Чад Стахелски")
                ),
                stars = listOf(
                    Person(id = "nm0000206", displayName = "Киану Ривз"),
                    Person(id = "nm0001999", displayName = "Микаэль Нюквист"),
                    Person(id = "nm0002292", displayName = "Альфи Аллен")
                ),
                countries = listOf(Country(code = "US", name = "США"))
            ),
            // Машинист
            Film(
                id = "tt0361862",
                type = "movie",
                title = "Машинист",
                originalTitle = "The Machinist",
                image = Image(
                    url = "https://avatars.mds.yandex.net/i?id=d131f1874c9c8802e68e6a4a6d413c57_l-11931026-images-thumbs&n=13"
                ),
                year = 2004,
                runtimeSeconds = 6060, // 1ч 41мин
                genres = listOf("Драма", "Триллер"),
                rating = Rating(aggregateRating = 7.7, voteCount = 400000),
                plot = "Рабочий-металлист, страдающий бессонницей, теряет связь с реальностью и пытается выяснить, кто оставляет ему странные записки.",
                directors = listOf(
                    Person(id = "nm0000005", displayName = "Брэд Андерсон")
                ),
                stars = listOf(
                    Person(id = "nm0000288", displayName = "Кристиан Бэйл"),
                    Person(id = "nm0001125", displayName = "Дженнифер Джейсон Ли"),
                    Person(id = "nm0001499", displayName = "Айтана Санчес-Хихон")
                ),
                countries = listOf(Country(code = "US", name = "США"), Country(code = "ES", name = "Испания"))
            )
        )
    }
}