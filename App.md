# Schuldenmanager

_Beschreiben Sie entlang der vorgegebenen Struktur Ihre Anwendung. Nutzen Sie dazu Screenshots, Videos und andere, Ihnen sinnvoll erscheinenden Medien. Beginnen Sie mit einer knappen Zusammenfassung, die den durch Ihre App generierten Mehrwert für die intendierten Nutzer\*innen deutlich macht._

Die Schuldenmanager-App verwaltet eigene Schulden und Schulden anderer bei einem selbst. Sie speichert diese Schulden und deren Grund, optional noch mit einer Deadline, und verrechnet zusätzlich alle Schuden pro Person und auch insgesamt. Hierdurch erhält man auch einen besseren Überblick über seine Schulden und kann diese nicht vergessen.
Falls zwei Personen die App haben, können sie über Bluetooth ihre gegenseitigen Schuldeneinträge der App synchronisieren, um auf dem gleichen Stand zu bleiben.
Man wird durch ein Widget, einen Infotext auf der Startseite der App und eine Notification auf die nächste Deadline, falls vorhanden, hingewiesen. Wenn die Deadline einer Schuld eingetreten ist, wird die Notification ausgelöst.

## Zielgruppe und Problemstellung

_Beschreiben Sie die Zielgruppe Ihrer Anwendung genauer. Für wen entwickeln Sie die Anwendung und vor welchen Herausforderungen stehen diese Menschen, die nun mit Hilfe Ihrer App bewältigt werden können?_

Die App richtet sich an Personen, die sich oder anderen im Alltag gelegentlich Geld leihen oder sich mit einzelnen Personen Ausgaben teilen. Für Menschen, bei denen im Freundeskreis oder der Wohngemeinschaft häufiger Geld geliehen wird, ist diese App ideal. Solche kleinen Schulden können sich schnell anhäufen und man verliert die Übersicht, oder vergisst sogar einige Schulden. Dadurch, dass die App jede Schuld mit Datum und Grund speichert, lässt sich auch immer nachvollziehen, wann und weshalb ein bestimmter Betrag entstanden ist.

## Features und Szenarien

_Beschreiben Sie die wichtigsten Funktionen Ihrer Anwendung. Was können die Nutzer\*innen mit Ihrer Anwendung tun? Verwenden Sie zur Beschreibung Beschreiben dieser zentralen Features auch Screenshots oder animierte Gifs aus Ihrer Anwendung. Dokumentieren Sie im Anschluss anhand ausgewählter Szenarien einige ausgesuchte, wichtige Arten der Nutzung der App durch die Zielgruppe. Beschreiben Sie dazu anhand eines gedachten Walkthroughs durch die Anwendung, in welcher Reihenfolge die Nutzer\*innen die genannten Funktionen der Anwendung verwenden, um wichtige Ziele zu erreichen._

- Balance:  
    * Anzeigen der Bilanz mit Grafik der Bilanzen pro Person
    * Anzeigen der nächsten Deadline mit Betrag und Schuldner, falls es eine gibt. Verlinkt.

- Overview:
    * Anzeigen der Bilanzen pro Person in einer scrollbaren Liste
    * Bei Tippen auf die Person wird man auf eine detaillierte Ansicht weitergeleitet

- Detail:
    * Anzeigen der Bilanz und aller Einzelschulden (mit Grund, Datum der Schuld und Deadline (optional)) einer Person
    * Buttons, um einzelne Schulden, oder alle auf einmal zu löschen
    * Buttons, um zurück zur Übersicht zu kommen, und einen neuen Eintrag für diese Person hinzuzufügen
    * Buttons, um Schuldeneinträge per Bluetooth zu versenden

- AddDebt:
    * Eingabefelder, um neue Schuld hinzuzufügen
    * Auswahl eigene/fremde Schuld, Name (mit Autocompletion), Betrag (mit Autoverbesserung), Grund (mit Autocompletion, Deadline (durch limitierten DatePicker))
    * Hinzufügen nur möglich, wenn alle Felder ausgefüllt sind, die Deadline ist hierbei optional

- Walkthrough Schuldeneintrag erstellen/löschen:
    * Start: Bilanzscreen
    * Nach links Swipen, oder in der Navigationsleiste auf "+" tippen
    * Im "Hinzufügen-Screen" mit dem Toggle-Switch einstellen, ob der Eintrag für eigene Schulden bei einer Person ist, oder für Schulden einer anderen Person bei einem selbst.
    * Den Namen von Gläubiger\*in/Schuldner\*in eingeben (Bereits vorhandene Namen werden als Autocomplete-Vorschläge angezeigt)
    * Die Schuld als Eurobetrag eingeben
    * Den Grund eingeben (Für häufig wiederkehrende Gründe gibt es auch hier Autocomplete-Vorschläge)
    * Optional kann man nun eine Deadline hinzufügen, die über einen DatePicker ausgewählt wird
    * Auch optional kann man den Schuldeneintrag über Bluetooth an eine andere Person schicken
    * Durch Tippen auf den "Hinzufügen"-Button wird der Schuldeneintrag gespeichert, man wird nun auf die Detailansicht von Schuldner*in bzw. Gläubiger*in weitergeleitet.
    * Auch von dort kann man über das "+" einen neuen Eintrag für diese Person erstellen
    * Durch die Delete-Buttons mit dem Mülleimer-Icon lassen sich einzelne oder auch alle Einträge entfernen 

## Erreichter Stand

_Beschreiben Sie kurz, ob und wenn ja wie, der erreichte Stand Ihrer Anwendung von dem ursprünglich geplanten Konzept abweicht. Begründen Sie ggf. aufgetreten Abweichungen._

Wir haben das ursprüngliche Konzept mit Ausnahme des Logins durch Fingerabdruck erfüllt, Einzelheiten wurden leicht abgeändert, wie etwa das Löschen durch Delete Buttons.
Wir haben das Konzept außerdem um eine Bluetooth-Synchronisation, sowie eine veränderte Activity-Struktur (MainActivity swiped zwischen 3 Fragments) und einen Infotext zur nächsten Deadline ergänzt. Die veränderte Struktur ergab sich durch den Einsatz des ViewPager2. Die Bluetooth-Funktion erschien uns als sinnvolle Ergänzung, um den Schuldenstand zwischen zwei Personen auf dem aktuellen Stand zu halten. Der Fingerabdruck-Login erschien uns dagegen eher hinderlich für schnelle Einträge. 

## Weitere Hinweise

_Notieren Sie hier falls nötig weitere Hinweise zur Ihrer App wie Informationen zum Testen Ihrer Anwendung (z.B. vorbereitete Zugangsdaten) oder NUtzungseinschränkungen (z.B. Abhängigkeit von besonderer Hardware)._
