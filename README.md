# loader

Portable Loader abstraction for babashka, the JVM, Jolt and ClojureNative
(jank): find, resolve, load and unload namespaces, vars, classes and
resources through one contract.

Design and implementation notes: [src/kmet/loader/loader.md](src/kmet/loader/loader.md).

## Tests

    bb test
    jolt -A:test test

The `:test` alias supplies the SCI backend on Jolt; the library itself
declares no SCI dependency (loader.md §6.5).

On ClojureNative, run the core conformance suite (`test_core.cljc`) from
this checkout:

    jank --module-path src:test run test/native_core.jank

ClojureNative support covers the core, combinators and in-memory backend
(loader.md §6.6). There is no SCI or native code backend yet.

## License

Copyright © 2026 — present Marko Kocic <marko@euptera.com>

Licensed under the Eclipse Public License 2.0 ([EPL-2.0](LICENSE)).
