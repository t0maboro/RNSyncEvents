package com.rnsynceventsandroid.syncframe

import com.facebook.react.bridge.Arguments
import com.facebook.react.bridge.WritableMap
import com.facebook.react.uimanager.events.Event

class SyncFrameEvent(
    surfaceId: Int,
    viewTag: Int,
    private val value: Int,
) : Event<SyncFrameEvent>(surfaceId, viewTag) {

    override fun getEventName(): String = EVENT_NAME

    override fun experimental_isSynchronous(): Boolean = true

    companion object {
        const val EVENT_NAME = "topSyncFrame"
    }

    override fun getEventData(): WritableMap =
        Arguments.createMap().apply {
            putInt("value", value)
        }
}
