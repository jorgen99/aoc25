(ns jorgen.aoc25.dec07-test
  (:require
    [clojure.test :refer :all]
    [jorgen.aoc25.dec07 :refer :all]))


(deftest testing-

  (testing "It should test the functions"
    (is (= 16 (count sample))))

  #_(testing "It should test the sample"
      (is (= 21 (part1 sample)))
      (is (= 1 (part1 input))))


  #_(testing "It should "
      (is (= 1 (part2 sample)))
      (is (= 1 (part2 input)))))
