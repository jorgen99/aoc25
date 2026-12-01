(ns jorgen.aoc25.dec08-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc25.dec08 :refer :all]))


(deftest testing-
  (testing "functions"
    (is (= 5.0 (distance [0 0 0] [0 3 4])))
    (is (= 5.0 (distance [0 3 4] [0 0 0])))))

  ;(testing "It should "
  ; (is (= 1 (part1 (util/file->lines "dec08_sample.txt"))))
  ; (is (= 1 (part1 (util/file->lines "dec08_input.txt"))))))


  ;(testing "It should "
  ;  (is (= 1 (part2 (util/file->lines "dec08_sample.txt"))))
  ;  (is (= 1 (part2 (util/file->lines "dec08_input.txt"))))))
