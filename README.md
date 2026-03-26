# Tic-Tac-Toe Oyunu

Bu, Kotlin dilində yazılmış sadə Tic-Tac-Toe (XOX) oyunudur.

## Quraşdırma

1. Kotlin JDK quraşdırın (əgər quraşdırılmayıbsa). Kotlin saytından yükləyin: https://kotlinlang.org/
2. Gradle quraşdırın və ya wrapper istifadə edin. Gradle saytından yükləyin: https://gradle.org/

## Çalışdırma

Terminaldə kotlin qovluğuna gedin və aşağıdakı əmri işlədin:

```
./gradlew run
```

Və ya Windows-da:

```
gradlew.bat run
```

Əgər Gradle quraşdırılıbsa:

```
gradle run
```

## Oyun Qaydaları

- İki oyunçu: X və O
- 3x3 lövhədə hərəkət edin.
- İlk üç eyni işarəni sıralayan qazanır (sətir, sütun və ya diaqonal).
- Bərabərə qurtarsa, oyun bitir.

## Troubleshooting

- Əgər Gradle tapılmırsa, JDK və Gradle quraşdırın.
- Kod dəyişikliklərindən sonra `./gradlew build` işlədin.