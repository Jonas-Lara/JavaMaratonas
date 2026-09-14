# com.github.jonasLara.Sockets

## Como testar CLI

```bash
Servidor A:
mvn compile exec:java -Dexec.mainClass=com.github.jonaslara.Sockets.AppServer -Dexec.args="6700"

Client A
mvn compile exec:java -Dexec.mainClass=com.github.jonaslara.Sockets.AppClient -Dexec.args="127.0.0.1 6700"

Client B
mvn compile exec:java -Dexec.mainClass=com.github.jonaslara.Sockets.AppClient -Dexec.args="127.0.0.1 6700"

Client C
mvn compile exec:java -Dexec.mainClass=com.github.jonaslara.Sockets.AppClient -Dexec.args="127.0.0.1 6700"
```

> Uso e testes com sockets para transmissão UDP e TCP de dados

1. transmitir a poesia entre o cliente e o servidor usando localhost
2. transmitir a mesma poesia com segurança e criptografia usando localhost
3. fazer os exercicios 1 e 2 só que transmitindo para outro host em outro endereço de ip, pode ser com uso de docker
3. transitir a poesia em broadcast para a rede local usando udp
4. implementar mensagens de sonda para descorberta de hosts na rede local
5. enviar imagens por base64

> uso das virtual threads para conexões

O correto para uma conexão persistente é:

Socket
 │
 ├── ObjectOutputStream  ← criado UMA vez
 │
 └── ObjectInputStream   ← criado UMA vez

## dicas da aula

1. Crie uma classe responsável pela conexão. usar o autoclosable do java
2. O Command não precisa mais conhecer o protocolo de transporte.

```bash
                 SERVER
                   │
              while server
                   │
          aceita vários clientes
                   │
       ┌───────────┼───────────┐
       ▼           ▼           ▼
    Client A    Client B    Client C
       │           │           │
    while        while       while
       │           │           │
    msg 1        msg 1       msg 1
    msg 2        msg 2       msg 2
    msg 3        msg 3       msg 3
```