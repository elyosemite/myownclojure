(ns hello
  (:require [myfunction :as mf]))

(defn -main []
  (println "Hello, World!")
  (mf/my-function))

(-main)
