(ns jorgen.aoc25.dec08
  (:require
    [clojure.string :as str]
    [clojure.pprint :refer [pprint]]
    [clojure.math.combinatorics :as combo]
    [clojure.math :as math]
    [jorgen.util :as u]))


(def sample (u/file->lines "dec08_sample.txt"))
(def input (u/file->lines "dec08_input.txt"))
#_(def box-positions (set (->> sample
                               (mapv u/parse-longs)
                               (map hash-set))))
(def box-positions (->> sample
                        (mapv u/parse-longs)))



(defn distance [box1 box2]
  (->> (u/zip box1 box2)
       (map (fn [[a b]] (math/pow (- a b) 2)))
       (apply +)
       (math/sqrt)))


(defn idx-of-box-in-circuit
  "Returns the index of the circuit that box belongs to, nil otherwise"
  [box circuit]
  (->> circuit
       (map #(some (partial = box) %))
       (u/index-of true)))


(defn connect-one [circuits new-box box-in-circuit]
  (u/update-value-in-grid circuits
                          [(idx-of-box-in-circuit box-in-circuit circuits)]
                          #(conj % new-box)))

(u/find-first-index #(contains? % [162, 817, 812]) box-positions)
(filter #(= % [162, 817, 812]) box-positions)


(let [col [[[162 817 812] [262 817 812]]
           [[222 333 555] [1 2 3]]
           [[984 423 807]]]]
  (u/find-first #(some #{[1 2 3]} %) col))



;(defn connect [circuits [box1 box2]])
#_(let [circuits box-positions
        box1 [162, 817, 812]
        box2 [425, 690, 689]
        _ (pprint circuits)
        idx-box1 (u/find-first #(some box1 %) circuits)
        idx-box2 (u/find-first #(some box2 %) circuits)
        _ (prn "(in? box1 circuits)" idx-box1)
        _ (prn "(in? box2 circuits)" idx-box2)]
    (cond
      (and idx-box1 idx-box2) circuits
      #_#_(and idx-box1 idx-box2) (let [_ (prn "+++")
                                        ds' (connect-one circuits box1 box2)]
                                    (connect-one circuits box2 box1))
      idx-box1 (connect-one circuits box2 box1)
      idx-box2 (connect-one circuits box1 box2)
      :else (-> circuits
                (conj (into box1 box2)))))



#_(let [lines sample
        box-positions (->> lines
                           (mapv u/parse-longs))
        combos' (combo/combinations box-positions 2)

        closest (fn [combos]
                  (->>
                    (reduce (fn [acc [box1 box2]]
                              (conj acc [box1 box2 (distance box1 box2)]))
                            []
                            combos)
                    #_(reduce (fn [acc [b1 b2 dist]]
                                (let [min-distance (nth acc 2)
                                      #_(prn "acc" acc "b1" b1 "b2" b2 "min-distance" min-distance)]
                                  (if (> dist min-distance)
                                    acc
                                    [b1 b2 dist]))))))
        distances (take 10 (sort-by last (closest combos')))
        _ (pprint distances)
        sorted-boxes (map #(drop-last 1 %) distances)
        _ (pprint sorted-boxes)]

    (->> (reduce (fn [acc boxes]
                   (let [_ (prn "---------------------------")
                         _ (printf "box1 %-14s box2 %-14s\n" (first boxes) (second boxes))
                         _ (pprint acc)]
                     (connect acc boxes)))
                 []
                 box-positions)
         (sort-by count)
         reverse))
;(take 3)))



(defn part1 [lines]
  1)


(comment

  (let [ds [[[162 817 812]]
            [[906 360 560] [805 96 715] [425 690 689]]
            [[431 825 988] [425 690 689]]
            [906 360 560] [805 96 715] [425 690 689] [906 360 560] [805 96 715] [425 690 689]
            [906 360 560] [805 96 715] [425 690 689] [906 360 560] [805 96 715] [425 690 689]]
        #_(u/update-value-in-grid ds [0] #(conj % [805 96 715]))]
    (reverse (sort-by count ds)))

  (update-in [[[162 817 812] [425 690 689]]
              [[906 360 560] [805 96 715]]
              [[431 825 988] [425 690 689]]]
             [1] #(conj % [1 2 3]))

  (and [1 2 3] nil)
  (pprint (connect
            [[[162 817 812] [425 690 689]]
             [[906 360 560] [805 96 715]]
             [[431 825 988] [425 690 689]]]
            [[906 360 560] [123 345 567]]))


  (distance [162 817 812] [431 825 988])
  (distance [162 817 812] [425 690 689])



  (time (part1 sample))
  #_(time (part1 input))
  #_(time (part2 sample))
  #_(time (part2 input)))


