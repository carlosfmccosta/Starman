## LDTS_0807 - Bowie The Starman

IN THE YEAR 3023, EARTH IS RULED BY SCARY MONSTERS FROM MARS, WHO HAVE STARTED TO STEAL THE POWER OF SHOOTING STARS IN ORDER TO EXTERMINATE HUMANIY.

THE STARS IN THE SKY, NOT WANTING THEIR POWER TO BE USED FOR EVIL, GIFTED BOWIE, ONE OF THE LAST SURVIVING HUMANS, A STAR CANNON, MAKING HIM THE LEGENDARY HERO STARMAN.

NOW BOWIE IS THE LAST HOPE FOR THE STARS AND FOR HUMANITY, AND ONLY YOU CAN HELP HIM. SHOOT MONSTERS AND COLLECT FALLEN STARS IN THIS AMAZING SURVIVAL GAME. TOGETHER, YOU AND BOWIE CAN BE HEROES!

Este projeto foi elaborado por Carlos Costa (up202205908@fe.up.pt) e Diomaxi Morais (up202109247@fe.up.pt).

### IMPLEMENTED FEATURES

- Criação da Arena - Na arena em que o jogo decorre, está presente um Starman, Monstros (Hunters e Guardians), Paredes, Corações e uma estrela.
- Starman - Starman, a personagem que o jogador irá controlar, possui uma posição e uma determinada quantidade de vidas (inicialmente 10). As vidas diminuem quando sofre dano. Se ficar sem vidas, morre. Pode-se mover para cima, para baixo, para a direita ou para a esquerda.
- Monstros - Monstros têm posição, vidas e uma determinada quantidade de dano que causam. Há 2 tipos de monstros inimigos: Hunters e Guardians. Hunters têm menos vida que Guardians, mas Guardians fazem menos dano.
- Estrela - A cada momento, só pode existir 1 estrela na arena. Quando uma estrela aparece, 4 Guardians aparecem à sua volta (caso tenham espaço).
- Paredes - Paredes bloqueiam o caminho dos outros elementos: é impossível a posição de outro elemento ser igual à posição de uma parede.
- Corações - A arena possui corações em diferentes posições.
- Bala - Num dado momento, só pode haver no máximo uma bala na arena, numa determinada posição. 
- Movimento da Bala - A bala pode-se mover para cima, para baixo, para a esquerda ou para a direita. Ao se mover, caso vá contra uma parede, desaparece. Caso vá contra um monstro, causa-lhe dano e também desaparece.
- Movimento dos monstros - Hunters seguem Starman a qualquer momento. Guardians apenas o seguem se este estiver próximo. Caso contrário, se estiverem perto da estrela, movem-se aleatoriamente nas suas proximidades, sem se afastar demasiado e sem se sobrepôr a paredes, à estrela ou a outros monstros. Caso se encontrem longe de Starman e da estrela, movimentam-se de forma a se aproximarem da estrela.
- Construção da Arena - A partir de um ficheiro de texto, é possível construir uma arena. Os caracteres são interpretados como Parede, Starman ou Hunter e colocados na arena tendo em conta a sua posição no texto. Apenas estes elementos estão presentes no ficheiro, pois os outros elementos aparecem gradualmente e de forma não predefinida.


### PLANNED FEATURES

- Menu - O jogo terá um Menu, no qual se poderá selecionar o que se pretende fazer: jogar, ver mais informações sobre o projeto (como, por exemplo, os autores) ou sair do jogo.
- Pontuação - Tendo em conta que o objetivo do jogo é apanhar estrelas, o jogo terá uma pontuação igual ao número de estrelas apanhadas. Será também possível ver o High Score.
- Disparo da Bala - No jogo, Starman poderá disparar uma bala, na direção que o jogador pretender, avançando nessa direção até uma parede ou um monstro. Em cada momento do jogo, só pode haver uma bala, logo o disparo de uma nova bala quando outra se encontre presente na arena faz com que esta desapareça.
- Escolha de Nível - O jogador terá opções de arenas de jogo (por exemplo, uma opção pode ter poucas paredes, permitindo melhor mobilidade, enquanto outra tem muitas paredes, limitando o movimento, o que pode criar um desafio interessante para o jogador).



### DESIGN

#### O JOGO TEM MUITAS COMPONENTES

**Problem in Context**
Num jogo desta natureza, é necessário gerenciar várias componentes. Não só é preciso lidar com os vários elementos da arena, mantendo as suas posições, vidas e outros atributos coordenados, como ainda se deve tornar o conteúdo desejado visível e tem de se definir como é que o jogo se comporta dadas as ações do jogador. Além disso, é necessário gerenciar os vários estados do jogo, como o Menu, o jogo em si, o estado de pausa, etc..

**The Pattern.**
Para lidar com tudo isto, o projeto adota uma estrutura Model-View-Controller (MVC). Na componente Model do projeto, está definido o comportamento e os dados dos componentes base do jogo, como por exemplo a Arena e os elementos que a constituem. Na componente View, está definido como a informação do jogo é apresentada ao jogador, sendo esta apresentação atualizada quando o Model muda. Por fim, a componente Controller define como o input do utilizador afeta o jogo, processando as suas ações. Funciona como um intermediário entre Model e View. Além disso, o projeto aplica State Pattern, que permite que objetos alterem o seu comportamento de acordo com mudanças de estado interno.

**Implementation**
![Game_Model_UML drawio](https://github.com/FEUP-LDTS-2023/project-l08gr07/assets/125651396/7fcacbe7-8705-45d3-8abe-dc0c0bdaf39d)

**Consequences**
Com esta estrutura, o projeto torna-se mais acessível, já que as preocupações estão separadas, tornando o código mais mantível, pois uma mudança numa das componentes de MVC não indica necessariamente uma mudança nas outras componentes, e facilita o desenvolvimento paralelo do projeto por diferentes membros do grupo.
No contexto do jogo, torna-se mais fácil gerir as diferentes variáveis. Por exemplo, é possível apresentar o high score no menu: se se tiver uma stack de estados e o estado de jogo estiver por cima do estado do menu, ao perder o jogo pode-se retornar ao menu, cujo estado poderá ter acesso à pontuação do jogo anterior.


#### KNOWN CODE SMELLS

- Tamanho da classe Arena em Model - Neste momento, a classe Arena em Model é muito extensa. Possui muitos atributos e funções membro. Isto pode ser prejudicial, pois um erro em parte da classe pode-se tornar muito difícil de corrigir se tiver efeitos no resto dela.

- Movimento dos Monstros - A função monsterMove(), em que todos os monstros da arena mudam de posição, é muito extensa, pois tem muitas verificações condicionais, dependentes, por exemplo, do tipo de monstro em que o iterador se encontra, da sua distância ao jogador, da sua distância à estrela, se o movimento ideal é possível, etc.. Isto, somado à iteração por toda a lista de monstros e ao movimento em si, torna a função muito longa. Esta talvez pudesse ser dividida em partes menores e mais específicas.

- Muitos desvios condicionais - Em diversas partes do código, é necessária a verificação de várias condições. Isto não só se aplica à função mencionada anteriormente, como também às funções que adicionam novos elementos à arena e às funções que os movem. Tendo em conta que a maior parte destas verificações estão relacionadas com a posição dos elementos, provavelmente seria mais prático criar métodos que verifiquem várias características da posição de uma só vez, em vez de chamar vários métodos para cada verificação.

### TESTING
Model Test Coverage:
<img width="710" alt="model test coverage" src="https://github.com/FEUP-LDTS-2023/project-l08gr07/assets/125651396/556bb62f-e696-4a8b-8673-2ec7e5769b25">

### SELF-EVALUATION

- Carlos Costa: 50%
- Diomaxi Morais: 50%
