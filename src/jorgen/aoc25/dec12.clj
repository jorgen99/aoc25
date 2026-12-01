(ns jorgen.aoc25.dec12
  (:require
    [clojure.string :as str]
    [jorgen.util :as util]))


(def sample (util/file->lines "dec12_sample.txt"))
(def input (util/file->lines "dec12_input.txt"))

(defn fits? [[w h & amounts]]
  (let [no-of-patterns (reduce + amounts)
        area (* w h)
        _ (prn "no-of-patterns" no-of-patterns "area" area)]
    (<= (* 9 no-of-patterns) area)))

#_(let [db (util/parse-blocks input)]
    (->> (last db)
         (map #(util/parse-longs %))
         (map fits?)
         (filter true?)
         count))


(let [lines sample]
  lines)


(defn part1 [lines]
  1)


(comment
  (time (part1 sample))
  #_(time (part1 input))
  #_(time (part2 sample))
  #_(time (part2 input)))


