## Инструкция по Git

### 1. Клонирование проекта

Склонировать репозиторий на свой компьютер:

```bash
git clone <URL_РЕПОЗИТОРИЯ>
```

Перейти в папку проекта:

```bash
cd car-sorter-strategy
```

### 2. Получение актуальной версии main

Перед началом работы необходимо перейти в основную ветку и получить последние изменения:

```bash
git checkout main
git pull origin main
```

### 3. Создание собственной ветки

Каждый разработчик создаёт отдельную ветку для своей задачи.

Пример для первого разработчика:

```bash
git checkout -b feature/car-model
```

Названия веток остальных участников:

- `feature/car-model`
- `feature/sorting-strategies`
- `feature/advanced-sorting`
- `feature/collection-io`
- `feature/console-app`

### 4. Первый push ветки

При первой отправке новой ветки в удалённый репозиторий необходимо выполнить:

```bash
git push --set-upstream origin feature/car-model
```

Команда создаст удалённую ветку и свяжет её с локальной.

Для последующих отправок изменений достаточно использовать:

```bash
git push
```

### 5. Сохранение изменений

Проверить изменённые файлы:

```bash
git status
```

Добавить изменения:

```bash
git add .
```

Создать коммит:

```bash
git commit -m "Add Car model with Builder"
```

Отправить изменения:

```bash
git push
```

### 6. Получение изменений из main во время работы

Чтобы обновить свою ветку изменениями, которые добавили другие участники:

```bash
git checkout main
git pull origin main
```

Вернуться в свою рабочую ветку:

```bash
git checkout feature/car-model
```

Объединить изменения из main со своей веткой:

```bash
git merge main
```

Если возникли конфликты, необходимо разрешить их, сохранить изменения и выполнить:

```bash
git add .
git commit -m "Merge main into feature branch"
git push
```

### 7. Создание Pull Request / Merge Request

После завершения задачи:

1. Открыть GitHub или GitLab.
2. Создать Pull Request / Merge Request.
3. Выбрать свою ветку как Source branch.
4. Выбрать `main` как Target branch.
5. Дождаться проверки кода.
6. Выполнить Merge после одобрения.

Все пять рабочих веток в итоге должны быть объединены в `main`.