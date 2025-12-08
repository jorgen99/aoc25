(ns jorgen.aoc25.dec06
  (:require
    [clojure.string :as str]
    [jorgen.util :as util]))


(defn calculate [problem op]
  (->> problem
       (map util/number-from-number-col)
       (apply op)))

(defn parse-ops [ops-line]
  "Turn op string into actual function

  (resolve (symbol \"+\"))
  ; => #'clojure.core/+
  "
  (as-> ops-line $
        (str/split $ #"\s+")
        (mapv #(resolve (symbol %)) $)))


(defn column-values [values]
  (->> values
       (util/transpose)
       (map #(map str %))
       (map (fn [v] (remove #(= % " ") v)))
       (mapv #(mapv parse-long %))))


(defn part2 [lines]
  (let [ops (parse-ops (last lines))
        column-vals (column-values (drop-last 1 lines))]
    (loop [v column-vals
           ops-idx 0
           problem []
           acc []]
      (if (= ops-idx (count ops))
        (apply + acc)
        (let [column (first v)
              rv (rest v)]
          (if (empty? column)
            (recur rv (inc ops-idx) [] (conj acc (calculate problem (nth ops ops-idx))))
            (recur rv ops-idx (conj problem column) acc)))))))

(defn part1 [lines]
  (let [vals (->> (drop-last 1 lines)
                  (map util/parse-longs)
                  util/transpose)
        ops (parse-ops (last lines))]

    (->> (util/zip ops vals)
         (map (fn [[op xs]] (apply op xs)))
         (reduce +))))


(comment
  (time (part1 (util/file->lines "dec06_sample.txt")))
  (time (part1 (util/file->lines "dec06_input.txt")))
  (time (part2 (util/file->lines "dec06_sample.txt")))
  (time (part2 (util/file->lines "dec06_input.txt"))))


