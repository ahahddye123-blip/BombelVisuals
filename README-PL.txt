BOMBELVISUALS – PIERWSZY PROJEKT
================================

Wymagania:
- Minecraft 1.21.4
- Fabric Loader
- Fabric API dla 1.21.4
- Java 21
- Windows

CO JEST W TEJ WERSJI:
- osobny projekt Fabric client mod
- GUI otwierane klawiszem Right Shift
- zakładki Combat / World / Player / Themes
- przełączniki przykładowych modułów
- podstawowy zapis ustawień do config/bombelvisuals.json
- podstawowa zmiana kolorów motywu

WAŻNE:
To jest pierwszy, bazowy projekt do uruchomienia i dalszego rozwijania.
Nie ma jeszcze zaimplementowanego renderowania unoszącego się modelu skina
po zabiciu przeciwnika ani pełnego edytora dowolnych kolorów. Same przełączniki
Kill Effects są na razie ustawieniami GUI, a nie gotowym efektem w grze.
Nie instaluj tego jako gotowego, ukończonego moda PvP.

BUDOWANIE JAR:
1. Zainstaluj JDK 21.
2. Otwórz folder projektu w terminalu.
3. Uruchom:
   gradle wrapper --gradle-version 8.12.1
   .\gradlew.bat clean build
4. Gotowy plik powinien znaleźć się w:
   build\libs\bombelvisuals-1.0.0.jar

INSTALACJA:
Skopiuj JAR do folderu .minecraft\mods.
Upewnij się, że profil gry ma Minecraft 1.21.4, Fabric Loader i Fabric API 1.21.4.

GUI:
Right Shift
