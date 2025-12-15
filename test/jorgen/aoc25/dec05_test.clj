(ns jorgen.aoc25.dec05-test
  (:require
    [clojure.test :refer :all]
    [jorgen.util :as util]
    [jorgen.aoc25.dec05 :refer :all]))


(deftest testing-

  (testing "merge ranges"
    "S--E       < S E s e
          s-e   [[S E] [s e]]"
    (is (= [[3 5] [10 14]]
           (merge-ranges [3 5] [10 14])))
    (is (= [[62673226279069 66748530415611] [74637899483721 74637899483721]]
           (merge-ranges [62673226279069 66748530415611]
                         [74637899483721 74637899483721])))

    "  S-----E    <= S s e E
         s-e      [S E]

        S-E
        s-e

       S-----E
       s---e

       S-----E
         s---e
    "
    (is (= [10 18]
           (merge-ranges [10 18] [12 16])))
    (is (= [10 18]
           (merge-ranges [10 18] [10 18])))
    (is (= [10 18]
           (merge-ranges [10 18] [10 14])))
    (is (= [10 18]
           (merge-ranges [10 18] [12 18])))
    (is (= [10 18]
           (merge-ranges [10 18] [18 18])))
    (is (= [10 18]
           (merge-ranges [10 10] [10 18])))
    "  S---E      <= S s and < E e
        s---e    [S e]

       S---E
       s-----e

       S-----E
             s---e
    "
    (is (= [10 18]
           (merge-ranges [10 14] [12 18])))
    (is (= [10 10]
           (merge-ranges [10 10] [10 10])))
    (is (= [40423340293763 41047522349447]
           (merge-ranges [40423340293763 40597746185338]
                         [40597746185338 41047522349447]))))

  (testing "order-ranges"
    (is (= [[1 2] [3 5] [10 14]]
           (range-into-acc [[1 2] [3 5]] [[3 5] [10 14]])))
    (is (= [[3 5] [10 18]]
           (range-into-acc [[3 5] [10 14]] [10 18])))

    (is (= [[1 2]
            [62673226279069 66748530415611]
            [74637899483721 74637899483721]]
           (range-into-acc [[1 2] [62673226279069 66748530415611]]
                           [[62673226279069 66748530415611]
                            [74637899483721 74637899483721]]))))


  (testing "It should count fresh ingredients"
    (is (= 3 (part1 (util/file->lines "dec05_sample.txt"))))
    (is (= 888 (part1 (util/file->lines "dec05_input.txt")))))


  #_(testing "It should count ALL fresh ingredients"
      (is (= 14 (part2 (util/file->lines "dec05_sample.txt"))))
      (is (= 1 (part2 (util/file->lines "dec05_input.txt"))))))
