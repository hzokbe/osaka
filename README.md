# Osaka

Mod para Minecraft Java Edition feito com [Fabric](https://fabricmc.net/) que adiciona a entidade **Ayumu Kasuga**, com
modelo, textura e sons próprios.

## Recursos

- Entidade `osaka:ayumu_kasuga`, uma criatura passiva que anda, olha para jogadores e reage a dano
- Sons próprios para estado ambiente, dano (duas variações) e morte, com legendas

## Requisitos

- Java 25
- Gradle
- Minecraft 26.4
- [Fabric Loader](https://fabricmc.net/use/installer/)
- [Fabric API](https://modrinth.com/mod/fabric-api)

## Instalação

1. Instale o Fabric Loader para a versão do Minecraft acima.
2. Baixe o Fabric API e coloque o `.jar` na pasta `mods`.
3. Baixe o `osaka-<versão>.jar` e coloque na mesma pasta.
4. Abra o jogo com o perfil do Fabric.

Pasta `mods` por sistema:

| Sistema | Caminho                     |
|---------|-----------------------------|
| Windows | `%appdata%\.minecraft\mods` |
| Linux   | `~/.minecraft/mods`         |

## Uso

Invoque a entidade no jogo com:

```
/summon osaka:ayumu_kasuga
```

## Desenvolvimento

O projeto não inclui o Gradle Wrapper. Instale o [Gradle](https://gradle.org/install/) e o JDK 25, depois use o comando
`gradle` na raiz do projeto.

Rodar o cliente em ambiente de desenvolvimento:

```
gradle runClient
```

Gerar o `.jar`:

```
gradle build
```

O arquivo final fica em `build/libs/`. Distribua o `.jar` sem os sufixos `-sources` e `-dev`.

## Licença

Distribuído sob a licença MIT. Veja o arquivo [LICENSE](LICENSE).
