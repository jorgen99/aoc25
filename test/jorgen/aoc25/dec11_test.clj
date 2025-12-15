(ns jorgen.aoc25.dec11-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc25.dec11 :refer :all]))


(deftest testing-
  (testing "It should "
    (is (= 5 (part1 sample)))
    (is (= 539 (part1 input))))


  #_(testing "It should "
      (is (= 1 (part2 sample)))
      (is (= 1 (part2 input)))))
