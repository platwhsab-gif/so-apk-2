package io.flutter.embedding.android;

import android.view.KeyCharacterMap;
import android.view.KeyEvent;
import io.flutter.embedding.android.m;
import io.flutter.embedding.engine.systemchannels.d;

/* loaded from: classes.dex */
public class l implements m.c {

    /* renamed from: a, reason: collision with root package name */
    private final io.flutter.embedding.engine.systemchannels.d f12422a;

    /* renamed from: b, reason: collision with root package name */
    private int f12423b;

    public l(io.flutter.embedding.engine.systemchannels.d dVar) {
        this.f12422a = dVar;
    }

    @Override // io.flutter.embedding.android.m.c
    public void a(KeyEvent keyEvent, final m.c.a aVar) {
        int action = keyEvent.getAction();
        if (action == 0 || action == 1) {
            this.f12422a.e(new d.b(keyEvent, c(keyEvent.getUnicodeChar())), action != 0, new d.a() { // from class: io.flutter.embedding.android.k
                @Override // io.flutter.embedding.engine.systemchannels.d.a
                public final void a(boolean z8) {
                    aVar.a(z8);
                }
            });
        } else {
            aVar.a(false);
        }
    }

    Character c(int i8) {
        char c8 = (char) i8;
        if ((Integer.MIN_VALUE & i8) != 0) {
            int deadChar = i8 & Integer.MAX_VALUE;
            int i9 = this.f12423b;
            if (i9 != 0) {
                deadChar = KeyCharacterMap.getDeadChar(i9, deadChar);
            }
            this.f12423b = deadChar;
        } else {
            int i10 = this.f12423b;
            if (i10 != 0) {
                int deadChar2 = KeyCharacterMap.getDeadChar(i10, i8);
                if (deadChar2 > 0) {
                    c8 = (char) deadChar2;
                }
                this.f12423b = 0;
            }
        }
        return Character.valueOf(c8);
    }
}
