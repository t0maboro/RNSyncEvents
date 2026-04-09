package com.rnsynceventsandroid.syncframe

import android.content.Context
import android.graphics.Canvas
import android.util.Log
import android.view.View
import com.facebook.react.bridge.ReactContext
import com.facebook.react.uimanager.UIManagerHelper
import com.facebook.react.views.view.ReactViewGroup

class SyncFrameView(context: Context) : ReactViewGroup(context) {

    private var hasDispatchedEvent = false
    private val nativeCalculatedPadding = 60

    var isJSPaddingApplied: Boolean = false

    // Set to true while dispatchEvent() is executing.
    // If onLayout is entered while this is true, Yoga re-ran synchronously.
    private var isDispatching = false

    override fun onLayout(changed: Boolean, left: Int, top: Int, right: Int, bottom: Int) {
        if (isDispatching) {
            Log.d("tomaboro", "onLayout DURING dispatch → layout is synchronous ✓")
        } else {
            Log.d("tomaboro", "onLayout outside dispatch")
        }
        super.onLayout(changed, left, top, right, bottom)
//        if (!isJSPaddingApplied) {
//            applyNativeOffset(nativeCalculatedPadding)
//        }
//        if (!hasDispatchedEvent) {
//            hasDispatchedEvent = true
//            Log.d("tomaboro", "$this onLayout → dispatching native padding: $nativeCalculatedPadding")
//            dispatchSyncFrameEvent(value = nativeCalculatedPadding)
//        }
    }
//
//    private fun applyNativeOffset(offsetValue: Int) {
//        // Because Yoga rigidly dictates child coordinates, standard setPadding()
//        // doesn't reliably push React children down. We must manually offset them.
//        for (i in 0 until childCount) {
//            val child: View = getChildAt(i)
//            // physically shifts the view down by 'offsetValue' pixels
//            child.offsetTopAndBottom(offsetValue)
//        }
//    }

    override fun onDraw(canvas: Canvas) {
        super.onDraw(canvas)
    }

    fun triggerEventManually() {
        val reactContext = context as? ReactContext ?: run {
            Log.e("tomaboro", "triggerEventManually: no ReactContext")
            return
        }
        val surfaceId = UIManagerHelper.getSurfaceId(this)
        val eventDispatcher = UIManagerHelper.getEventDispatcherForReactTag(reactContext, id) ?: run {
            Log.e("tomaboro", "triggerEventManually: EventDispatcher null (id=$id) — view not yet registered?")
            return
        }
        val beforeNs = System.nanoTime()
        Log.d("tomaboro", "BEFORE dispatch — t=${beforeNs}ns isJSPaddingApplied=$isJSPaddingApplied")
        isDispatching = true
        eventDispatcher.dispatchEvent(SyncFrameEvent(surfaceId, id, nativeCalculatedPadding))
        isDispatching = false
        val afterNs = System.nanoTime()
        Log.d("tomaboro", "AFTER  dispatch — t=${afterNs}ns isJSPaddingApplied=$isJSPaddingApplied  dispatchTook=${afterNs - beforeNs}ns")
    }

    private fun dispatchSyncFrameEvent(value: Int) {
        val reactContext = context as? ReactContext ?: return
        val surfaceId = UIManagerHelper.getSurfaceId(this)
        val eventDispatcher = UIManagerHelper.getEventDispatcherForReactTag(reactContext, id) ?: return

        eventDispatcher.dispatchEvent(SyncFrameEvent(surfaceId, id, value))
    }
}