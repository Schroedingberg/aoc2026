(ns day02
  (:require [aoc-utils.core :as aoc]
            [clojure.set :as set]
            [clojure.string :as str]))

(def path "roygbvroygbvroygbvroygbvroygbvroygbvroygbvroygbv")

(def examples {"obbvb" 16
               "roygbv" 11
               "vbgyor" 30
               "vvvvvv" 35})

(defn- waypoints->index
  "Turn a string of robot waypoints into a map from char to indices.

  The waypoints from the example give this:

      => {r [0 6 12 18 24 30 36 42],
          o [1 7 13 19 25 31 37 43],
          y [2 8 14 20 26 32 38 44],
          g [3 9 15 21 27 33 39 45],
          b [4 10 16 22 28 34 40 46],
          v [5 11 17 23 29 35 41 47]}

  UPDATE: Switched from vectors to lazy seqs, because I have to cycle them.

  "
  [robo-path]
  (update-vals
    (->> robo-path
         vec
         (map-indexed (fn [i v] [v i])) (group-by first))

    #(->> % (map second) cycle)))





(defn- program->stepmaps
  "Returns a sequence of state transitions ('stepmaps') of the robot's movement through a waypoint index.

  Each transition is a map, containing :from and :to as [waypoint position], which implicitly contains the
  step distance.

  Example:
  For obbvb, the transition from o to b looks like this:
         {:to [b 4],
          :from [o 1],
  }
  "
  [index program]
  (reductions (fn [{:keys [from to] :as state} next-letter]
                (let [next-position (first (get-in state [:index next-letter]))]
                  (-> state
                      (assoc :from to)
                      (assoc :to [next-letter next-position])
                      (update-in [:index next-letter] (partial drop 1))
                      (update :index (fn [m] (update-vals m (fn [s] (drop-while #(<= % next-position) s))))))))
              {:to [\r 0] :from [\r 0] :index (update index \r  (partial drop 1))} program))


(defn program->distance
  "Calculates the robot travel distance on path when executing the given program.

  Both program and path are expected to be strings."
  [waypoints program]
  (let [index (waypoints->index waypoints)]
    (->> program
         seq
         (program->stepmaps index)
         (map (fn [{:keys [from to]}] (- (second to) (second from))))
         (reduce +))))

;; Quick example repl-test:
(map (partial program->distance path) (->> examples keys  (map vec)))


;; => (16 11 30 35)
;; Good, that works.
;; Now the real data:

(comment
  (waypoints->index path)

  (def  data
    (aoc/read-input 2))


  ;; For whatever reason, this does not terminate after 15 inputs. I guess I am either holding laziness wrong or my approach is entirely off.
  (program->stepmaps (waypoints->index path) (take 15 data))


  (program->distance path (take 15 data))

  :owreifjweoij)
