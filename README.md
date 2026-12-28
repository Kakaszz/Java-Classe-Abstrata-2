# Java-Classe-Abstrata-2

Projeto acadêmico em Java que demonstra **classe abstrata**, **herança** e **polimorfismo** com cartões de felicitação.

## Conceitos aplicados

- **Classe abstrata:** `CartaoWeb` guarda o destinatário e não pode ser instanciada diretamente
- **Método abstrato:** `showMessage()` é implementado por cada tipo de cartão
- **Herança:** `DiaDosNamorados`, `Natal` e `Aniversario` estendem `CartaoWeb`
- **Polimorfismo:** variáveis do tipo `CartaoWeb` exibem a mensagem do cartão criado

## Estrutura

```
src/uscs/
├── CartaoWeb.java         # Classe abstrata
├── DiaDosNamorados.java   # Cartão de Dia dos Namorados
├── Natal.java             # Cartão de Natal
├── Aniversario.java       # Cartão de aniversário
└── TesteCartao.java       # Classe principal (main)
```

## Como executar

**Pelo NetBeans:** abra a pasta do projeto em *File > Open Project*, clique com o botão direito em `TesteCartao.java` e escolha *Run File*.

**Pelo terminal** (com o JDK instalado), na pasta do projeto:

```bash
javac -encoding UTF-8 -d out src/uscs/*.java
java -cp out uscs.TesteCartao
```

## Saída

```
Feliz Dia dos Namorados FernandaEu Te Amo!!!
Feliz Natal CarolQue seu Feliz Natal, seja repleto de alegria!!!
Feliz Aniversario KayaneQue Deus te abençoe sempre, felicidades!!!
```

## Autor

[Kakaszz](https://github.com/Kakaszz)