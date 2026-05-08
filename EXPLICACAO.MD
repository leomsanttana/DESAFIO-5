
O código foi desenvolvido para realizar a contagem de frequência das palavras presentes em um texto. Inicialmente, o texto passa por um tratamento para facilitar a contagem, utilizando toLowerCase() para deixar todas as palavras minúsculas e replace() para remover pontuações.

Depois disso, o texto é separado em palavras utilizando split(), permitindo percorrer cada palavra individualmente. Para armazenar a quantidade de vezes que cada palavra aparece, foi utilizado um HashMap, onde a palavra fica como chave e sua frequência como valor.

Durante o percurso das palavras, o programa verifica se a palavra já existe no HashMap utilizando containsKey(). Caso exista, sua quantidade é incrementada; caso contrário, ela é adicionada com valor inicial igual a 1.

Em seguida, foi criada uma lista com as chaves do HashMap para permitir a ordenação das palavras. A utilização do Collections.sort() junto com uma expressão lambda permitiu ordenar as palavras pela quantidade de ocorrências, da maior para a menor.

Por fim, o programa percorre a lista ordenada e exibe cada palavra junto com sua quantidade de aparições no texto.