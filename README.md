# SmartCafe – NTI/ANV

Semestrální projekt pro předmět **Architektonické a návrhové vzory (NTI/ANV)**. Projekt demonstruje návrhové vzory Singleton, Factory, Builder, Decorator, Observer, Strategy, Command, State, Template Method a Composite na jednoduchém příkladu kavárny.

## Použité technologie

- **Jazyk:** Java
- **Testy:** JUnit 4.13.1
- **IDE:** IntelliJ IDEA
- **Build nástroj:** projekt neobsahuje Maven ani Gradle; zdrojové a testovací složky a závislost JUnit jsou nastavené v modulu IntelliJ IDEA.

## Implementované návrhové vzory

### Singleton – `CafeConfig`

`CafeConfig` poskytuje jedinou sdílenou instanci konfigurace a název kavárny `Smart Café`. Vzor demonstruje `Main` a ověřuje `CafeConfigTest`.

### Factory – `DrinkFactory`

`DrinkFactory.createDrink(...)` vytváří čaj nebo kávu podle názvu nápoje. Nepodporovaný typ nápoje vyvolá `IllegalArgumentException`. Vzor používá `Main` a ověřuje `DrinkFactoryTest`.

### Builder – `CustomDrink`

`CustomDrink.Builder` sestavuje vlastní nápoj z podporovaného základu (`tea` nebo `coffee`) a volitelných přísad `milk()`, `sugar()` a `caramel()`. Nepodporovaný základ skončí při vytvoření textového popisu nápoje výjimkou z `DrinkFactory`. Nepodporované přísady, například `pancake()`, nejsou metodami builderu, a proto je nelze použít v Java kódu. Vzor demonstruje `Main` a ověřuje `CustomDrinkTest`.

### Template Method – `DrinkTemplate`

`DrinkTemplate` definuje neměnný postup přípravy nápoje: vaření vody, přípravu nápoje a nalití. `Coffee` a `Tea` dodávají vlastní krok `brew()`. Pořadí přípravy a konkrétní kroky ověřuje `DrinkPatternTest`.

### Composite – `PreparableDrink` a `DrinkOrder`

Jednotlivý nápoj i objednávka implementují `PreparableDrink`. `DrinkOrder` může obsahovat nápoje i další objednávky a při přípravě deleguje na všechny své položky v pořadí vložení. Přidávání, odebírání i vnořené objednávky ověřuje `DrinkPatternTest`.

### Decorator – `CustomDrinkDecorator`, `ToGoDecorator` a `OwnMugDecorator`

Dekorátory obalují `CustomDrink` a přidávají k jeho popisu způsob servírování: `ToGoDecorator` přidá označení „to-go“ a `OwnMugDecorator` označení „own mug“. Lze je kombinovat a pořadí obalení určuje pořadí označení. Použití ukazuje `Main` a testuje `DrinkDecoratorTest`.

### Observer – `OrderSubject`, `Observer` a `EmployeeObserver`

`OrderSubject` spravuje seznam pozorovatelů a metodou `notifyAll(...)` jim předává stav objednávky. `EmployeeObserver` představuje zaměstnance, který po oznámení vypíše zprávu o objednávce. Vzor demonstruje `Main`, kde jsou o dokončení nápoje informováni barista a číšník, a ověřuje `ObserverTest`.

### Strategy – `PaymentStrategy`, `Checkout` a platební strategie

`PaymentStrategy` definuje společné rozhraní pro platby. Implementují ho `CreditCardPayment`, `CashPayment` a `QRCodePayment`. `Checkout` zpracuje platbu podle aktuálně nastavené strategie; tu lze změnit metodou `setStrategy(...)`. `Main` demonstruje nejprve platbu kartou a poté hotově. Strategie a jejich použití v pokladně ověřuje `PaymentStrategyTest`.

### Command – `Command`, `OrderCommand` a `PaymentCommand`

`Command` definuje jednotné rozhraní `execute()`. `OrderCommand` při spuštění oznamuje text objednávky přes `OrderSubject`, zatímco `PaymentCommand` zpožděně provede platbu přes aktuálně nastavenou strategii a výsledek předá pozorovatelům. Chování obou příkazů ověřuje `CommandTest`.

### State – `CafeTable`

`CafeTable` mění chování podle stavů dostupný, rezervovaný a obsazený. Dostupný stůl lze rezervovat nebo přímo obsadit; rezervace vyprší po 10 minutách a obsazení po 2 hodinách. Vypršení se vyhodnotí při další operaci nebo dotazu na stav. Přechody ověřuje `CafeTableTest`.

## Struktura projektu

```text
ANV/
├── README.md
└── SmartCafe/
    ├── SmartCafe.iml
    ├── src/
    │   ├── CafeConfig.java
    │   ├── CafeTable.java
    │   ├── CashPayment.java
    │   ├── Checkout.java
    │   ├── Coffee.java
    │   ├── Command.java
    │   ├── CreditCardPayment.java
    │   ├── CustomDrink.java
    │   ├── CustomDrinkDecorator.java
    │   ├── Drink.java
    │   ├── DrinkFactory.java
    │   ├── DrinkOrder.java
    │   ├── DrinkTemplate.java
    │   ├── EmployeeObserver.java
    │   ├── Main.java
    │   ├── Observer.java
    │   ├── OrderCommand.java
    │   ├── OrderSubject.java
    │   ├── OwnMugDecorator.java
    │   ├── PaymentCommand.java
    │   ├── PaymentStrategy.java
    │   ├── PreparableDrink.java
    │   ├── QRCodePayment.java
    │   ├── TableState.java
    │   ├── Tea.java
    │   └── ToGoDecorator.java
    └── test/
        ├── CafeConfigTest.java
        ├── CafeTableTest.java
        ├── CommandTest.java
        ├── CustomDrinkTest.java
        ├── DrinkDecoratorTest.java
        ├── DrinkFactoryTest.java
        ├── DrinkPatternTest.java
        ├── ObserverTest.java
        └── PaymentStrategyTest.java
```

## Požadavky a spuštění

- JDK nastavené v IntelliJ IDEA.
- IntelliJ IDEA s otevřeným modulem `SmartCafe/`; složka `src` musí být označena jako zdrojová a `test` jako testovací.
- JUnit 4.13.1 a Hamcrest 1.3 dostupné v testovací classpath modulu (v projektu jsou nastavené jako knihovna IntelliJ IDEA).

Spusťte aplikaci spuštěním metody `main` ve třídě `SmartCafe/src/Main.java`. Testy lze spustit jednotlivě nebo jako sadu z adresáře `SmartCafe/test`.

## Autor

- **Jméno:** Jan Skrbek
- **Obor / ročník:** Informační technologie – IS, 2026/27
