package anywheresoftware.b4a.audio;

import android.media.MediaPlayer;
import android.widget.MediaController;
import android.widget.VideoView;
import anywheresoftware.b4a.BA;
import anywheresoftware.b4a.objects.ViewWrapper;
import anywheresoftware.b4a.objects.streams.File;

@BA.ActivityObject
@BA.ShortName("VideoView")
/* loaded from: classes.dex */
public class VideoViewWrapper extends ViewWrapper<VideoView> {
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    public void Initialize(BA ba, String EventName) {
        super.Initialize(ba, EventName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper
    @BA.Hide
    public void innerInitialize(final BA ba, final String eventName, boolean keepOldObject) {
        if (!keepOldObject) {
            setObject(new VideoView(ba.context));
        }
        super.innerInitialize(ba, eventName, true);
        setMediaControllerEnabled(true);
        ((VideoView) getObject()).setOnCompletionListener(new MediaPlayer.OnCompletionListener() { // from class: anywheresoftware.b4a.audio.VideoViewWrapper.1
            @Override // android.media.MediaPlayer.OnCompletionListener
            public void onCompletion(MediaPlayer mp) {
                ba.raiseEvent(VideoViewWrapper.this.getObject(), String.valueOf(eventName) + "_complete", new Object[0]);
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LoadVideo(String Dir, String FileName) {
        if (Dir.equals(File.getDirAssets())) {
            throw new RuntimeException("Cannot load video from assets folder.");
        }
        if (Dir.equals(File.ContentDir)) {
            ((VideoView) getObject()).setVideoPath(FileName);
        } else if (Dir.equals("http")) {
            ((VideoView) getObject()).setVideoPath(FileName);
        } else {
            ((VideoView) getObject()).setVideoPath(new java.io.File(Dir, FileName).toString());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Play() {
        ((VideoView) getObject()).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Pause() {
        ((VideoView) getObject()).pause();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void Stop() {
        ((VideoView) getObject()).stopPlayback();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public boolean IsPlaying() {
        return ((VideoView) getObject()).isPlaying();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getPosition() {
        return ((VideoView) getObject()).getCurrentPosition();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setPosition(int v) {
        ((VideoView) getObject()).seekTo(v);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int getDuration() {
        return ((VideoView) getObject()).getDuration();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void setMediaControllerEnabled(boolean v) {
        ((VideoView) getObject()).setMediaController(v ? new MediaController(this.ba.context) : null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // anywheresoftware.b4a.objects.ViewWrapper, anywheresoftware.b4a.AbsObjectWrapper
    public String toString() {
        if (getObjectOrNull() == 0) {
            return super.toString();
        }
        if (!((VideoView) getObject()).isPlaying()) {
            return "Not playing";
        }
        return "Playing, Position=" + getPosition() + ", Duration=" + getDuration();
    }
}
