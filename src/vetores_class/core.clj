(ns vetores-class.core
  (:require [clojure.string :as str]))

;; -----------------------------------------------------------------------------
;; 1. Criação de Vetores
;; -----------------------------------------------------------------------------

;; Vetores Literais
(def vetor-vazio [])
(def vetor-de-numeros [1 2 3 4 5])
(def vetor-de-strings ["maçã" "banana" "laranja"])
(def vetor-misto [1 "dois" :tres true])

;; Usando `vec` para converter outras coleções em vetor
(def lista-para-vetor (vec '(a b c)))
(def conjunto-para-vetor (vec #{:x :y :z}))

;; Usando `vector` (raramente usado diretamente)
(def outro-vetor (vector 10 20 30))

;; -----------------------------------------------------------------------------
;; 2. Acessando Elementos
;; -----------------------------------------------------------------------------

;; Acesso direto por índice (retorna nil se o índice for inválido)
(def primeiro-elemento (get vetor-de-numeros 0))
(def segundo-elemento (vetor-de-strings 1)) ; Sintaxe de função

;; Usando `nth` (lança IndexOutOfBoundsException se o índice for inválido)
(def terceiro-elemento (nth vetor-de-numeros 2))

;; `get` com valor padrão (útil para evitar erros)
(def elemento-inexistente (get vetor-de-numeros 10 "Não encontrado"))

;; -----------------------------------------------------------------------------
;; 3. Adicionando Elementos (operações imutáveis)
;; -----------------------------------------------------------------------------

;; `conj` - Adiciona um elemento ao final do vetor
(def vetor-com-novo-item (conj vetor-de-numeros 6)) ; [1 2 3 4 5 6]

;; Adicionando múltiplos itens com `into` (junta duas coleções)
(def vetor-com-mais-itens (into vetor-de-numeros [7 8])) ; [1 2 3 4 5 7 8]

;; `concat` - Junta vetores, mas retorna uma sequência, não um vetor
(def sequencia-concatenada (concat vetor-de-numeros [9 10])) ; (1 2 3 4 5 9 10)
(def vetor-concatenado (vec (concat vetor-de-numeros [9 10]))) ; [1 2 3 4 5 9 10]

;; -----------------------------------------------------------------------------
;; 4. Removendo Elementos (operações imutáveis)
;; -----------------------------------------------------------------------------

;; `pop` - Remove o último elemento
(def vetor-sem-ultimo (pop vetor-de-numeros)) ; [1 2 3 4]

;; Exemplo de função para remover o último item (como no original)
(defn desistir-ultima-compra
  "Remove o último item de uma lista de compras."
  [compras]
  (pop compras))

(def compras-originais ["Arroz" "Feijão" "Carne"])
(def compras-apos-desistencia (desistir-ultima-compra compras-originais)) ; ["Arroz" "Feijão"]

;; `subvec` - Retorna um sub-vetor
(def sub-vetor (subvec vetor-de-numeros 1 4)) ; [2 3 4] (do índice 1 ao 3)

;; Removendo um elemento específico por valor (usando filter)
(def vetor-sem-tres (vec (filter #(not= % 3) vetor-de-numeros))) ; [1 2 4 5]

;; -----------------------------------------------------------------------------
;; 5. Atualizando Elementos (operações imutáveis)
;; -----------------------------------------------------------------------------

;; `assoc` - Associa um novo valor a um índice específico
(def vetor-com-item-atualizado (assoc vetor-de-numeros 0 100)) ; [100 2 3 4 5]

;; Exemplo de função para substituir o primeiro nome (como no original)
(defn substituir-primeiro-nome
  "Substitui o primeiro nome em um vetor de nomes."
  [nomes novo-primeiro-nome]
  (assoc nomes 0 novo-primeiro-nome))

(def lista-nomes ["João" "Maria" "José"])
(def lista-nomes-atualizada (substituir-primeiro-nome lista-nomes "Pedro")) ; ["Pedro" "Maria" "José"]

;; -----------------------------------------------------------------------------
;; 6. Informações sobre Vetores
;; -----------------------------------------------------------------------------

;; `count` - Número de elementos
(def tamanho-do-vetor (count vetor-de-numeros)) ; 5

;; `empty?` - Verifica se o vetor está vazio
(def eh-vazio (empty? vetor-vazio)) ; true
(def nao-eh-vazio (empty? vetor-de-numeros)) ; false

;; `vector?` - Verifica se é um vetor
(def eh-um-vetor (vector? vetor-de-numeros)) ; true
(def nao-eh-um-vetor (vector? '(1 2 3))) ; false

;; -----------------------------------------------------------------------------
;; 7. Operações Comuns com Vetores (Higher-Order Functions)
;; -----------------------------------------------------------------------------

;; `map` - Aplica uma função a cada elemento
(def numeros-dobrados (map #(* % 2) vetor-de-numeros)) ; (2 4 6 8 10) (retorna uma sequência)
(def numeros-dobrados-vetor (vec (map #(* % 2) vetor-de-numeros))) ; [2 4 6 8 10]

;; `filter` - Filtra elementos com base em um predicado
(def numeros-pares (filter even? vetor-de-numeros)) ; (2 4) (retorna uma sequência)
(def numeros-pares-vetor (vec (filter even? vetor-de-numeros))) ; [2 4]

;; `reduce` - Reduz uma coleção a um único valor
(def soma-dos-numeros (reduce + vetor-de-numeros)) ; 15

;; -----------------------------------------------------------------------------
;; 8. Vetores Aninhados
;; -----------------------------------------------------------------------------

(def matriz [[1 2 3]
             [4 5 6]
             [7 8 9]])

(def primeiro-linha (get matriz 0)) ; [1 2 3]
(def elemento-central (get (get matriz 1) 1)) ; 5

;; Acessando elemento de matriz usando sintaxe de função
(def elemento-central-curto (-> matriz (get 1) (get 1))) ; 5

;; -----------------------------------------------------------------------------
;; Exemplo de uso da função 'imprime-primeiro-nome' consolidada
;; -----------------------------------------------------------------------------

(defn imprime-primeiro-nome
  "Imprime o primeiro nome de um vetor, com um valor padrão se não existir."
  [nomes]
  (println (get nomes 0 "Nome Desconhecido")))

(imprime-primeiro-nome ["Ana" "Bruno" "Carlos"]) ; Imprime "Ana"
(imprime-primeiro-nome []) ; Imprime "Nome Desconhecido"
(imprime-primeiro-nome nil) ; Imprime "Nome Desconhecido"

;; -----------------------------------------------------------------------------
;; Exemplos do arquivo original, reestruturados
;; -----------------------------------------------------------------------------

;; `conj` em coleções não-vetor
(comment
  (conj nil "Banana") ; ("Banana")
  (conj '() "Banana") ; ("Banana")
  (conj (conj nil "A") "B") ; ("B" "A") - note a ordem para listas
  (conj [1 2 3] nil) ; [1 2 3 nil]
  )
