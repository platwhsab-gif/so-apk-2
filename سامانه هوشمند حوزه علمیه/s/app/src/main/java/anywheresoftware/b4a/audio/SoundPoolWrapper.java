package anywheresoftware.b4a.audio;

import android.media.SoundPool;
import anywheresoftware.b4a.AbsObjectWrapper;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.streams.File;
import java.io.IOException;

@BA.ShortName("SoundPool")
/* loaded from: classes.dex */
public class SoundPoolWrapper extends AbsObjectWrapper<SoundPool> {
    public void Initialize(int MaxStreams) {
        setObject(new SoundPool(MaxStreams, 3, 0));
    }

    public int Load(String Dir, String File) throws IOException {
        if (Dir.equals(File.getDirAssets())) {
            if (File.virtualAssetsFolder != null) {
                return Load(File.virtualAssetsFolder, File.getUnpackedVirtualAssetFile(File));
            }
            return getObject().load(BA.applicationContext.getAssets().openFd(File.toLowerCase(BA.cul)), 1);
        }
        return getObject().load(File.Combine(Dir, File), 1);
    }

    public int Play(int LoadId, float LeftVolume, float RightVolume, int Priority, int Loop, float Rate) {
        return getObject().play(LoadId, LeftVolume, RightVolume, Priority, Loop, Rate);
    }

    public void Pause(int PlayId) {
        getObject().pause(PlayId);
    }

    public void Resume(int PlayId) {
        getObject().resume(PlayId);
    }

    public void Stop(int PlayId) {
        getObject().stop(PlayId);
    }

    public void SetVolume(int PlayId, float Left, float Right) {
        getObject().setVolume(PlayId, Left, Right);
    }

    public void Unload(int LoadId) {
        getObject().unload(LoadId);
    }

    public void SetRate(int PlayId, float Rate) {
        getObject().setRate(PlayId, Rate);
    }

    public void Release() {
        getObject().release();
    }
}
