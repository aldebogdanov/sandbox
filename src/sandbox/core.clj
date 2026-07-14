(ns sandbox.core
  (:require [criterium.core :as c]))

(defn bench-min-max []
  (let [data (vec (range 1000))]

    (println "\n=== MIN BENCHMARKS (1000 elements) ===")

    (println "\nReduce approach:")
    (c/quick-bench (reduce min data))

    (println "\nApply approach:")
    (c/quick-bench (apply min data))

    (println "\n=== MAX BENCHMARKS (1000 elements) ===")

    (println "\nReduce approach:")
    (c/quick-bench (reduce max data))

    (println "\nApply approach:")
    (c/quick-bench (apply max data)))

  (println "\n=== WITH LARGER DATASET (10000 elements) ===")
  (let [large-data (vec (range 10000))]
    (println "\nMin - Reduce:")
    (c/quick-bench (reduce min large-data))

    (println "\nMin - Apply:")
    (c/quick-bench (apply min large-data))

    (println "\nMax - Reduce:")
    (c/quick-bench (reduce max large-data))

    (println "\nMax - Apply:")
    (c/quick-bench (apply max large-data))))

(defn -main [& args]
  (bench-min-max))
