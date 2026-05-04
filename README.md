# 🐸 Morse Jutsu - Codificador de Mensagens Secretas

## 📜 Sobre o Projeto
O Morse Jutsu é uma aplicação CLI (Command Line Interface) desenvolvida em Java Puro (Java SE). Inspirado na temática ninja (Naruto), o sistema atua como um tradutor bidirecional de Código Morse. Mais do que um simples tradutor, o projeto foi arquitetado com o propósito de aplicar na prática Estruturas de Dados Avançadas e princípios de Arquitetura de Software (Clean Code e SOLID).

O sistema é capaz de converter textos para Código Morse (emitindo sinais visuais e sonoros cadenciados), decodificar sequências Morse de volta para texto legível, e inverter mensagens secretas antes da codificação.


## 🏗️ Arquitetura e Padrões de Projeto

O projeto foge do script procedural comum e adota uma Arquitetura em Camadas, garantindo a Separação de Responsabilidades (Single Responsibility Principle do SOLID):

* domain: Contém o vocabulário do sistema, como o Enum JutsuSign que gerencia o estado, a representação visual (emojis) e a duração em milissegundos dos pontos e traços.

* datastructure: Camada core com a implementação manual de árvores e dicionários em memória.

* service: Onde residem as lógicas de negócio. Cada serviço faz apenas uma coisa (Codificar, Decodificar, Inverter ou Tocar Áudio).

* cli: O ponto de entrada da aplicação (Main), contendo o menu interativo via terminal.



## 🧠 Estruturas de Dados Aplicadas

O grande diferencial técnico deste projeto é o uso rigoroso da estrutura de dados correta para cada problema específico:

* Árvore Binária (Binary Tree): Implementada do zero (MorseTree e MorseNode) para realizar o Decoding. Em vez de iterar sobre uma lista inteira (o que geraria uma complexidade de tempo linear $O(n)$), a árvore permite a decodificação imediata através da navegação pelos nós (esquerda para ponto, direita para traço).

* Filas (Queue - FIFO): Utilizada no Encoding. A sequência gerada é enfileirada (LinkedList) para garantir que o serviço de áudio processe e consuma (poll) os sinais visuais e sonoros na exata ordem em que foram gerados, respeitando o tempo de execução no console.

* Pilhas (Stack - LIFO): Aplicada na funcionalidade de "Pergaminho Inverso". Os caracteres da mensagem são empilhados (push) e desempilhados (pop) para reverter o texto de forma eficiente antes da tradução.

* Map (HashMap): Utilizado como dicionário estático para mapear rapidamente a relação de $1:1$ entre caracteres do alfabeto e seus respectivos códigos Morse iniciais.


## ⚙️ Funcionalidades

* Codificar Mensagem: Recebe um texto alfanumérico e o converte para uma fila de sinais, reproduzindo-os em tempo real com áudio e símbolos visuais no terminal.

* Decodificar Pergaminho: Recebe uma String de pontos e traços (ex: .- - .-..) e percorre a Árvore Binária para revelar a palavra original.

* Pergaminho Inverso: Pega uma mensagem do usuário, inverte a ordem das letras utilizando uma Pilha (Stack) e realiza a codificação.


## 🛠️ Tecnologias Utilizadas

* Java SE (17+): Linguagem base.

* javax.sound.sampled: API nativa do Java utilizada para gerar ondas senoidais puras (frequência de 600Hz) na placa de som do computador, simulando bips reais de telégrafo/Morse sem depender de bibliotecas externas (como mp3 ou wav de terceiros).

* Scanner API: Para interação e captura de dados via terminal de comandos.

## ⚙️ Como Executar
Por ser uma aplicação baseada em Java Core, não há necessidade de gerenciadores de dependência (como Maven ou Gradle) ou servidores de aplicação.

    1. Clone este repositório:

```
    git clone [https://github.com/SEU-USUARIO/challenge-morse.git](https://github.com/SEU-USUARIO/challenge-morse.git)
```

    2. Abra o projeto em sua IDE de preferência (IntelliJ IDEA, Eclipse, VS Code, etc.).

    3. Execute o método main da classe Principal.java.

    4. Todo o fluxo de dados e respostas dos requisitos será impresso sequencialmente no terminal/console da IDE.

### Desenvolvido com dedicação por Pedro Henrique Querino Oliveira 💻

[LinkedIn](https://www.linkedin.com/in/pedro-henriqueqo) | [Meu Portfólio](https://portfolio-pedrohqo.vercel.app/)
