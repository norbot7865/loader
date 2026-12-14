(ns fix.native.untouched
  "Loader fixture: only ever located, never loaded.")
(throw (ex-info "fix.native.untouched must not be evaluated" {}))
