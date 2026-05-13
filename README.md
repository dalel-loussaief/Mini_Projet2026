📦 Système de gestion des achats et des fournisseurs
📌 Description du projet

Ce projet est une application web complète de gestion des achats et des fournisseurs.
Il permet de gérer les fournisseurs, les commandes d’achat, les lignes de commande ainsi que l’historique des achats.

L’objectif est d’optimiser le suivi des fournisseurs, l’évaluation de leurs performances et la gestion des commandes et livraisons.

🏗️ Architecture du projet

Le projet est basé sur une architecture client / serveur :

Frontend : Angular (SPA)
Backend : Spring Boot (API REST)
Base de données : MySQL / PostgreSQL
Communication : API REST JSON
🧩 Entités du système
Fournisseur
id
nom
contact
qualité
service
note
CommandeAchat
id
fournisseur
date
statut
montant
LigneCommandeAchat
id
commande
produit
quantité
prix_unitaire
HistoriqueAchats
id
fournisseur
produit
quantité
délai_livraison
🚀 Fonctionnalités
🔹 Gestion des fournisseurs
Ajouter / modifier / supprimer un fournisseur
Consultation de la liste des fournisseurs
Évaluation automatique des fournisseurs (note, qualité, service)
🔹 Gestion des commandes d’achat
Création de commandes
Ajout de lignes de commande
Suivi des statuts (en attente, validée, livrée, annulée)
🔹 Suivi des livraisons
Historique des achats par fournisseur
Analyse des délais de livraison
🔹 Comparaison des fournisseurs
Comparaison des offres selon :
prix
qualité
délais
performance globale
🛠️ Technologies utilisées
Frontend (Angular)
Angular CLI
TypeScript
RxJS
Angular Material / Bootstrap
HttpClient (API consumption)
Backend (Spring Boot)
Spring Boot
Spring Data JPA
Spring Web (REST API)
Hibernate
Lombok
Validation (Jakarta Validation)
Base de données
MySQL / PostgreSQL
🔌 API REST (exemples)
Fournisseurs
GET /api/fournisseurs → liste des fournisseurs
POST /api/fournisseurs → ajouter un fournisseur
PUT /api/fournisseurs/{id} → modifier un fournisseur
DELETE /api/fournisseurs/{id} → supprimer un fournisseur
Commandes
GET /api/commandes
POST /api/commandes
PUT /api/commandes/{id}
DELETE /api/commandes/{id}
Historique
GET /api/historique/fournisseur/{id}
⚙️ Installation et exécution
🔧 Backend (Spring Boot)
cd backend
mvn clean install
mvn spring-boot:run

📍 Backend disponible sur : http://localhost:8080

💻 Frontend (Angular)
cd frontend
npm install
ng serve

📍 Frontend disponible sur : http://localhost:4200

🗄️ Configuration base de données

Modifier application.properties :

spring.datasource.url=jdbc:mysql://localhost:3306/achat_db
spring.datasource.username=root
spring.datasource.password=****
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
📊 Améliorations possibles
Dashboard analytique (charts)
Système de scoring automatique des fournisseurs
Notifications (email / alertes)
Authentification JWT + rôles (Admin / Acheteur)
Microservices architecture
👨‍💻 Auteur

Projet réalisé dans un cadre académique 
Stack : Angular + Spring Boot