additional setup:

- `enableFabricCommitBranching` FF overridden to `true`
- added log in ReactChoreographer

```
  private val frameCallback =
      Choreographer.FrameCallback { frameTimeNanos ->
        synchronized(callbackQueues) {
          Log.d("tomaboro", "frame")
...
```
