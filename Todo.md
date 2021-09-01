
# Hilfestellung

* Das vorbereitete Repository besteht aus einem `main` und einem `dev`-Branch. Achten Sie während der Entwicklung darauf, dass im `main`-Branch stehts eine fehlerfrei ausführbare Version Ihrer Anwendung vorhanden ist. Organisieren Sie die Entwicklung über den `dev`-Branch und überführen Sie regelmäßig die dort entwickelten und getesteten Veränderungen per _Pull Request_ in den `main`. Wir bewerten am Ende die letzte Version, die Sie am Abgabetag in den `main`-Branch überführt haben. Eine einfache Beschreibung dieses _Workflows_ finden Sie [hier](https://www.atlassian.com/de/git/tutorials/comparing-workflows/gitflow-workflow).
* Gehen Sie sorgfältig bei der Erstellung von Issues und *Commit Messages* vor: Die Qualität dieser Artefakte fließt nicht in die Bewertung ein, trotzdem sollten Sie versuchen, Ihr Vorgehen anhand nachvollziehbarer Versionseinträge und klarere Aufgabenbeschreibung gut zu dokumentieren.
* Arbeiten Sie kontinuierlich an der Dokumentation Ihres Projekts, in dem Sie die hier vorbereiteten Markdown-Dokumente pflegen. Hinweise zur Verwendung der Markdown-Syntax finden Sie z.B. [hier](https://guides.github.com/features/mastering-markdown/).
* Spätestens zur Projektabgabe legen Sie eine Release-Version des finalen Stands Ihrer Anwendung an und hängen an diese eine installierbare (Debug-) APK-Datei an.

**Viel Erfolg!**

![Demo-Bild](./docs/demo.jpg)

# TODO

- fix appearance of ListItems
- Spinner zum Namen auswählen in AddDebtActivity wahrscheinlich nicht möglich, damit was neues hinzuzufügen. Wahrscheinlich EditText benutzen, vlt gibt es da eine autocomplete funktion.
- intent von AddDebt zu DebtDetail übergibt Namen aber der wird aus mir unbekanntem Grund nicht empfangen. Warum?
- richtige Datenbank anstatt fake (später irgendwann)

