(ns jorgen.aoc25.dec06-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc25.dec06 :refer :all]))


(def sample (util/file->lines "dec06_sample.txt"))
(def input (util/file->lines "dec06_input.txt"))

(def sample-column-vals [[1] [2 4] [3 5 6]
                         []
                         [3 6 9] [2 4 8] [8]
                         []
                         [3 2] [5 8 1] [1 7 5]
                         []
                         [6 2 3] [4 3 1] [4]])

(deftest testing-

  (testing "functions"
    (is (= 381
           (calculate [[1] [2 4] [3 5 6]] +)))

    ; deref to get the actual + - * /
    (is (= [+ - * /] (map deref (parse-ops "+ - * /"))))

    (is (=  sample-column-vals
            (column-values (drop-last 1 sample)))))

  (testing "It should "
    (is (= 4277556 (part1 sample)))
    (is (= 4412382293768 (part1 input))))

  (testing "It should "
    (is (= 3263827 (part2 sample)))
    (is (= 7858808482092 (part2 input)))))
