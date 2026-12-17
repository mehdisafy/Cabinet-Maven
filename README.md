# Cabinet dentaire avec Maven

**Java 17 · Swing · Maven**

Prototype d’interface graphique qui ouvre une fenêtre d’accueil sur le fil d’événements Swing.

## Démarrage local

Ouvrir `pom.xml` avec un JDK 17 puis lancer `com.cabinetdentaire.App` dans IntelliJ IDEA.

```sh
mvn compile
java -cp target/classes com.cabinetdentaire.App
```

## Repères pour la prise en main

La fenêtre affiche un message de bienvenue. La classe `model/patient.java` est encore vide. Le suivi médical reste à développer.
