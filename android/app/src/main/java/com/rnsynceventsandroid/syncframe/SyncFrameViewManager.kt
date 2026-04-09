package com.rnsynceventsandroid.syncframe

import android.util.Log
import com.facebook.react.uimanager.ThemedReactContext
import com.facebook.react.uimanager.ViewGroupManager
import com.facebook.react.uimanager.annotations.ReactProp

class SyncFrameViewManager : ViewGroupManager<SyncFrameView>() {

    override fun getName(): String = REACT_CLASS

    override fun createViewInstance(context: ThemedReactContext): SyncFrameView =
        SyncFrameView(context)

    override fun getExportedCustomDirectEventTypeConstants(): MutableMap<String, Any> =
        mutableMapOf(
            SyncFrameEvent.EVENT_NAME to mapOf(
                "registrationName" to "onSyncFrame"
            )
        )

    @ReactProp(name = "isJSPaddingApplied")
    fun setIsJSPaddingApplied(view: SyncFrameView, isApplied: Boolean) {
        view.isJSPaddingApplied = isApplied
    }

    @ReactProp(name = "shouldFireEvent")
    fun setShouldFireEvent(view: SyncFrameView, fire: Boolean) {
        Log.d("tomaboro", "before setter $fire")
        if (fire) view.triggerEventManually()
        Log.d("tomaboro", "after setter $fire")
    }

    companion object {
        const val REACT_CLASS = "RNSyncFrameView"
    }
}
