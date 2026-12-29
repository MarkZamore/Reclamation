# Экран предупреждения при входе в сетевую игру

В Reclamation 2.3.2 используется Minecraft 1.20.1 и Forge 47.4.0.
TitleScreen читает skipMultiplayerWarning в обработчике штатной кнопки
и выбирает SafetyScreen или JoinMultiplayerScreen. Исходная сборка не
включает штатный флаг пропуска.

Версия 1.0.0 останавливала загрузку с InjectionError (0/1) в TitleScreen.
В версии 1.0.1 клиентский обработчик Forge ScreenEvent.Opening заменяет
SafetyScreen на JoinMultiplayerScreen с возвратом на предыдущий экран.
Миксинов нет. Options и options.txt не меняются. Проверки аккаунта,
Realms и уведомления No Chat Reports сохраняются.

При обновлении проверьте загрузку до главного меню и переход к списку
серверов с skipMultiplayerWarning:false. В mods должна быть только одна
версия дополнения. При смене Forge проверьте событие и зависимости mods.toml.

Сборка из рабочего репозитория:

    pwsh -File tools/multiplayer-warning/Build.ps1 -Libraries <shared-libraries> -WorkDirectory <isolated-build-directory>

Каталог WorkDirectory должен быть выделен внутри текущего стенда QA.
На выходе получается mods/reclamation-multiplayer-1.0.1.jar. Обновление
включается в манифест при штатной подготовке небольших дополнений через
tools/keybinds/stage_release.py. Проверьте размер, SHA-256 и член архива
по свежему манифесту pack-latest.

Постоянный слой закреплён в policy.json. Полная подготовка через
tools/prepare_release.py переносит его на каждый поддерживаемый авторский
выпуск независимо от наличия или состояния options.txt. Подготовка
проверяет размер и SHA-256 JAR, запись манифеста и байты внутри архива.

Для проверки опубликованного выпуска скачайте фактический архив дополнения
по манифесту и выполните:

    python -B tools/keybinds/stage_release.py <manifest> <asset-directory> --verify-warning
