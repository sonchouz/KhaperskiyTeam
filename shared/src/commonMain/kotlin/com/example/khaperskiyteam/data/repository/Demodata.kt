package com.example.khaperskiyteam.data.repository

import com.example.khaperskiyteam.data.model.*

object DemoData {

    val trainings = listOf(
        Training(
            1, "GI", "Соревновательная",
            "23 ноября", "16:00–18:00",
            "Антон Хаперский", 4, 20
        ),
        Training(
            2, "NO-GI", "Начинающая",
            "24 ноября", "18:00–19:30",
            "Антон Хаперский", 6, 15
        ),
        Training(
            3, "GI", "Продвинутая",
            "25 ноября", "19:00–21:00",
            "Александр Иванов", 2, 18
        )
    )

    val groups = listOf(
        TrainingGroup(
            1, "Соревновательная группа",
            "Антон Хаперский", "16+",
            "Пн, Ср, Пт · 16:00",
            4, 20
        ),
        TrainingGroup(
            2, "Начинающая группа",
            "Антон Хаперский", "14+",
            "Вт, Чт · 18:00",
            6, 15
        ),
        TrainingGroup(
            3, "Продвинутая группа",
            "Александр Иванов", "16+",
            "Пн, Ср · 19:00",
            2, 18
        )
    )

    val memberships: List<MembershipDto> = listOf(
        MembershipDto(
            id = 1L,
            name = "Разовое занятие",
            trainingType = "group",
            sessionsCount = 1,
            price = 600.0,
            validityDays = null,
            description = "Разовое посещение тренировки",
            isActive = true
        ),
        MembershipDto(
            id = 2L,
            name = "4 занятия",
            trainingType = "group",
            sessionsCount = 4,
            price = 2200.0,
            validityDays = 30,
            description = "Абонемент на 4 тренировки",
            isActive = true
        ),
        MembershipDto(
            id = 3L,
            name = "8 занятий",
            trainingType = "group",
            sessionsCount = 8,
            price = 4000.0,
            validityDays = 30,
            description = "Абонемент на 8 тренировок",
            isActive = true
        ),
        MembershipDto(
            id = 4L,
            name = "12 занятий",
            trainingType = "group",
            sessionsCount = 12,
            price = 5000.0,
            validityDays = 30,
            description = "Абонемент на 12 тренировок",
            isActive = true
        )
    )
    val athletes = listOf(
        Athlete(1, "Смирнов Александр", 22, "Коричневый пояс", 3),
        Athlete(2, "Кузнецов Илья", 19, "Синий пояс", 1),
        Athlete(3, "Орлова Дарья", 20, "Фиолетовый пояс", 2)
    )

    val events = listOf(
        Event(
            1, "День борьбы",
            "Тренировка", "28 ноября",
            "Зал Khaperskiy Team",
            "Совместная тренировка участников команды"
        ),
        Event(
            2, "Открытый семинар",
            "Семинар", "5 декабря",
            "Спортивный зал",
            "Технический семинар по бразильскому джиу-джитсу"
        ),
        Event(
            3, "Турнир команды",
            "Соревнование", "12 декабря",
            "Москва",
            "Участие спортсменов команды в соревнованиях"
        )
    )
}