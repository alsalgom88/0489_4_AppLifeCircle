# 📱 Cicle de Vida d'una Activity — Versió PRO

**Android | Kotlin | FP / DAM / DAW**

Aquest projecte és una demostració visual i interactiva del **cicle de vida d’una Activity** a Android.
Inclou colors, animacions, registre visual, missatges Toast, Logcat i un botó per finalitzar l’aplicació.

És ideal per a estudiants de *Desenvolupament d’Aplicacions Multiplataforma (DAM)* i *Desenvolupament d’Aplicacions Web (DAW)* que estan aprenent Android Studio i Kotlin.

---

## 🎯 Objectius del projecte

* Comprendre totes les fases del cicle de vida d’una Activity.
* Veure de forma visual quan s’executa cada mètode.
* Aprendre a utilitzar Toast, Logcat, animacions, ScrollView i colors dinàmics.
* Entendre què passa exactament quan una Activity es crea, es mostra, es reinicia o es destrueix.

---

## 🖼️ Captura principal de l’app

Aquesta és la interfície visual on es mostren en temps real els canvis d’estat de l’Activity:

<p align="center">
  <img src="img/Captura1.png" width="320px" alt="Pantalla principal de l'app">
</p>

✔ Es mostra l’estat actual
✔ Es registra l’historial complet
✔ S’apliquen colors visuals segons l’estat
✔ Un botó permet tancar l’aplicació per veure `onPause()`, `onStop()`, `onDestroy()`

---

## 🖥️ Sortida al Logcat

Aquest projecte també imprimeix cada mètode del cicle de vida al Logcat, útil per a depuració i aprenentatge:

<p align="center">
  <img src="img/Captura2.png" width="600px" alt="Sortida del Logcat de l'app">
</p>

---

## 🧠 Teoria: Cicle de Vida d’una Activity

| Mètode        | Quan s'executa                       |
| ------------- | ------------------------------------ |
| `onCreate()`  | Es crea la Activity                  |
| `onStart()`   | Es fa visible                        |
| `onResume()`  | Es pot interactuar                   |
| `onPause()`   | Una altra Activity entra parcialment |
| `onStop()`    | Ja no és visible                     |
| `onRestart()` | Torna després de Stop                |
| `onDestroy()` | S’està destruint                     |

---

## 🖼️ Pantalla principal (simulació)

```
-------------------------------------------
|       Cicle de Vida PRO                 |
-------------------------------------------
|   onResume(): Interactiva (3 vegades)   |
-------------------------------------------
|   onCreate() — Activitat creada         |
|   onStart() — Visible                   |
|   onResume() — Interactiva              |
|   onPause() — Pausa imminent            |
|   onStop() — Amagada                    |
|   ...                                   |
-------------------------------------------
|       [ Sortir de l'aplicació ]         |
-------------------------------------------
```

---

## ⚙️ Funcionalitats PRO

* Colors segons estat
* Animació *fade-in*
* Registre visual complet
* Toasts per cada estat
* Logcat integrat
* Botó per sortir (`finishAffinity()`)

---

## 📂 Estructura del projecte

```
CicleVidaPRO/
 ├── java/com/example/lifeCircleExplorer/MainActivity.kt
 ├── res/layout/activity_main.xml
 ├── res/values/strings.xml
 ├── res/values/dimens.xml
 └── README.md
```

---

## 🧩 Codi destacat

### Registre d’esdeveniments

```kotlin
private fun logEvent(text: String) {
    Toast.makeText(this, text, Toast.LENGTH_SHORT).show()
    Log.d(TAG, text)
    txtState.text = text
    txtLog.append("$text\n")
}
```

### Colors dinàmics

```kotlin
colorState(Color.parseColor("#FF9800"))
```

### Sortir de l'app

```kotlin
btnExit.setOnClickListener {
    finishAffinity()
}
```

---

## ▶️ Instal·lació i execució

1. `git clone https://github.com/alsalgom88/GS_DAM_0489/new/main/Tema1FonamentsDesenvolupamentMobil/Activitats/AppLifeCircle`
2. Obrir amb Android Studio
3. Executar

---

## 👨‍🏫 Activitats per a l’alumnat

* Afegir una SecondActivity
* Afegir mode nit automàtic
* Guardar l’historial en SharedPreferences
* Afegir gràfica circular amb estats

---

## 📜 Llicència

Ús educatiu permès.

---

**Made with ❤️ in Kotlin**

---

---

## Posada en marxa

| Component | Versió configurada |
|---|---|
| Android SDK (target) | 36 |
| Android SDK mínim | 24 |
| Kotlin | 2.0.21 |
| Android Gradle Plugin | 8.13.2 |
| Gradle Wrapper | 8.13 |

1. Clona el repositori amb `git clone https://github.com/alsalgom88/0489_4_AppLifeCircle.git`.
2. Obre la carpeta del projecte amb Android Studio.
3. Instal·la l’SDK indicat i sincronitza el projecte amb Gradle. Utilitza un JDK compatible amb l’Android Gradle Plugin.
4. Selecciona un emulador o dispositiu compatible i executa la configuració `app`.

Per comprovar la compilació des del directori arrel:

```bash
./gradlew assembleDebug
./gradlew testDebugUnitTest
```

A Windows, substitueix `./gradlew` per `gradlew.bat`. Les versions provenen dels fitxers de configuració del repositori; la compilació s’ha de verificar localment.

## Estructura i bones pràctiques

- `app/src/main/`: codi i recursos de l’aplicació.
- `app/build.gradle.kts`: configuració del mòdul Android.
- `gradle/libs.versions.toml`: catàleg de dependències.
- No pugis credencials, claus de signatura ni configuracions locals amb dades personals.

## Recursos relacionats

Consulta la [col·lecció de projectes del mòdul 0489](https://github.com/alsalgom88?tab=repositories&q=0489) i la [documentació oficial d’Android](https://developer.android.com/).
