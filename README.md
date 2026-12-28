# TP 11 DevOps : Lab pratique : Containerisation d’une application Spring Boot avec Docker

##  Construire les images

```bash
docker build -f Dockerfile.simple -t spring-boot-demo:1.0 .
docker build -t spring-boot-demo:2.0 .
docker images spring-boot-demo
```

##  Lancer l'application : 

```bash
docker run -d --name spring-demo -p 127.0.0.1:8080:8080 spring-boot-demo:1.0
docker ps -f name=spring-demo
docker logs -f spring-demo
```


## Hello : 

![Réponse de /hello](captures/hello.png)

## Greeting

![Réponse de /greet](captures/greet.png)

