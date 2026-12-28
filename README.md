# TP 11 DevOps — Spring Boot dans Docker

Cette API Spring Web utilise Java 17 et Spring Boot 4.2.1. Elle permet de comparer deux images Docker qui exécutent la même application.

## 1. Tester le JAR

Prérequis locaux : JDK 17 et Docker. Sous Windows, remplacer `./mvnw` par `.\mvnw.cmd`.

```bash
./mvnw spring-boot:run
```

Ouvrir [localhost:8080/hello](http://localhost:8080/hello), puis arrêter avec Ctrl+C. Générer et lancer le JAR autonome :

```bash
./mvnw clean package
java -jar target/demo-0.0.1-SNAPSHOT.jar
```

Vérifier la même adresse, puis libérer le port avec Ctrl+C.

## 2. Construire les images

```bash
docker build -f Dockerfile.simple -t spring-boot-demo:1.0 .
docker build -t spring-boot-demo:2.0 .
docker images spring-boot-demo
```

| Version | Construction | Taille mesurée |
| --- | --- | ---: |
| [1.0](Dockerfile.simple) | JDK Alpine et JAR compilé localement | 559 Mo |
| [2.0](Dockerfile) | Compilation avec Maven, puis JRE Alpine et JAR | 304 Mo |

La seconde image est plus petite de 45,6 % selon [docker images](captures/tailles.txt). Sur ce même serveur, le [champ Size de docker image inspect](captures/octets.txt) indique respectivement 191 480 469 et 89 036 961 octets. Le tableau compare uniquement les valeurs de la première commande. Le fichier `.dockerignore` limite la construction multi-stage au POM et aux sources. La version simple possède sa propre liste de filtrage pour autoriser le JAR de `target`.

## 3. Lancer et personnaliser

```bash
docker run -d --name spring-demo -p 127.0.0.1:8080:8080 spring-boot-demo:1.0
docker ps -f name=spring-demo
docker logs -f spring-demo
```

Après le message `Started DemoApplication`, quitter les journaux avec Ctrl+C. Les deux routes renvoient « Bonjour depuis Spring Boot! ». Relancer avec la version optimisée :

```bash
docker stop spring-demo
docker rm spring-demo
docker run -d --name spring-demo -p 127.0.0.1:8080:8080 -e GREETING=Salut spring-boot-demo:2.0
```

[La route /hello](http://localhost:8080/hello) conserve le message fixe.

![Réponse de /hello](captures/hello.png)

[La route /greet](http://localhost:8080/greet) utilise la variable GREETING.

![Réponse de /greet](captures/greet.png)

Pour terminer, exécuter `docker stop spring-demo` puis `docker rm spring-demo`.

Le [test GitHub Actions](https://github.com/ilhamayouchi/tp11devops/actions/runs/52306952202) vérifie le JAR et les deux routes sur chaque image avec et sans personnalisation. Les [tailles et journaux](captures/) proviennent de cette exécution.
