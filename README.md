# TP7 – Système distribué asynchrone : JMS avec ActiveMQ

**Étudiant :** Fattoum Mohamed Khalil – LSI3 1.2
**Projet :** `TP7_JMS` (projet Maven, `pom.xml` avec `activemq-client`, `activemq-broker` et `slf4j-simple`)
**Environnement :** JDK 11 ou plus (ActiveMQ 5.17 et suivants ne fonctionnent plus avec Java 8)

## Structure (`src/main/java/tp7`)

- `EmbededActiveMQ` : crée le `BrokerService`, ajoute le connecteur TCP `tcp://0.0.0.0:61616` (toutes les interfaces) et le démarre
- `BrokerStarter` : point d'entrée qui lance `EmbededActiveMQ` et garde le broker actif
- `JMSProducer` : se connecte à `tcp://localhost:61616`, session transactionnelle en `AUTO_ACKNOWLEDGE`, topic `TP7.TOPIC`, message non persistant `Hello World! From: [expéditeur]`, puis ferme la session et la connexion
- `JMSConsumer` : se connecte à `tcp://localhost:61616`, s'abonne au même topic et reçoit les messages de façon asynchrone grâce à un `MessageListener`

## Exécution (dans cet ordre)

1. `BrokerStarter`
2. `JMSConsumer`
3. `JMSProducer`

Si le broker tourne sur une autre machine, remplacer `localhost` par son adresse IP dans `JMSProducer` et `JMSConsumer`.

## Résultats

Broker :

```
Broker ActiveMQ démarré, écoute sur tcp://0.0.0.0:61616
```

Consommateur :

```
Consommateur en attente de messages sur le topic TP7.TOPIC ...
Message reçu : Hello World! From: Fattoum Mohamed Khalil
```

Producteur :

```
Message envoyé : Hello World! From: Fattoum Mohamed Khalil
```

Captures d'écran de chaque étape : _à insérer_

## Synthèse

JMS découple le producteur et le consommateur : ils ne se connaissent pas et communiquent uniquement par l'intermédiaire du broker ActiveMQ, ici démarré directement depuis une application Java. Le modèle utilisé est publication/abonnement (Topic) : le message n'est livré qu'aux consommateurs déjà abonnés, c'est pourquoi le consommateur doit être lancé avant le producteur. Le message étant non persistant, il n'est pas conservé par le broker. Comme la session du producteur est transactionnelle, le message n'est réellement envoyé qu'après `session.commit()`. Côté consommateur, le `MessageListener` traite chaque message dès son arrivée, sans bloquer le programme dans une boucle d'attente.
