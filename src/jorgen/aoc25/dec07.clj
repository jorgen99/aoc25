(ns jorgen.aoc25.dec07
  (:require
    [clojure.pprint :as pp]
    [clojure.string :as str]
    [jorgen.util :as u]))


(def sample (u/file->lines "dec07_sample.txt"))
(def small (u/file->lines "dec07_small.txt"))
(def input (u/file->lines "dec07_input.txt"))


(let [g (u/parse-grid-of-chars sample)
      start [(u/index-of "S" (first g)) 0]]
   (loop [pos (u/take-step start :s)
          grid g
          queue []
          seen #{}
          paths 0]
     (if (nil? pos)
       {:seen (count (sort-by #(last %) seen))
        :paths paths}
       (let [_ (printf "--------------------------------\n")
             _ (u/print-grid :idxs grid)
             val (u/value-in-grid grid pos)]
         (cond
           (or (= "." val)
               (= "@" val)) (let [_ (printf "+++ put beam\n")]
                              (recur (u/take-step pos :s)
                                     (u/inc-value-in-grid grid pos)
                                     queue
                                     seen
                                     paths))
           (= "^" val) (let [_ (printf "+++ split \n")
                             west (u/take-step pos :w)
                             g (u/inc-value-in-grid grid west)
                             east (u/take-step pos :e)
                             gg (u/inc-value-in-grid g east)
                             se (u/take-step pos :se)
                             ggg (u/set-value-in-grid gg se "@")]
                         (recur (u/take-step pos :sw)
                                ggg
                                (conj queue se)
                                (conj seen pos)
                                (inc paths)))
           :else
           (let [_ (printf "+++ up\n")]
             (recur (first queue)
                    grid
                    (rest queue)
                    seen
                    (inc paths))))))))


(defn part1 [lines]
  (let [grid (u/parse-grid-of-chars lines)
        start [(u/index-of "S" (first grid)) 0]]

    (loop [pos (u/take-step start :s)
           grid' grid
           queue []
           seen #{}
           hops 0]
      (if (nil? pos)
        {:seen (count (sort-by #(last %) seen))
         :hops hops}
        (let [val (u/value-in-grid grid' pos)]
          (cond
            (or (= "." val)
                (= "@" val)) (recur (u/take-step pos :s)
                                    (u/set-value-in-grid grid' pos "|")
                                    queue
                                    seen
                                    (inc hops))
            (and (= "^" val)
                 (not (contains? seen pos))) (let [#_ (prn "(contains? seen pos)" (contains? seen pos))
                                                   west (u/take-step pos :w)
                                                   ve (u/value-in-grid grid' west)
                                                   g (u/set-value-in-grid grid' west "|")
                                                   east (u/take-step pos :e)
                                                   gg (u/set-value-in-grid g east "|")
                                                   se (u/take-step pos :se)
                                                   ggg (u/set-value-in-grid gg se "@")]
                                               (recur (u/take-step pos :sw)
                                                      ggg
                                                      (conj queue se)
                                                      (conj seen pos)
                                                      (inc hops)))
            (and (= "^" val)
                 (contains? seen pos)) (recur (u/take-step pos :se)
                                              grid'
                                              queue
                                              seen
                                              (inc hops))
            :else
            (recur (first queue)
                   grid'
                   (rest queue)
                   seen
                   (inc hops))))))))

(-> (u/parse-grid-of-chars small)
    (u/inc-value-in-grid [0 4]))

(comment
  (->> input
       (map (partial u/indicies-of-char \^))
       (remove empty?)
       (map count)
       (reduce +))

  (time (part1 sample))
  (time (part1 input))
  #_(time (part2 sample))
  #_(time (part2 input)))


