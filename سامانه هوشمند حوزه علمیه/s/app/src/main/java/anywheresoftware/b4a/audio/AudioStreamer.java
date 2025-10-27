package anywheresoftware.b4a.audio;

import android.media.AudioRecord;
import android.media.AudioTrack;
import anywheresoftware.b4a.BA;
import java.util.concurrent.ArrayBlockingQueue;

@BA.ShortName("AudioStreamer")
/* loaded from: classes.dex */
public class AudioStreamer {
    public static final int VOLUME_ALARM = 4;
    public static final int VOLUME_MUSIC = 3;
    public static final int VOLUME_NOTIFICATION = 5;
    public static final int VOLUME_RING = 2;
    public static final int VOLUME_SYSTEM = 1;
    public static final int VOLUME_VOICE_CALL = 0;
    AudioRecord audioRecord;
    private BA ba;
    private String eventName;
    private int playSize;
    private Thread playThread;
    private Player player;
    private Thread recThread;
    private byte[] recordBuffer;
    private Recorder recorder;
    private AudioTrack track;

    public void Initialize(BA ba, String EventName, int SampleRate, boolean Mono, int Encoding, int VolumeChannel) {
        Initialize2(ba, 1, EventName, SampleRate, Mono, Encoding, VolumeChannel);
    }

    public void Initialize2(BA ba, int AudioSource, String EventName, int SampleRate, boolean Mono, int Encoding, int VolumeChannel) {
        this.ba = ba;
        this.eventName = EventName.toLowerCase(BA.cul);
        int channelConfig = Mono ? 2 : 3;
        int audioFormat = Encoding == 8 ? 3 : 2;
        int bufferSize = AudioRecord.getMinBufferSize(SampleRate, channelConfig, audioFormat);
        this.recordBuffer = new byte[bufferSize];
        this.audioRecord = new AudioRecord(AudioSource, SampleRate, channelConfig, audioFormat, bufferSize);
        this.playSize = AudioTrack.getMinBufferSize(SampleRate, channelConfig, audioFormat);
        this.playSize = Math.max(this.playSize, bufferSize);
        this.track = new AudioTrack(VolumeChannel, SampleRate, channelConfig, audioFormat, this.playSize, 1);
    }

    public int getPlayerBufferSize() {
        return this.playSize;
    }

    public void StartRecording() throws IllegalStateException {
        StopRecording();
        this.recorder = new Recorder();
        this.recThread = new Thread(this.recorder);
        this.audioRecord.startRecording();
        this.recThread.setDaemon(true);
        this.recThread.start();
    }

    public void StopRecording() throws IllegalStateException {
        if (this.recorder != null) {
            this.recorder.working = false;
            this.recThread.interrupt();
            this.audioRecord.stop();
        }
        this.recorder = null;
    }

    public void StartPlaying() throws IllegalStateException {
        StopPlaying();
        this.player = new Player();
        this.track.play();
        this.playThread = new Thread(this.player);
        this.playThread.setDaemon(true);
        this.playThread.start();
    }

    public void StopPlaying() throws IllegalStateException {
        if (this.player != null) {
            this.player.working = false;
            if (Thread.currentThread() != this.playThread) {
                this.playThread.interrupt();
            }
            this.track.stop();
        }
        this.player = null;
    }

    public boolean Write(byte[] Data) throws InterruptedException {
        if (this.player != null) {
            return this.player.put(Data);
        }
        return false;
    }

    class Recorder implements Runnable {
        volatile boolean working = true;

        Recorder() {
        }

        @Override // java.lang.Runnable
        public void run() {
            while (this.working) {
                try {
                    int bufferRead = AudioStreamer.this.audioRecord.read(AudioStreamer.this.recordBuffer, 0, AudioStreamer.this.recordBuffer.length);
                    if (this.working) {
                        byte[] data = new byte[bufferRead];
                        System.arraycopy(AudioStreamer.this.recordBuffer, 0, data, 0, bufferRead);
                        AudioStreamer.this.ba.raiseEventFromDifferentThread(null, null, 0, String.valueOf(AudioStreamer.this.eventName) + "_recordbuffer", false, new Object[]{data});
                    } else {
                        return;
                    }
                } catch (Exception e) {
                    e.printStackTrace();
                    AudioStreamer.this.ba.setLastException(e);
                    AudioStreamer.this.ba.raiseEventFromDifferentThread(null, null, 0, String.valueOf(AudioStreamer.this.eventName) + "_error", false, null);
                    return;
                }
            }
        }
    }

    class Player implements Runnable {
        volatile boolean working = true;
        private final byte[] STOP = new byte[0];
        private final ArrayBlockingQueue<byte[]> queue = new ArrayBlockingQueue<>(10000);

        Player() {
        }

        @Override // java.lang.Runnable
        public void run() throws IllegalStateException {
            byte[] data;
            while (this.working) {
                try {
                    data = this.queue.take();
                } catch (InterruptedException e) {
                    this.working = false;
                }
                if (data != this.STOP) {
                    AudioStreamer.this.track.write(data, 0, data.length);
                } else {
                    AudioStreamer.this.StopPlaying();
                    AudioStreamer.this.ba.raiseEventFromDifferentThread(null, null, 0, String.valueOf(AudioStreamer.this.eventName) + "_playbackcomplete", false, new Object[0]);
                    return;
                }
            }
        }

        public boolean put(byte[] data) throws InterruptedException {
            return data == null ? this.queue.offer(this.STOP) : this.queue.offer(data);
        }
    }
}
