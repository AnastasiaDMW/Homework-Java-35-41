<!doctype html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Profile</title>
</head>
<body>
<main>
    <h1>Профиль пользователя</h1>

        <section aria-labelledby="personal-info">
          <h2 id="personal-info">Личные данные</h2>
          <dl>
            <dt>Имя: ${account.firstName!''}</dt>
            <dt>Фамилия: ${account.lastName!''}</dt>
            <dt>Email: ${account.email!''}</dt>
          </dl>
        </section>
</main>
</body>
</html>