(ns day02
  (:require [aoc-utils.core :as aoc]
            [clojure.set :as set]
            [clojure.string :as str]))

(def examples {"obbvb" 16
               "roygbv" 11
               "vbgyor" 30
               "vvvvvv" 35})

(defn- colors->index [waypoints]
  (into {} (map-indexed (fn [k v] [v k]) waypoints)))

(def color->position (colors->index "roygbv"))

(defn distance [from to] (cond
                           (< from to)  (- to from)
                           (= from to) (+ to (- 6 from))
                           (> from to) (+ to (- 6 from))))

(defn- program->stepmaps
  "Returns a sequence of state transitions ('stepmaps') of the robot's movement through a waypoint index.

  Each transition is a map, containing :from and :to as [waypoint position], which implicitly contains the
  step distance.

  program must be seq of ints

  "
  [program]
  (reductions (fn [{:keys [to from] :as state} target]
                (-> state
                    (assoc :step (distance to target))
                    (assoc :from to)
                    (assoc :to target)))
              {:from 0 :to 0 :step 0} program))

(defn program->distance
  "Calculates the robot travel distance on path when executing the given program.

  Both program and path are expected to be strings."
  [program]
  (->> program
       seq
       (program->stepmaps)
       (map :step)
       (reduce +)))

;; Quick example repl-test:

(map program->distance (->> (update-keys examples #(map color->position %)) keys  (map vec)))

;; => (16 11 30 35)
;; Good, that works.
;; Now the real data:
(comment

  (def  data
    (aoc/read-input 2))

  (program->distance (map color->position data))
  ;; => 3485
  ;; Yaay

;; Day 2

;; Ok, so we have to reorder by distance to r.

  (let [program (map color->position "rybryb")
        distances    (map (partial distance 0) program)
        optimized-program (map first (sort-by (comp - second) (map vector program distances)))]
    (program->distance optimized-program))
  ;; => 32
  (let [program (map color->position "vrvbvg")
        distances    (map (partial distance 0) program)
        optimized-program (map first (sort-by (comp - second) (map vector program distances)))]
    (program->distance optimized-program))
  ;; => 33
  (let [program (map color->position data)
        distances    (map (partial distance 0) program)
        optimized-program (map first (sort-by (comp - second) (map vector program distances)))]
    (program->distance optimized-program))

  :owreifjweoij)
