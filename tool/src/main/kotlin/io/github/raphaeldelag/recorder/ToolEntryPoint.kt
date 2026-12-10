package io.github.raphaeldelag.recorder

import com.thelightphone.sdk.EntryPoint
import com.thelightphone.sdk.LightEntryPoint
import com.thelightphone.sdk.shared.LightServerData
import com.thelightphone.toolmanager.ClientLeafNode
import com.thelightphone.toolmanager.ClientToolManifest
import com.thelightphone.toolmanager.FileBrowserSpec
import kotlinx.coroutines.flow.StateFlow

@EntryPoint
object ToolEntryPoint : LightEntryPoint {
    override suspend fun onToolCreate(serverData: StateFlow<LightServerData?>) {
        // Nothing to initialise: the recorder keeps everything in files + DataStore.
    }

    override suspend fun onPushNotification(data: ByteArray) {
        // This tool does not use push.
    }

    // Exposes files/shared/recordings (RecordingRepository.recordingsDir) to the
    // Tool Manager over USB. canBeBackedUp stays false on purpose: recordings can be
    // interviews and must never go to the user's cloud backup.
    override fun getToolManagerManifest(): ClientToolManifest = ClientToolManifest(
        title = "Recorder",
        roots = listOf(
            ClientLeafNode(
                FileBrowserSpec(
                    label = "Recordings",
                    path = "recordings",
                    headerText = "Voice memos with their .json and .txt sidecars. Download to encrypted storage.",
                ),
                canBeBackedUp = false,
            ),
        ),
    )
}
