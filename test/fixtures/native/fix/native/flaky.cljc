(ns fix.native.flaky
  "Loader fixture: fails while kmet.loader.test-native-loader/flaky-open? holds false.")

(def before-failure :defined)
(when-not @(deref (resolve 'kmet.loader.test-native-loader/flaky-open?))
  (throw (ex-info "flaky fixture refused to load" {:fixture :flaky})))
(def ready :yes)
