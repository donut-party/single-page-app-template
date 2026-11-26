# {{artifact/id}}

This is a single-page app built with [Donut](https://donut.party)! 🍩

## dev

``` shell
npm install
npm run dev
```

`npm run dev` runs `clojure -M:dev:cljs:bakery`, which starts everything in
one JVM:

- the backend system, on [http://localhost:3010](http://localhost:3010)
- an nREPL server; its port is in `.nrepl-port`, so connect your editor to it
- shadow-cljs, watching the `:dev` build and serving the frontend on
  [http://localhost:3000](http://localhost:3000) (it proxies API requests
  to the backend)
- the other scripts listed under `:donut/scripts` `:default` in `deps.edn`
  (tailwind, to start with)

Saving a `.clj`, `.cljc` or `.edn` file restarts the backend system and then
recompiles the frontend once, so the frontend always has the backend's
current routes: the frontend reads them from the running backend at compile
time (`donut.bakery.inject/backend-routes`), and no route files are
generated. `.cljs` changes only recompile the frontend.

To run other scripts, pass their names or globs: `clojure -M:dev:cljs:bakery
'*:watch'`. To stop running one, tailwind included, delete it from
`:donut/scripts`.

From the nREPL, `(dev)` switches to the `dev` namespace, where `(restart)`
restarts the system by hand.

## test

``` shell
clojure -X:test
```

## release

``` shell
npm run release
```

This runs `clojure -X:cljs:release`, which compiles the `:app` shadow-cljs
build with the backend's routes baked in (it deletes `.shadow-cljs/` first
so a stale cache can't ship stale routes), then builds the minified CSS.
`clojure -T:build uber` builds the backend jar.

## License

FIXME choose a license

Copyright © {{now/year}} {{developer}}
