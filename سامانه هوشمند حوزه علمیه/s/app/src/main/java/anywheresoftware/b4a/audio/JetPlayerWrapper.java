package anywheresoftware.b4a.audio;

import android.media.JetPlayer;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;

@BA.Version(1.62f)
@BA.ShortName("JetPlayer")
/* loaded from: classes.dex */
public class JetPlayerWrapper extends AbsObjectWrapper<JetPlayer> {
    public void Initialize(final BA ba, String EventName) {
        JetPlayer jp = JetPlayer.getJetPlayer();
        setObject(jp);
        jp.clearQueue();
        final String e = EventName.toLowerCase(BA.cul);
        jp.setEventListener(new JetPlayer.OnJetEventListener() { // from class: anywheresoftware.b4a.audio.JetPlayerWrapper.1
            @Override // android.media.JetPlayer.OnJetEventListener
            public void onJetEvent(JetPlayer player, short segment, byte track, byte channel, byte controller, byte value) {
            }

            @Override // android.media.JetPlayer.OnJetEventListener
            public void onJetNumQueuedSegmentUpdate(JetPlayer player, int nbSegments) {
                ba.raiseEvent(JetPlayerWrapper.this.getObject(), String.valueOf(e) + "_queuedsegmentscountchanged", Integer.valueOf(nbSegments));
            }

            @Override // android.media.JetPlayer.OnJetEventListener
            public void onJetPauseUpdate(JetPlayer player, int paused) {
            }

            @Override // android.media.JetPlayer.OnJetEventListener
            public void onJetUserIdUpdate(JetPlayer player, int userId, int repeatCount) {
                ba.raiseEvent(JetPlayerWrapper.this.getObject(), String.valueOf(e) + "_currentuseridchanged", Integer.valueOf(userId), Integer.valueOf(repeatCount));
            }
        });
    }

    public void LoadFile(String Dir, String File) throws IOException {
        boolean result;
        if (Dir.equals(File.getDirAssets())) {
            if (File.virtualAssetsFolder != null) {
                LoadFile(File.virtualAssetsFolder, File.getUnpackedVirtualAssetFile(File));
                return;
            }
            result = getObject().loadJetFile(BA.applicationContext.getAssets().openFd(File.toLowerCase(BA.cul)));
        } else {
            result = getObject().loadJetFile(File.Combine(Dir, File));
        }
        if (!result) {
            throw new IOException("Error loading Jet file.");
        }
    }

    public void CloseFile() {
        if (IsInitialized()) {
            getObject().closeJetFile();
        }
    }

    public void ClearQueue() {
        getObject().clearQueue();
    }

    public void QueueSegment(int SegmentNum, int LibNum, int RepeatCount, int Transpose, boolean[] MuteArray, byte UserId) {
        if (!getObject().queueJetSegmentMuteArray(SegmentNum, LibNum, RepeatCount, Transpose, MuteArray, UserId)) {
            throw new RuntimeException("Error queuing segment.");
        }
    }

    public void SetMute(boolean[] MuteArray, boolean Sync) {
        if (!getObject().setMuteArray(MuteArray, Sync)) {
            throw new RuntimeException("Error setting mute state.");
        }
    }

    public void SetTrackMute(int Track, boolean Mute, boolean Sync) {
        if (!getObject().setMuteFlag(Track, Mute, Sync)) {
            throw new RuntimeException("Error setting mute state.");
        }
    }

    public void Play() {
        if (!getObject().play()) {
            throw new RuntimeException("Error playing file.");
        }
    }

    public void Pause() {
        if (!getObject().pause()) {
            throw new RuntimeException("Error pausing.");
        }
    }

    public int getMaxTracks() {
        getObject();
        return JetPlayer.getMaxTracks();
    }

    public void Release() {
        getObject().release();
    }
}
