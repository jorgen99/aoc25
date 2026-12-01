(ns jorgen.aoc25.dec09
  (:require
    [clojure.math.combinatorics :as comb]
    [jorgen.util :as util]))


(def sample (util/file->lines "dec09_sample.txt"))
(def input (util/file->lines "dec09_input.txt"))


(defn area [[[x1 y1] [x2 y2]]]
  (* (+ 1 (abs (- x1 x2)))
     (+ 1 (abs (- y1 y2)))))


(defn pad-max [coords axis]
  (case axis
    :x (+ 2 (apply max (map first coords)))
    :y (+ 2 (apply max (map second coords)))))


(defn part1 [lines]
  (let [red-coords (map util/parse-longs lines)
        coord-pairs (comb/combinations red-coords 2)]
    (apply max (map area coord-pairs))))


(comment

  (let [lines input
        red-coords (map util/parse-longs lines)
        width (pad-max red-coords :x)
        height (pad-max red-coords :y)
        _ (prn "red-coords" red-coords)
        coord-pairs (comb/combinations red-coords 2)]
    (apply max (map area coord-pairs)))

  (time (part1 sample))
  (time (part1 input))
  #_(time (part2 sample))
  #_(time (part2 input)))


