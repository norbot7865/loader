(ns fix.native.greeter
  "Loader fixture: counts its evaluations and requires a sibling."
  (:require [fix.native.helper :as helper]))

(defonce evaluations (atom 0))
(swap! evaluations inc)

(defn greet [who] (str (helper/salutation) ", " who))
