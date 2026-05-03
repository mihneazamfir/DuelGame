# DuelGame

## Structura Proiectului

```
DuelGame/
├── Main.java
├── Game.java
├── Combat.java
├── character/
│   ├── Character.java
│   └── CharacterFactory.java
├── ability/
│   ├── Ability.java
│   ├── AbilityFactory.java
│   ├── DamageReductionAbility.java
│   ├── PowerStrikeAbility.java
│   └── SecondWindAbility.java
└── README.md
```

## Decizii de Design

### Clasa abstracta cu metode hook pentru abilitati

`Ability` este o clasa abstracta care ofera trei hook-uri pentru fazele de combat:

- `modifyOutgoingDamage(damage)` — apelata cand personajul ataca (suprascrisa de PowerStrike)
- `modifyIncomingDamage(damage)` — apelata cand personajul se apara (suprascrisa de DamageReduction)
- `onAfterReceiveDamage(self)` — apelata dupa aplicarea damage-ului (suprascrisa de SecondWind)

Fiecare abilitate concreta suprascrie doar hook-ul relevant.

### Factory Pattern pentru crearea Character si Ability

Atat CharacterFactory cat si AbilityFactory folosesc pattern-ul Factory pentru a incapsula crearea atributelor random ale obiectelor.

### Separarea Combat de Game

- `Combat` gestioneaza o singura tura: atacatorul calculeaza damage-ul, aparatorul il primeste.
- `Game` gestioneaza fluxul general: cine ataca primul, numararea rundelor, alternarea si declararea castigatorului.