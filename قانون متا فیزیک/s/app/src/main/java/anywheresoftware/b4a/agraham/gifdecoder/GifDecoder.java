package anywheresoftware.b4a.agraham.gifdecoder;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.support.v4.app.FragmentTransaction;
import anywheresoftware.b4a.BA;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.util.ArrayList;

@BA.ActivityObject
@BA.ShortName("GifDecoder")
/* loaded from: classes.dex */
public class GifDecoder {
    protected static final int MaxStackSize = 4096;
    protected static final int STATUS_FORMAT_ERROR = 1;
    protected static final int STATUS_OK = 0;
    protected static final int STATUS_OPEN_ERROR = 2;
    private static final double version = 1.0d;
    protected int[] act;
    protected int bgColor;
    protected int bgIndex;
    protected Bitmap bitmap;
    protected int[] dest;
    protected int frameCount;
    protected ArrayList frames;
    protected int[] gct;
    protected boolean gctFlag;
    protected int gctSize;
    protected int height;
    protected int ih;
    protected Bitmap image;
    protected InputStream inStream;
    protected boolean interlace;
    protected int iw;
    protected int ix;
    protected int iy;
    protected int lastBgColor;
    protected Bitmap lastImage;
    protected Rect lastRect;
    protected int[] lct;
    protected boolean lctFlag;
    protected int lctSize;
    protected int pixelAspect;
    protected byte[] pixelStack;
    protected byte[] pixels;
    protected short[] prefix;
    protected int status;
    protected byte[] suffix;
    protected int transIndex;
    protected int width;
    protected int loopCount = 1;
    protected byte[] block = new byte[256];
    protected int blockSize = 0;
    protected int dispose = 0;
    protected int lastDispose = 0;
    protected boolean transparency = false;
    protected int delay = 0;

    public double getVersion() {
        return version;
    }

    public void LIBRARY_DOC() {
    }

    private class _GifFrame {
        public int delay;
        public int dispose;
        public Bitmap image;
        public boolean transparency;

        public _GifFrame(Bitmap im, int del, boolean tr, int disp) {
            this.image = im;
            this.delay = del;
            this.transparency = tr;
            this.dispose = disp;
        }
    }

    public int Delay(int frame) {
        this.delay = -1;
        if (frame >= 0 && frame < this.frameCount) {
            this.delay = ((_GifFrame) this.frames.get(frame)).delay;
        }
        return this.delay;
    }

    public void DisposeFrames() {
        if (this.frames != null && this.frames.size() > 0) {
            for (int i = 0; i < this.frames.size(); i++) {
                ((_GifFrame) this.frames.get(i)).image.recycle();
            }
        }
        this.frames = new ArrayList();
        this.bitmap = null;
        this.lastImage = null;
        this.image = null;
        this.frameCount = 0;
    }

    public Bitmap Frame(int frame) {
        if (frame < 0 || frame >= this.frameCount) {
            return null;
        }
        Bitmap im = ((_GifFrame) this.frames.get(frame)).image;
        return im;
    }

    public void Load(String dir, String gifname) throws Exception {
        InputStream is;
        if (dir == "AssetsDir") {
            is = BA.applicationContext.getAssets().open(gifname.toLowerCase(BA.cul));
        } else {
            is = new BufferedInputStream(new FileInputStream(new File(dir, gifname)), 4096);
        }
        Read(is);
    }

    public void SaveFrame(int frame, String dir, String filename, String format, int quality) throws Exception {
        int quality2 = Math.min(Math.max(quality, 0), 100);
        BufferedOutputStream os = new BufferedOutputStream(new FileOutputStream(new File(dir, filename), false));
        Bitmap bmp = ((_GifFrame) this.frames.get(frame)).image;
        if (format.toLowerCase().charAt(0) == 'p') {
            bmp.compress(Bitmap.CompressFormat.PNG, quality2, os);
        } else {
            bmp.compress(Bitmap.CompressFormat.JPEG, quality2, os);
        }
        os.flush();
        os.close();
    }

    public int getFrameCount() {
        return this.frameCount;
    }

    public int getLoopCount() {
        return this.loopCount;
    }

    public int getFrameHeight() {
        return this.height;
    }

    public int getFrameWidth() {
        return this.width;
    }

    protected int[] GetPixels(Bitmap bmp) {
        int[] pixels = new int[bmp.getWidth() * bmp.getHeight()];
        bmp.getPixels(pixels, 0, bmp.getWidth(), 0, 0, bmp.getWidth(), bmp.getHeight());
        return pixels;
    }

    protected void SetPixels(int[] pixels) {
        this.bitmap = Bitmap.createBitmap(pixels, this.image.getWidth(), this.image.getHeight(), Bitmap.Config.ARGB_8888);
    }

    protected void SetPixels() {
        int c;
        int n;
        if (this.dest == null) {
            this.dest = new int[this.image.getWidth() * this.image.getHeight()];
        }
        if (this.lastDispose > 1) {
            if (this.lastDispose == 3 && this.frameCount - 2 > 0) {
                this.lastImage = Frame(n - 1);
                this.dest = GetPixels(this.lastImage);
            }
            if (this.lastDispose == 2) {
                if (this.transparency) {
                    c = 0;
                } else {
                    c = this.lastBgColor;
                }
                for (int i = 0; i < this.dest.length; i++) {
                    this.dest[i] = c;
                }
            }
        }
        int pass = 1;
        int inc = 8;
        int iline = 0;
        for (int i2 = 0; i2 < this.ih; i2++) {
            int line = i2;
            if (this.interlace) {
                if (iline >= this.ih) {
                    pass++;
                    switch (pass) {
                        case 2:
                            iline = 4;
                            break;
                        case 3:
                            iline = 2;
                            inc = 4;
                            break;
                        case 4:
                            iline = 1;
                            inc = 2;
                            break;
                    }
                }
                line = iline;
                iline += inc;
            }
            int line2 = line + this.iy;
            if (line2 < this.height) {
                int k = line2 * this.width;
                int dx = k + this.ix;
                int dlim = dx + this.iw;
                if (this.width + k < dlim) {
                    dlim = k + this.width;
                }
                int sx = i2 * this.iw;
                int sx2 = sx;
                while (dx < dlim) {
                    int sx3 = sx2 + 1;
                    int index = this.pixels[sx2] & 255;
                    int c2 = this.act[index];
                    if (c2 != 0) {
                        this.dest[dx] = c2;
                    }
                    dx++;
                    sx2 = sx3;
                }
            }
        }
        SetPixels(this.dest);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /* JADX WARN: Type inference failed for: r7v5, types: [short] */
    /* JADX WARN: Type inference failed for: r7v6 */
    protected void DecodeImageData() {
        int i;
        int i2 = this.iw * this.ih;
        if (this.pixels == null || this.pixels.length < i2) {
            this.pixels = new byte[i2];
        }
        if (this.prefix == null) {
            this.prefix = new short[4096];
        }
        if (this.suffix == null) {
            this.suffix = new byte[4096];
        }
        if (this.pixelStack == null) {
            this.pixelStack = new byte[FragmentTransaction.TRANSIT_FRAGMENT_OPEN];
        }
        int iRead = Read();
        int i3 = 1 << iRead;
        int i4 = i3 + 1;
        int i5 = i3 + 2;
        int i6 = -1;
        int i7 = iRead + 1;
        int i8 = (1 << i7) - 1;
        for (int i9 = 0; i9 < i3; i9++) {
            this.prefix[i9] = 0;
            this.suffix[i9] = (byte) i9;
        }
        int i10 = 0;
        int i11 = 0;
        int iReadBlock = 0;
        int i12 = 0;
        int i13 = 0;
        int i14 = 0;
        int i15 = 0;
        int i16 = 0;
        while (i14 < i2) {
            if (i16 != 0) {
                i = i16;
            } else if (i12 < i7) {
                if (iReadBlock == 0) {
                    iReadBlock = ReadBlock();
                    if (iReadBlock <= 0) {
                        break;
                    } else {
                        i10 = 0;
                    }
                }
                i13 += (this.block[i10] & 255) << i12;
                i12 += 8;
                i10++;
                iReadBlock--;
            } else {
                int i17 = i13 & i8;
                i13 >>= i7;
                i12 -= i7;
                if (i17 > i5) {
                    break;
                }
                if (i17 == i4) {
                    break;
                }
                if (i17 != i3) {
                    if (i6 == -1) {
                        this.pixelStack[i16] = this.suffix[i17 == true ? 1 : 0];
                        i6 = i17 == true ? 1 : 0;
                        i11 = i17 == true ? 1 : 0;
                        i16++;
                    } else {
                        short s = i17;
                        if (i17 == i5) {
                            this.pixelStack[i16] = (byte) i11;
                            s = i6;
                            i16++;
                        }
                        while (s > i3) {
                            this.pixelStack[i16] = this.suffix[s];
                            s = this.prefix[s];
                            i16++;
                        }
                        i11 = this.suffix[s] & 255;
                        if (i5 >= 4096) {
                            break;
                        }
                        i = i16 + 1;
                        this.pixelStack[i16] = (byte) i11;
                        this.prefix[i5] = (short) i6;
                        this.suffix[i5] = (byte) i11;
                        i5++;
                        if ((i5 & i8) == 0 && i5 < 4096) {
                            i7++;
                            i8 += i5;
                        }
                        i6 = i17 == true ? 1 : 0;
                    }
                } else {
                    i7 = iRead + 1;
                    i8 = (1 << i7) - 1;
                    i5 = i3 + 2;
                    i6 = -1;
                }
            }
            int i18 = i - 1;
            this.pixels[i15] = this.pixelStack[i18];
            i14++;
            i15++;
            i16 = i18;
        }
        for (int i19 = i15; i19 < i2; i19++) {
            this.pixels[i19] = 0;
        }
    }

    protected boolean Error() {
        return this.status != 0;
    }

    protected void Init() {
        DisposeFrames();
        this.status = 0;
        this.frameCount = 0;
        this.frames = new ArrayList();
        this.gct = null;
        this.lct = null;
    }

    protected int Read(InputStream inStream) throws Exception {
        Init();
        if (inStream != null) {
            this.inStream = inStream;
            ReadHeader();
            if (!Error()) {
                ReadContents();
                if (this.frameCount < 0) {
                    this.status = 1;
                }
            }
            inStream.close();
        } else {
            this.status = 2;
        }
        return this.status;
    }

    protected int Read() {
        try {
            int curByte = this.inStream.read();
            return curByte;
        } catch (Exception e) {
            this.status = 1;
            return 0;
        }
    }

    protected int ReadBlock() {
        this.blockSize = Read();
        int n = 0;
        if (this.blockSize > 0) {
            while (n < this.blockSize) {
                try {
                    int count = this.inStream.read(this.block, n, this.blockSize - n);
                    if (count == -1) {
                        break;
                    }
                    n += count;
                } catch (Exception e) {
                }
            }
            if (n < this.blockSize) {
                this.status = 1;
            }
        }
        return n;
    }

    protected int[] ReadColorTable(int ncolors) {
        int nbytes = ncolors * 3;
        int[] tab = (int[]) null;
        byte[] c = new byte[nbytes];
        int n = 0;
        try {
            n = this.inStream.read(c, 0, c.length);
        } catch (Exception e) {
        }
        if (n < nbytes) {
            this.status = 1;
        } else {
            tab = new int[256];
            int j = 0;
            for (int i = 0; i < ncolors; i++) {
                int j2 = j + 1;
                int r = c[j] & 255;
                int j3 = j2 + 1;
                int g = c[j2] & 255;
                int b = c[j3] & 255;
                tab[i] = (-16777216) | (r << 16) | (g << 8) | b;
                j = j3 + 1;
            }
        }
        return tab;
    }

    protected void ReadContents() {
        boolean done = false;
        while (!done && !Error()) {
            int code = Read();
            switch (code) {
                case 0:
                    break;
                case 33:
                    int code2 = Read();
                    switch (code2) {
                        case 249:
                            ReadGraphicControlExt();
                            break;
                        case 255:
                            ReadBlock();
                            String app = "";
                            for (int i = 0; i < 11; i++) {
                                app = String.valueOf(app) + ((char) this.block[i]);
                            }
                            if (app.equals("NETSCAPE2.0")) {
                                ReadNetscapeExt();
                                break;
                            } else {
                                Skip();
                                break;
                            }
                        default:
                            Skip();
                            break;
                    }
                case 44:
                    ReadImage();
                    break;
                case 59:
                    done = true;
                    break;
                default:
                    this.status = 1;
                    break;
            }
        }
    }

    protected void ReadGraphicControlExt() {
        Read();
        int packed = Read();
        this.dispose = (packed & 28) >> 2;
        if (this.dispose == 0) {
            this.dispose = 1;
        }
        this.transparency = (packed & 1) != 0;
        this.delay = ReadShort() * 10;
        this.transIndex = Read();
        Read();
    }

    protected void ReadHeader() {
        String id = "";
        for (int i = 0; i < 6; i++) {
            id = String.valueOf(id) + ((char) Read());
        }
        if (!id.startsWith("GIF")) {
            this.status = 1;
            return;
        }
        ReadLSD();
        if (this.gctFlag && !Error()) {
            this.gct = ReadColorTable(this.gctSize);
            this.bgColor = this.gct[this.bgIndex];
        }
    }

    protected void ReadImage() {
        this.ix = ReadShort();
        this.iy = ReadShort();
        this.iw = ReadShort();
        this.ih = ReadShort();
        int packed = Read();
        this.lctFlag = (packed & 128) != 0;
        this.interlace = (packed & 64) != 0;
        this.lctSize = 2 << (packed & 7);
        if (this.lctFlag) {
            this.lct = ReadColorTable(this.lctSize);
            this.act = this.lct;
        } else {
            this.act = this.gct;
            if (this.bgIndex == this.transIndex) {
                this.bgColor = 0;
            }
        }
        int save = 0;
        if (this.transparency) {
            save = this.act[this.transIndex];
            this.act[this.transIndex] = 0;
        }
        if (this.act == null) {
            this.status = 1;
        }
        if (!Error()) {
            DecodeImageData();
            Skip();
            if (!Error()) {
                this.frameCount++;
                this.bitmap = Bitmap.createBitmap(this.width, this.height, Bitmap.Config.ARGB_8888);
                this.image = this.bitmap;
                SetPixels();
                this.frames.add(new _GifFrame(this.bitmap, this.delay, this.transparency, this.dispose));
                if (this.transparency) {
                    this.act[this.transIndex] = save;
                }
                ResetFrame();
            }
        }
    }

    protected void ReadLSD() {
        this.width = ReadShort();
        this.height = ReadShort();
        int packed = Read();
        this.gctFlag = (packed & 128) != 0;
        this.gctSize = 2 << (packed & 7);
        this.bgIndex = Read();
        this.pixelAspect = Read();
    }

    protected void ReadNetscapeExt() {
        do {
            ReadBlock();
            if (this.block[0] == 1) {
                int b1 = this.block[1] & 255;
                int b2 = this.block[2] & 255;
                this.loopCount = (b2 << 8) | b1;
            }
            if (this.blockSize <= 0) {
                return;
            }
        } while (!Error());
    }

    protected int ReadShort() {
        return Read() | (Read() << 8);
    }

    protected void ResetFrame() {
        this.lastDispose = this.dispose;
        this.lastRect = new Rect(this.ix, this.iy, this.iw, this.ih);
        this.lastImage = this.image;
        this.lastBgColor = this.bgColor;
        this.transparency = false;
        this.delay = 0;
        this.lct = null;
    }

    protected void Skip() {
        do {
            ReadBlock();
            if (this.blockSize <= 0) {
                return;
            }
        } while (!Error());
    }
}
