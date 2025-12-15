(ns jorgen.aoc25.dec05
  (:require
    [jorgen.util :as util]))


(def sample (util/file->lines "dec05_sample.txt"))
(def input (util/file->lines "dec05_input.txt"))


(defn parse-db [lines]
  (let [db (util/parse-blocks lines)
        r (first db)
        ranges (sort (->> r
                          (map #(re-seq #"(\d*)-(\d*)" %))
                          (map #(rest (first %)))
                          (mapv #(mapv parse-long %))))]
    {:ranges ranges :ids (map parse-long (second db))}))


(defn fresh? [i [s e]]
  (and (>= i s)
       (<= i e)))


(defn any-fresh? [id ranges]
  (loop [r (first ranges)
         rest-ranges (rest ranges)
         found-fresh? false]
    (cond
      (empty? r) found-fresh?
      found-fresh? true
      :else
      (let [included (fresh? id r)]
        (recur (first rest-ranges)
               (rest rest-ranges)
               included)))))


(defn count-fresh [db]
  (->> (map #(any-fresh? % (:ranges db)) (:ids db))
       (remove false?)
       count))


(defn merge-ranges [[S E] [s e]]
  (cond
    (= [S E] [s e]) [S E]
    (and (= S s) (< E e)) [s e]
    (and (<= S s) (= E e)) [S E]
    (and (<= S s) (= E s)) [S e]
    (<= S E s e) [[S E] [s e]]
    (<= S s e E) [S E]
    (and (<= S s) (< E e)) [S e]
    :else nil))


(defn range-into-acc [acc m]
  (if (every? vector? m)
      (conj acc (last m))
      (conj (vec (drop-last 1 acc)) m)))


(defn merge-all-ranges [ranges]
  (loop [range (second ranges)
         remaining (drop 2 ranges)
         acc [(first ranges)]]
    (if (empty? range)
      acc
      (let [last-acc (last acc)
            m (merge-ranges last-acc range)
            a (range-into-acc acc m)]
        (recur (first remaining) (rest remaining) a)))))


(defn part1 [lines]
  (->> lines
       parse-db
       count-fresh))


(defn part2 [lines]
  (->> (merge-all-ranges (:ranges (parse-db lines)))
       (map #(- (inc (last %)) (first %)))
       (reduce +)))


(comment
  (time (part1 (util/file->lines "dec05_sample.txt")))
  (time (part1 (util/file->lines "dec05_input.txt")))
  (time (part2 (util/file->lines "dec05_sample.txt")))
  (time (part2 (util/file->lines "dec05_input.txt"))))
