(ns day01
  (:require [aoc-utils.core :as aoc]
            [clojure.set :as set]))

(defn parse-data [input]
  (aoc/integers input))

(def example "57
57
55
57
76
78
57
45
43
78
43
76
43
78
57
45
57
76
43
43
76
")

(def example-data example)

(def data  (aoc/read-input 1))

;; This was my first attempt, i.e. the one where I just confidently started hacking.
;; It works on the example data, but not on my real data.
;; It is obvious that I got a bit hung up on the question:
;; "If there's multiple IDs for a frequency, which ID do I use?"
;; The solution that I took from Brandon (look at the bottom of the file for reference) is way simpler, and gives the correct answer.
(defn -main [input] (->> (frequencies (parse-data input))
                         (reduce-kv (fn [m k v] (update m v (fnil conj #{}) k)) (sorted-map-by >))
                         (take 3)
                         vals
                         (map (partial apply max))
                         (reduce *)))

(-main example-data)
;; => 186276
(-main data)
;; => 604108155

;; "Cheating" by looking at somebody else's solution gave me three things:
;; - Certainty that I have not missed any information from the problem description
;; - The realization that my solution was not fully off - in fact I just took a wrong turn at some point
;; - Humility

;; Let's discuss said wrong turn:
;; Evaluating this part of my solution gives us three sets:
(->> (frequencies (parse-data data))
     (reduce-kv (fn [m k v] (update m v (fnil conj #{}) k)) (sorted-map-by >))
     (take 3)
     vals)
;; => (#{815}
;;     #{751 481}
;;     #{950
;        ....
;;       922})

;; My mistake: I somehow got attached to the idea that I have to take one number from each of three sets.
;; Don't ask me why, maybe I was just tired, distracted or hungry.
;; But the puzzle clearly asks for three numbers, and using a reference solution I could convince myself, that the answer is in the result of this form.
;; This is where the complexity of my initial approach comes back to bite me a bit, because to extract those out of the sequence of sets, I have to do something like this:
(let [results [#{815}
               #{751 481} #{950}]]
  (loop [answer #{}
         [h & t] results]
    (if (= (count answer) 3)
      answer
      (recur (set/union answer h) t)
      )))
;; => #{815 751 481}
(reduce * #{815 751 481})

;; Not pretty, and kind of redundant. Correct though, and I have learned quite a bit on the way :)
;; I'd say resisting the urge to cheat when my solution didn't work was totally worth it - maybe this will already help me tomorrow.




;; For Reference:
;; Brandon Correa's solution
(defn- top-three-ids [f digits]
  (->> (frequencies digits)
       (sort-by f)
       (take 3)
;       (map first)
       ))
(reduce * (top-three-ids (comp - second) (parse-data example-data)))
(reduce * (top-three-ids second (parse-data example-data)))

;; Part 1
(reduce * (top-three-ids (comp - second) (parse-data data)))
(top-three-ids (comp - second) (parse-data data))
;; => ([815 7] [751 6] [481 6])

;; Part 2
(reduce * (top-three-ids second (parse-data data)))
