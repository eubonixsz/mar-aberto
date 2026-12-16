# Mar Aberto — mod para Forge 1.20.1

Mod original de aventura pirata e marinha.

## O que tem na versão 1
- **3 frutas misteriosas** com poderes: Fruta Brasa (fogo), Fruta Geada (gelo) e Fruta Abismo (gravidade).
  Só dá pra ter UM poder por jogador. Aperte **R** para usar o poder (a tecla pode ser trocada em Controles).
- **Soldado Naval**: inimigo com espada de ferro.
- **Almirante**: chefe com barra de vida e ataque de impacto no chão. Solta uma fruta, ouro e diamante.
- **Posto Naval**: estrutura que aparece em praias, planícies e florestas, com um Almirante, soldados e um baú.
- Textos em português (pt_br) e inglês (en_us).

## Como rodar (precisa de Java 17)
1. Instale o JDK 17 (Temurin) e o IntelliJ IDEA Community.
2. Abra esta pasta no IntelliJ e espere o Gradle baixar tudo (a primeira vez demora).
3. Para testar o jogo: `./gradlew runClient` (no Windows: `gradlew.bat runClient`).
4. Para gerar o arquivo do mod: `./gradlew build` -> `build/libs/maraberto-1.0.jar`. Coloque o .jar na pasta `mods` do seu Minecraft 1.20.1 com Forge.

## Como testar dentro do jogo
- Na aba criativa "Mar Aberto" tem as frutas e os ovos de spawn.
- `/locate structure maraberto:posto_naval` encontra o posto naval mais próximo (use um mundo novo).
- `/give @s maraberto:fruta_brasa` entrega uma fruta.

## Se o Gradle reclamar da versão do Forge
Em `gradle.properties`, troque `forge_version` pela versão mais recente do Forge 1.20.1 (47.x.x), em files.minecraftforge.net.

## Estrutura do código
- `power/Power.java`: os poderes e o que cada um faz.
- `item/`: frutas, ovos de spawn e aba criativa.
- `entity/`: Soldado Naval e Almirante.
- `client/`: tecla R e renderizadores.
- `src/main/resources/data/maraberto/`: drops, baús e geração do posto naval.
