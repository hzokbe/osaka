# Osaka

Mod para Minecraft Java Edition feito com **Fabric** que adiciona a entidade **Ayumu Kasuga**, com
modelo, textura e sons próprios.

## Recursos

- Entidade `osaka:ayumu_kasuga`, uma criatura passiva que anda, olha para jogadores e reage a dano
- Sons próprios para estado ambiente, dano (duas variações) e morte, com legendas

## Requisitos

- Java 25
- Gradle
- Minecraft 26.4
- Fabric Loader
- Fabric API

## Instalação

1. Instale o Fabric Loader para a versão do Minecraft acima.
2. Baixe o Fabric API e coloque o `.jar` na pasta `mods`.
3. Baixe o `osaka-<versão>.jar` e coloque na mesma pasta.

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

Rodar o cliente em ambiente de desenvolvimento:

```
gradle runClient
```

## Licença

Distribuído sob a licença MIT. Veja o arquivo [LICENSE](LICENSE).
