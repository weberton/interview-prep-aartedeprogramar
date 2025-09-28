# Remove Nth Node From End of List

Este diretório contém a solução para o problema clássico de entrevistas **Remove Nth Node From End of List** (LeetCode 19).  
A implementação está em **Java**, utilizando o padrão **Two Pointers (dois ponteiros)**.

## Enunciado do problema
Dada uma lista encadeada, remova o n-ésimo nó a partir do fim e retorne a lista ajustada.

### Exemplo
Entrada:
```
Lista: 1 -> 2 -> 3 -> 4 -> 5
n = 2
```

Saída:
```
1 -> 2 -> 3 -> 5
```
📑 Veja também a [visualização passo a passo em PDF](docs/RemoveNthNode-slide.pdf).


## Solução em Java
A técnica usada foi **Two Pointers**, que permite resolver em apenas uma passada (`O(n)`), usando dois ponteiros com deslocamento de `n` posições.

[👉 Veja o artigo completo no blog A Arte de Programar](https://aartedeprogramar.tech/remove-nth-node-from-end-of-list-two-pointers-java/)

## Complexidade
- **Tempo:** O(n)
- **Espaço:** O(1)

## Arquivos
- `RemoveNthNode.java` → implementação em Java com comentários.
