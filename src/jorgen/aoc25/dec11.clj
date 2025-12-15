(ns jorgen.aoc25.dec11
  (:require
    [clojure.string :as str]
    [jorgen.util :as util]))


(def sample (util/file->lines "dec11_sample.txt"))
#_(def sample2 (util/file->lines "dec11_sample2.txt"))
(def input (util/file->lines "dec11_input.txt"))


(defn ->rack [lines]
  (->> lines
       (map #(str/split % #" "))
       (map #((juxt first rest) %))
       (reduce (fn [acc [a b]]
                 (assoc acc (keyword (str/join (drop-last 1 a))) (map keyword b)))
               {})))


#_(defn add-to-known [path known]
    (let [end (last path)]
      (loop [device (first path)
             remaining (rest path)
             acc known]
        (if (= device end)
          acc
          (recur (first remaining) (rest remaining) (assoc acc device remaining))))))



(defn find-paths [start end rack]
  (loop [device start
         remaining []
         known {}
         path [start]
         paths []]
    (if (nil? device)
      paths
      (let [#_ (prn "-------------------------")
            exits (get rack device)
            exit (first exits)
            r (distinct (into remaining (rest exits)))
            p (conj path exit)
            #_ (prn "device" device "remaining" remaining)
            #_ (prn "exists" exits "exit" exit "p" p "r" r "known" known)]
        (cond
          #_#_(contains? known exit) (let [#_ (prn "known =-=-0-=-=-=-0-0-=-")
                                           next (first r)
                                           ps (into p (get known exit))
                                           #_ (prn "next" next "ps" ps)]
                                       (recur next r known p paths))
          (= exit end) (let [#_ (prn "     ¤¤¤¤¤¤¤¤¤¤¤¤¤¤¤¤¤¤¤¤")
                             next (first r)
                             ps (conj paths p)
                             #_#_kn (add-to-known p known)
                             #_ (prn "next" next "ps" ps "kn" kn)]
                         (recur next (rest r) known [next] ps))

          :else
          (recur exit r known p paths))))))


(defn part1 [lines]
  (->> (->rack lines)
       (find-paths :you :out)
       count))


(defn part2 [lines]
  (->> (->rack lines)
       (find-paths :svr :out)))
       ;count))


(comment
  (time (part1 sample))
  (time (part1 input))
  #_(time (part2 sample2))
  #_(time (part2 sample))
  #_(time (part2 input)))


