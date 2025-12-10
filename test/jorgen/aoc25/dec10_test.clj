(ns jorgen.aoc25.dec10-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc25.dec10 :refer :all]))

(def line "[...#.] (0,2,3,4) (2,3) (0,4) (0,1,2) (1,2,3,4) {7,5,12,7,2}")


(deftest testing-

  (testing "It should test functions"
    (is (= [false false true false] (->lights "..#.")))

    (is (= [[3] [1 3] [2] [2 3] [0 2] [0 1]]
           (->buttons " (3) (1,3) (2) (2,3) (0,2) (0,1) ")))

    (is (= [false false false false false]
           (:lights (->machine line))))

    (is (= [false false false true false]
           (:target (->machine line))))

    (is (= [[0 2 3 4] [2 3] [0 4] [0 1 2] [1 2 3 4]]
           (:buttons (->machine line))))

    (is (= [["a"] ["b"] ["c"]]
           (combos ["a" "b" "c"] 1)))

    (is (= [["a" "b"]
            ["a" "c"]
            ["b" "a"]
            ["b" "c"]
            ["c" "a"]
            ["c" "b"]]
           (combos ["a" "b" "c"] 2)))

    (testing "turning on lights"
      (is (= false
             (machine-on? [[3]] (->lights ".##."))))
      (is (= true
             (machine-on? [[3]] (->lights "...#"))))
      (is (= true
             (machine-on? [[0 2] [0 1]] (->lights ".##."))))
      (is (= true
             (machine-on? [[1 3] [2 3]] (->lights ".##."))))

      (is (= 2 (no-of-toggles-to-turn-on (->machine (first sample)))))
      (is (= 3 (no-of-toggles-to-turn-on (->machine (second sample)))))))

  (testing "It should run parts"
    (testing "Part 1"
      (is (= 7 (part1 sample)))
      #_(is (= 524 (part1 input))))

    #_(testing "Part 2"
        (is (= 1 (part2 sample)))
        (is (= 1 (part2 input))))))
