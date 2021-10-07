# Die Schuldenmanager-App

<img align="left" width="200" height="400" src="docs/Balance_screenshot.png" style="margin:10px">

**Der Schuldenmanager**<br/>

Die Schuldenmanager-App verwaltet eigene Schulden und Schulden Anderer bei einem selbst. Sie speichert diese Schulden und deren Grund, optional noch mit einer Deadline, und verrechnet zusätzlich alle Schulden pro Person und auch insgesamt. Hierdurch erhält man einen besseren Überblick über seine Schulden und kann diese nicht vergessen.
Falls zwei Personen die App haben, können sie sich über Bluetooth ihre gegenseitigen Schuldeneinträge senden, um auf dem gleichen Stand zu bleiben.
Ein Widget, ein Infotext auf der Startseite der App und eine Notification weisen auf die nächste Deadline hin. Wenn die Deadline einer Schuld eingetreten ist, wird die Notification ausgelöst.
<br clear="left"/>


## Zielgruppe und Problemstellung

Die App richtet sich an Personen, die sich oder anderen im Alltag gelegentlich Geld leihen oder sich mit einzelnen Personen Ausgaben teilen. Für Menschen, bei denen im Freundeskreis oder der Wohngemeinschaft häufiger Geld geliehen wird, ist diese App ideal. Solche kleinen Schulden können sich schnell anhäufen und man verliert die Übersicht, oder vergisst sogar einige Schulden. Dadurch, dass die App jede Schuld mit Datum und Grund speichert, lässt sich zudem immer nachvollziehen, wann und weshalb ein bestimmter Betrag entstanden ist.

## Features und Szenarien

Im Hauptbereich der App ist unten eine Navigationsleiste mit einem "+" für "Neuen Eintrag hinzufügen", einer Diagrammform, die das Diagramm auf dem Balance-Screen repräsentiert. Außerdem findet sich hier ein Listen-Icon für die Überblicksseite über alle Schuldner\*innen und Gläubiger\*innen. Drückt man auf das jeweilige Symbol, gelangt man zu diesem Screen, alternativ kann man nach links bzw. rechts swipen.

<img align="left" width="200" height="400" src="docs/Balance.gif" style="margin:10px">

**Balance-Screen**<br/>

Auf dem Balance-Screen - dem Start-Screen und zentralen Screen der App - sieht man seine aktuelle Bilanz und, falls Einträge vorhanden sind, ein Diagramm, das die Bilanzen der einzelnen Schuldner visualisiert. Falls eine Deadline vorhanden ist, wird am unteren Ende des Screens ein Infotext zur nächsten Deadline angezeigt. Klickt man auf diese, gelangt man gleich zu den Einträgen dieser Person.
<br clear="left"/>

<img align="left" width="200" height="400" src="docs/Overview.gif" style="margin:10px">

**Overview-Screen**<br/>

Auf dem Overview-Screen, dem Screen rechts vom Balance-Screen, sieht man eine Liste mit allen Schuldner\*innen und Gläubiger\*innen und deren jeweiliger Bilanz. Klickt man auf einen Namen, wird man zur Detailansicht der Person geführt.
<br clear="left"/>

<img align="left" width="200" height="400" src="docs/Detail.gif" style="margin:10px">
<img align="right" width="200" height="400" src="docs/Delete.gif" style="margin:10px">

**Detail-Screen**<br/>

In der Detailansicht sieht man oben wieder Namen und Bilanz von Schuldner\*in bzw. Gläubiger\*in. Darunter findet man eine Liste von Schuldeneinträgen mit Grund, Datum der Schuld und der Deadline (optional) für diese Person. Mit dem Mülleimer-Icon eines Eintrags kann man Einträge einzeln löschen, mit dem obersten Mülleimer-Icon kann man auch alle Einträge der Person auf einmal löschen, z.B. wenn alle Schulden getilgt wurden.
Hier gibt es auch die Möglichkeit, mit dem Bluetooth-Button Schulden zu versenden. Hierfür muss der Empfänger/ die Empfängerin bei sich in der App den "per Bluetooth empfangen" Knopf im Add-Debt-Screen aktivieren.
Unten finden sich auch Buttons, um zurück zur Übersicht zu gelangen, oder direkt für diese Person eine neue Schuld hinzuzufügen.
<br clear="left"/>
<br clear="right"/>

<img align="left" width="200" height="400" src="docs/Add_Debt.gif" style="margin:10px">

**Add-Debt-Screen**<br/>

Auf dem Add-Debt-Screen, dem Screen links vom Balance-Screen, kann man eine neue Schuld hinzufügen. Man wählt über einen Switch, ob die Schuld eine eigene ist, oder von jemand anderem. Man gibt Name (mit Autocompletion), Betrag (mit Autoverbesserung), Grund (mit Autocompletion, für häufig wiederkehrende Gründe), optional eine Deadline (durch limitierten DatePicker) ein. Hierbei ist am besten die Softkey-Tastatur zu verwenden. Es ist nur möglich, die Schuld hinzuzufügen, wenn alle Felder ausreichend ausgefüllt sind. Zudem kann man eine Schuld von einer anderen Person mit der App über Bluetooth empfangen.

<br clear="left"/>
<br clear="right"/>


**Walkthrough Schuldeneintrag erstellen/löschen:**

- Start: Bilanzscreen
- Nach links Swipen, oder in der Navigationsleiste auf "+" tippen
- Im "Hinzufügen-Screen" mit dem Toggle-Switch einstellen, ob der Eintrag für eigene Schulden bei einer Person ist, oder für Schulden einer anderen Person bei einem selbst.
- Den Namen von Gläubiger\*in/Schuldner\*in eingeben (Bereits vorhandene Namen werden als Autocomplete-Vorschläge angezeigt)
- Die Schuld als Eurobetrag eingeben
- Den Grund eingeben (Für häufig wiederkehrende Gründe gibt es auch hier Autocomplete-Vorschläge)
- Optional kann man nun eine Deadline hinzufügen, die über einen DatePicker ausgewählt wird
- Auch optional kann man einen Schuldeneintrag über Bluetooth empfangen
- Durch Tippen auf den "Hinzufügen"-Button wird der Schuldeneintrag gespeichert, man wird nun auf die Detailansicht von Schuldner\*in bzw. Gläubiger\*in weitergeleitet.
- Auch von dort kann man über das "+" einen neuen Eintrag für diese Person erstellen
- Durch die Delete-Buttons mit dem Mülleimer-Icon lassen sich einzelne oder auch alle Einträge entfernen 

<br clear="left"/>
<br clear="right"/>



<img align="left" width="200" height="400" src="docs/bluetooth_send.gif" style="margin-right:10px">

**Einträge per Bluetooth verschicken**<br/>
Die App ermöglicht es den Nutzern, Schuldeneinträge mit anderen Nutzern der App zu teilen. Dabei können entweder einzelne Schuldeneinträge oder alle Einträge einer Person verschickt werden.  
Um Einträge zu verschicken, muss man zunächst die Detailansicht der Person öffnen, deren Einträge man teilen möchte. Man hat nun die Möglichkeit, entweder nur einen einzelnen Eintrag zu verschicken, indem man auf das Bluetooth-Symbol neben dem Eintrag klickt, oder alle Einträge dieser Person zu verschicken, indem man auf das Bluetooth-Symbol oben neben dem Namen der Person klickt.  
In beiden Fällen öffnet sich daraufhin ein Dialog, in dem oben der Bluetooth-Name des eigenen Geräts angezeigt wird und darunter der eigene Name, der dem späteren Empfänger als Schulder\*in bzw. Gläubiger\*in angezeigt wird. Bei erstmaliger Nutzung ist dieses Feld leer, der Name wird aber, nachdem man ihn das erste Mal dort eingetragen hat, abgespeichert und bei erneutem Verwenden der Bluetooth-Funktion wieder angezeigt.  
Nachdem man den Namen eingetragen hat, muss der "Nach Geräten scannen"-Button gedrückt werden. Daraufhin werden nach und nach immer mehr Geräte angezeigt, die über Bluetooth erreichbar wären.  

<img align="right" width="200" height="400" src="docs/bluetooth_receive.gif" style="margin:10px">

Die Person, die die Einträge per Bluetooth empfangen soll, muss zur selben Zeit auch nach Geräten suchen. Das tut sie, indem sie zunächst im Add-Debt-Screen auf den Button "Per Bluetooth empfangen" klickt. Dadurch öffnet sich erneut ein Dialog, der nahezu identisch zu dem ist, der beim Verschicken geöffnet wird. Auch hier muss auf den "Nach Geräten scannen"-Button gedrückt werden. 
Sowohl Sender\*in als auch Empfänger\*in müssen der App vor dem Scan die nötigen Berechtigungen erteilen, indem sie den entsprechenden System-Anfragen nach Aktivierung von Bluetooth etc. zustimmen, ansonsten können keine Daten per Bluetooth übertragen werden.  
Nachdem auch der Empfänger seinen Geräte-Scan gestartet hat, sollte man als Sender\*in den Gerätenamen des Empfängers in der Liste der verfügbaren Geräte sehen. Um nun die Daten zu verschicken, muss man nur noch auf den entsprechenden Gerätenamen klicken und bestätigen, dass man die Daten an dieses Gerät senden möchte. Anschließend sollte man eine Bestätigung erhalten, dass die Daten erfolgreich an das andere Gerät geschickt wurden.  
Als Empfänger\*in sollte man daraufhin eine Mitteilung erhalten, dass Schuldeneinträge empfangen wurden und muss dann noch bestätigen, dass die empfangenen Daten gespeichert werden sollten.  
Danach sind die empfangenen Daten in der Detailansicht unter dem Namen, den der Sender zu Beginn im Bluetooth-Dialog angegeben hatte, zu finden.

<br clear="left"/>
<br clear="right"/>


## Erreichter Stand

Wir haben das ursprüngliche Konzept mit Ausnahme des Logins durch Fingerabdruck erfüllt, Einzelheiten wurden leicht abgeändert, wie etwa das Löschen durch Delete Buttons.
Wir haben das Konzept außerdem um das Versenden von Schulden via Bluetooth, sowie eine veränderte Activity-Struktur (MainActivity swiped zwischen 3 Fragments) und einen Infotext zur nächsten Deadline ergänzt. Die veränderte Struktur ergab sich durch den Einsatz des ViewPager2. Die Bluetooth-Funktion erschien uns als sinnvolle Ergänzung, um den Schuldenstand zwischen zwei Personen auf dem aktuellen Stand zu halten. Der Fingerabdruck-Login erschien uns dagegen nicht notwendig. 

## Weitere Hinweise

Für das Eintragen in die Input-Felder im Add-Debt-Screen sollte die Softkey-Tastatur benutzt werden.
