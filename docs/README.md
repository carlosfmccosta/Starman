## LDTS_0807 - Bowie The Starman

### GAME DESCRIPTION

IN THE YEAR 3023, EARTH IS RULED BY SCARY MONSTERS FROM MARS, WHO HAVE STARTED TO STEAL THE POWER OF SHOOTING STARS IN ORDER TO EXTERMINATE HUMANITY.

THE STARS IN THE SKY, NOT WANTING THEIR POWER TO BE USED FOR EVIL, GIFTED BOWIE, ONE OF THE LAST SURVIVING HUMANS, A STAR CANNON, MAKING HIM THE LEGENDARY HERO STARMAN.

NOW BOWIE IS THE LAST HOPE FOR THE STARS AND FOR HUMANITY, AND ONLY YOU CAN HELP HIM. SHOOT MONSTERS AND COLLECT FALLEN STARS IN THIS AMAZING SHOOTER GAME. TOGETHER, YOU AND BOWIE CAN BE HEROES!

Bowie The Starman é um jogo shooter cujo objetivo é apanhar estrelas enquanto se tenta sobreviver contra hordas de inimigos.

Este projeto foi elaborado por Carlos Costa (up202205908@fe.up.pt) e Diomaxi Morais (up202109247@fe.up.pt).


### IMPLEMENTED FEATURES

- O Menu - No menu inicial, é possível escolher entre sair do jogo ou jogar uma nova partida.
- Criação da Arena - Na arena em que o jogo decorre, está presente um Starman, Monstros, Paredes, Corações e uma estrela.
- Starman - Starman, a personagem que o jogador irá controlar, possui uma determinada quantidade de vidas (inicialmente 10). As vidas diminuem quando sofre dano. Se ficar sem vidas, morre. Pode-se mover conforme os controlos do jogador.
- Monstros - Os inimigos do jogo. Possuem uma determinada vida e quantidade de dano, que aplicam a Starman quando entram em contacto com este. Há 2 tipos de monstros: Guardians e Hunters.
- Guardians - Protegem a estrela, movendo-se aleatoriamente perto desta, a menos que Starman esteja próximo, pois nesse caso seguem-no. Surgem à volta da estrela e morrem se esta for apanhada. Têm 2 vidas, mas apenas fazem 1 de dano.
- Hunters - Seguem sempre Starman. Têm apenas 1 vida, mas fazem 2 de dano. Novos Hunters surgem periodicamente.
- Estrela - A cada momento, só pode existir 1 estrela na arena. Quando uma estrela aparece, 4 Guardians aparecem à sua volta (caso tenham espaço). Quando é apanhada, os seus guardiões morrem e uma nova estrela surge na arena.
- Paredes - Paredes bloqueiam o caminho dos outros elementos: é impossível a posição de outro elemento igualar a posição de uma parede.
- Corações - Dão um ponto de vida a Starman. Surgem periodicamente em posições aleatórias.
- Balas - Podem ser disparadas por Starman na direção que pretender.
- Movimento da Bala - A bala pode-se mover para cima, para baixo, para a esquerda ou para a direita. Ao se mover, caso vá contra uma parede, desaparece. Caso vá contra um monstro, causa-lhe 1 ponto de dano e também desaparece.
- Construção da Arena - A partir de um ficheiro de texto, é possível construir uma arena. Os caracteres são interpretados como Parede, Starman ou Hunter e colocados na arena tendo em conta a sua posição no texto. Apenas estes elementos estão presentes no ficheiro, pois os outros elementos aparecem gradualmente e de forma não predefinida.
- Controlos - O jogador pode-se mover através das setas e disparar para cima (tecla W), para baixo (tecla S), para a esquerda (tecla A) ou para a direita (tecla D).
- Deteção de colisões - Colisões entre diferentes elementos são detetadas, permitindo funcionalidades como um elemento ser obstáculo de outro (Ex: Starman não consegue atravessar paredes) ou um elemento causar dano ao outro ao entrarem em contacto (Ex: as balas danificam os inimigos).


### PLANNED FEATURES

- Das funcionalidades planeadas, apenas duas não foram implementadas, devido a restrições de tempo: consulta da potuação mais alta e diferentes níveis para escolher.


### DESIGN

#### ESTRUTURA GERAL

**Problem in Context**
- Num jogo desta natureza, é necessário gerir várias componentes. Não só é preciso lidar com os vários elementos da arena, mantendo as suas posições, vidas e outros atributos coordenados, como ainda se deve tornar o conteúdo desejado visível e tem de se definir como o jogo se comporta dadas as ações do jogador. Além disso, é necessário gerir os vários estados do jogo, como o Menu, o jogo em si, o estado de pausa, etc.

**The Pattern.**
- Para lidar com tudo isto, o projeto adota uma estrutura Model-View-Controller (MVC). Na componente Model do projeto, está definido a lógica e os dados dos componentes base do jogo, como, por exemplo, a Arena e os elementos que a constituem. Na componente View, está definido como a informação do jogo é apresentada visualmente ao jogador, sendo esta apresentação atualizada quando o Model muda. Por fim, a componente Controller define como o input do utilizador e a passagem do tempo afetam o jogo, processando as suas ações. Funciona como um intermediário entre Model e View. Além disso, o projeto aplica State Pattern, que permite que objetos alterem o seu comportamento de acordo com mudanças de estado interno.

**Implementation**
![img.png](images/img.png)
![UML.png](images/UML.png)

**Consequences**
- Com esta estrutura, o projeto torna-se mais acessível, já que as preocupações estão separadas, tornando o código mais mantível, pois uma mudança numa das componentes de MVC não indica necessariamente uma mudança nas outras componentes, e facilita o desenvolvimento paralelo do projeto por diferentes membros do grupo.
- Single Responsability Principle é respeitado.
- Os estados estão explícitos no código, não estando dependentes de uma série de ‘flags’.
- Facilita a adição de novas funcionalidades ao longo do desenvolvimento.



#### O MOVIMENTO DE MONSTROS É DEMASIADO COMPLEXO

**Problem in Context**
- Neste jogo, o movimento de cada monstro está dependente da sua posição relativa à estrela e a Starman e do tipo de monstro que é. Hunters seguem sempre Starman. Guardians só seguem starman se este estiver perto. Caso contrário, se se encontrarem nas proximidades da estrela, movem-se aleatoriamente perto desta. Senão, procuram aproximar-se da estrela. Assim, um único método para definir estas opções de movimento seria demasiado complexo.

**The Pattern**
- Para contrariar isso, foi aplicado um State Pattern aos monstros, que lhes permite alterar o seu comportamento de acordo com um estado interno.

**Implementation**
- Foram criados 3 estados, GuardStarState, ApproachStarState e FollowStarmanState, que implementam a interface MonsterState e que têm funções para o movimento de um monstro numa arena.
- Em GuardStarState, o movimento é aleatório nas proximidades da estrela.
- Em ApproachStarState, o movimento é em direção à estrela.
- Em FollowStarmanState, o movimento é em direção a Starman.
- Foi dado aos monstros o atributo state, do tipo MonsterState.
- A função do movimento dos monstros atualiza o estado e de seguida chama a função do movimento do seu estado.
- Na atualização de estado, o estado é FollowStarmanState se o monstro for Hunter ou se Starman estiver perto.
- Caso contrário, se a estrela estiver perto, é GuardStarState.
- Caso contrário, é ApproachStarState.

**Consequences**
- É mais fácil implementar novas opções de movimento, basta criar um novo estado e aplicá-lo na atualização de estado dos monstros.
- Há uma melhor separação de preocupações.
- Ajuda a reduzir instruções condicionais excessivas, já que as transições de estado são tratadas por objetos de estado individuais em vez de grandes blocos de lógica condicional.
- Promove Object-Oriented Programming.


#### CONSTRUÇÃO DA ARENA

**Problem in Context**
- Numa arena, estão presentes elementos muito diversos, como Starman, monstros, balas, vidas, etc. Assim, a contrução de diferentes arenas pode ser uma tarefa complexa.

**The Pattern**
- Assim, foi usado um Builder Pattern, que permite construir objetos complexos passo a passo, havendo código mais simples.

**Implementation**
-Neste jogo, os elementos que aparecem numa posição predefinida no início são Starman, Hunters e as paredes. Assim, para se criar um nível, desenha-se com texto a arena, usando "#" para representar paredes, "@" para representar Starman e "H" para representar Hunters. A classe Builder lê cada carater e cria um objeto da classe correspondente, com posição igual à do carater no texto.

**Consequences**
- Consegue-se criar níveis sem alterar o código. É respeitado o Open/Closed Principle.
- Há separação de preocupações entre o criador da arena e a arena em si.


#### GUI

**Problem in Context**
- No que diz respeito à GUI, 2 problemas foram encontrados. Por um lado, ainda que estejamos unicamente a usar a biblioteca Lanterna, gostariamos de deixar aberta a possibilidade de introdução de outras GUIs. Por outro lado, esta biblioteca tem muitas funcionalidades que não nos são úteis, logo apenas iriam complicar o código.

**The Pattern**
- Assim, foi usado um Strategy Pattern e também podem ser identificadas características de Facade Patter. O strategy Pattern usa uma interface para GUIs. Assim, é fácil adicionar novas GUIs ao código sem alterar nada, basta implementar a interface. Além disso, a classe LanternaGUI pode ser vista como uma interface para um subsistema complexo, permitindo-nos apenas incluir as que importam. Pode-se, então, considerar isto um Facade Pattern.

**Implementation**
- Foi criada a interface GUI, que pode ser implementada por qualquer GUI que queiramos usar (neste caso, Lanterna). Qualquer método que precise de uma GUI usa a interface, não a GUI específica.

**Consequences**
- Simplificação do uso da biblioteca Lanterna.
- Possibilidade de introduzir novas GUIs.




### KNOWN CODE SMELLS

- Os code smells identificados anteriormente foram corrigidos. Não se identificou mais code smells relevantes. 

### TESTING
Test Coverage:
![testCoverage.png](images%2FtestCoverage.png)


### SOURCES

- Este jogo tem como base o projeto 'Hero' (https://github.com/arestivo/hero-solid/).

### SELF-EVALUATION

- Carlos Costa: 50%
- Diomaxi Morais: 50%
