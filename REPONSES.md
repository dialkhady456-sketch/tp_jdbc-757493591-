# Réponses du TP JDBC : IsepCash

## Partie 1 : Projet Maven

**1. A quoi servent groupId, artifactId et version ?**

Ces trois champs identifient de facon unique un projet ou une
bibliotheque Maven. groupId indique l'organisation a l'origine
(sn.isep.dbe), artifactId le nom du projet (isepcash-jdbc) et
version son edition (1.0-SNAPSHOT, une version en developpement).
Maven s'en sert pour retrouver et ranger les bibliotheques.

**2. Ou Maven a-t-il range mysql-connector-j-9.1.0.jar ?**

C:\Users\LENOVO THINKPAD\.m2\repository\com\mysql\mysql-connector-j\9.1.0\mysql-connector-j-9.1.0.jar

**3. Quelle dependance apparait sans que je l'aie ecrite ? Pourquoi ?**

com.google.protobuf:protobuf-java (version 4.26.1). Le pilote
mysql-connector-j en a besoin pour fonctionner : c'est une
dependance transitive. Maven la telecharge automatiquement.

**4. Que contient target ? Pourquoi ne pas le pousser ?**

target contient le resultat de la compilation (classes/ avec les
fichiers .class, generated-sources/, maven-status/). Ces fichiers
sont generes par Maven et se recreent a chaque compilation.
Ils alourdissent inutilement le depot, donc on les exclut avec
un .gitignore contenant target/.