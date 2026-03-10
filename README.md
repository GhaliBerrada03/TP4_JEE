# 📦 TP_JEE4 — Spring, Hibernate et Maven

## 📋 Description

Ce projet a pour objectif de comprendre l’utilisation de **Maven**, **Spring** et **Hibernate** pour développer une application Java utilisant une base de données **MySQL**.

Il permet de manipuler des entités (`Machine` et `Salle`) et d’effectuer des opérations **CRUD** via une architecture simple.

---

## 🎯 Objectifs du TP

* 📦 Comprendre la **gestion des dépendances avec Maven**
* 🌱 Configurer **Spring** pour l’injection de dépendances et la gestion des transactions
* 🐘 Utiliser **Hibernate** pour la persistance des entités
* 🗂️ Créer un **DAO** pour gérer les opérations CRUD
* 🗄️ Configurer une base de données **MySQL**

---

## 🏗️ Structure du projet

```
src/main/java
│
├── dao
│   └── IDao.java
│
├── entities
│   ├── Machine.java
│   └── Salle.java
│
├── services
│   ├── MachineService.java
│   └── SalleService.java
│
├── util
│   └── HibernateUtil.java
│
└── test
    ├── MachineServiceTest.java
    ├── SalleServiceTest.java
    └── Test.java
```

Configuration Hibernate :

```
src/main/resources/hibernate.cfg.xml
```

---

## ⚙️ Technologies utilisées

* ☕ **Java**
* 📦 **Maven**
* 🌱 **Spring Framework**
* 🐘 **Hibernate ORM**
* 🗄️ **MySQL**

---

## ▶️ Exécution du projet


1.Exécuter la classe MachineServiceTest :

[Machineservicetest(1).mp4](../../Videos/Machineservicetest%281%29.mp4)
---
2.éxecuter la classe SalleServiceTest:

[Salleservicetest Tp4.mp4](../../Videos/Salleservicetest%20Tp4.mp4)