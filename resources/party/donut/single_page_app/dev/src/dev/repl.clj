(ns dev.repl
  (:require
   [clojure.tools.namespace.repl :as repl]
   [donut.system.repl :as dsr]
   [nextjournal.beholder :as beholder]))

(repl/disable-reload!)

(defonce persistent-state (atom {}))

(defn- source-file? [path]
  (re-find #"(\.cljc?|\.edn)$" (str path)))

(defn- restart*
  [path]
  (when (source-file? path)
    (try
      (dsr/restart)
      (catch Exception e
        (println "Exception reloading:")
        (println e)))))

(defn- restart [ns]
  (fn [{:keys [path]}]
    (binding [*ns* ns]
      (restart* path))))

(def watcher
  ;; under `npm run dev`, donut.bakery.dev owns the only watcher (it also
  ;; recompiles the cljs that uses the backend's routes); a REPL started any
  ;; other way restarts the system on file changes here
  (when-not (System/getProperty "donut.bakery.dev")
    (beholder/watch (restart *ns*) "src" "resources" "dev/src" "test")))

(comment
  (beholder/stop watcher))
