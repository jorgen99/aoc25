(ns jorgen.aoc25.dec10
  (:require
    [clojure.math.combinatorics :as comb]
    [jorgen.util :as util]))


(def sample (util/file->lines "dec10_sample.txt"))
(def input (util/file->lines "dec10_input.txt"))


(defn ->lights [s]
  (mapv #(if (= \. %) false true) s))


(defn ->buttons [s]
  (map util/parse-longs
       (re-seq #"\(.*?\)" s)))


(defn ->machine [line]
  (let [groups (first (re-seq #"(\[.*\])(.*)(\{.*\})" line))
        target-str (drop-last 1 (rest (second groups)))
        all-off (vec (repeat (count target-str) false))]
    {:lights  all-off
     :buttons (->buttons (nth groups 2))
     :target  (->lights target-str)}))


(defn toggle [lights switch]
  (update-in lights [switch] not))


(defn press-button [lights button]
  (reduce (fn [acc switch]
            (toggle acc switch))
          lights
          button))


(defn combos [v n]
  (cond
    (= 1 n) (mapv vector v)
    (= 2 n) (for [v1 v v2 v :when (not= v1 v2)] [v1 v2])
    :else (comb/selections v n)))


(defn machine-on? [buttons final-state]
  (let [all-lights-off (vec (repeat (count final-state) false))]
    (loop [button (first buttons)
           buttons-to_press (rest buttons)
           lights all-lights-off
           presses []]
      (cond
        (= lights final-state) true
        (nil? button) false
        :else
        (let [ligts-after-pressed (press-button lights button)
              next-button (first buttons-to_press)
              remaining-buttons (rest buttons-to_press)]
          (recur next-button
                 remaining-buttons
                 ligts-after-pressed
                 (conj presses button)))))))


(defn no-of-toggles-to-turn-on [machine]
  (let [target (:target machine)
        buttons (:buttons machine)
        button-combinations (combos buttons 1)]
    (loop [idx 1
           buttons-to-press (first button-combinations)
           remaining-button-presses (rest button-combinations)
           solution []]
      (if (not-empty solution)
        (count solution)
        (if (empty? buttons-to-press)
          (let [new-button-combinations (combos buttons (inc idx))]
            (recur (inc idx) (first new-button-combinations) (rest new-button-combinations) []))
          (if (true? (machine-on? buttons-to-press target))
            (recur idx nil nil buttons-to-press)
            (recur idx (first remaining-button-presses) (rest remaining-button-presses) solution)))))))


(defn part1 [lines]
  (->> lines
       (map ->machine)
       (map no-of-toggles-to-turn-on)
       (reduce +)))


(comment

  (->> sample
       (map ->machine)
       (map no-of-toggles-to-turn-on)
       (reduce +))

  (time (part1 sample))
  (time (part1 input))
  #_(time (part2 sample))
  #_(time (part2 input)))


