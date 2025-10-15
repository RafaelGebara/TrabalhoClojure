(ns trabalho.atividade)

(def limite-aprovacao 60)

(defn classificar-nota [nota]
  (cond
    (>= nota 90) "A"
    (>= nota 80) "B"
    (>= nota 70) "C"
    (>= nota 60) "D"
    :else "F"))

(defn desempenho-geral [media]
  (if (>= media 80)
    "Turma excelente!"
    (if (>= media 60)
      "Bom desempenho!"
      "É necessário melhorar!")))

(defn -main []
  (println "Quantos alunos na turma?")
  (let [qtd (Integer/parseInt (read-line))]
    (loop [i 1
           soma 0
           aprovados 0]
      (if (> i qtd)
        (let [media (/ soma qtd)]
          (println)
          (println (format "Média da turma: %.1f" media))
          (println "Aprovados:" aprovados)
          (println "Desempenho geral:" (desempenho-geral media)))
        (do
          (println (format "Nome do aluno %d:" i))
          (let [nome (read-line)]
            (println "Nota:")
            (let [nota (Double/parseDouble (read-line))
                  conceito (classificar-nota nota)
                  aprovado? (>= nota limite-aprovacao)]
              (println (format "%s - Conceito: %s" nome conceito))
              (recur (inc i)
                     (+ soma nota)
                     (if aprovado? (inc aprovados) aprovados)))))))))
