^:kindly/hide-code
(ns day01
  {:title "TODO"
   :url "https://adventofcode.com/2026/day/1"
   :extras ""
   :highlights ""
   :remark ""}
  (:require [aoc-utils.core :as aoc]))




;; # Day 1: TODO
;;
;; Intro text.


(def example "")




;; ## Input parsing


(defn parse-data [input]
  input)

(def example-data (parse-data example))
(def data (parse-data (aoc/read-input 1)))
example-data



;; ## Part 1

(defn part-1 [data]
  data)


(part-1 example-data)
(part-1 data)




;; ## Part 2

(defn part-2 [data]
  data)


(part-2 example-data)
(part-2 data)




;; ## Conclusion
;;
;; Nice task.
;;
;; Today's highlights:
;; - `foo`: bar



^:kindly/hide-code
(defn -main [input]
  (let [data (parse-data input)]
    [(part-1 data)
     (part-2 data)]))
