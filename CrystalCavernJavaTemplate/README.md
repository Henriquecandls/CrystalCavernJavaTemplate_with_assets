# Crystal Cavern - template Java/LibGDX

Template inicial do Projeto 1. Inclui o projeto Gradle, launcher desktop LWJGL3, uma cena de fundo, fonte BitmapFont e esqueletos vazios para as entidades do jogo.

## Executar

- Windows: `gradlew.bat lwjgl3:run`
- macOS/Linux: `./gradlew lwjgl3:run`

Abrir a pasta no IntelliJ IDEA como projeto Gradle.

## Estrutura

- `core`: ponto de entrada e esqueletos das classes do jogo
- `lwjgl3`: launcher desktop
- `assets`: fundo, fonte e spritesheets

As classes Player, Crystal, Rock, Creature, Tool e ItemManager contêm apenas os métodos iniciais e comentários TODO. A organização das classes, atributos, relações entre objetos e eventual herança ficam a cargo dos alunos. A classe Animator também é apenas um esqueleto: a leitura de spritesheets e a animação devem ser implementadas pelos alunos.
