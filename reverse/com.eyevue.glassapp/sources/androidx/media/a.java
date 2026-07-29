package androidx.media;

import android.media.AudioAttributes;
import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import defpackage.kya;
import defpackage.smd;
import defpackage.w3b;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    public static final AudioAttributesCompat g = new AudioAttributesCompat.d().setUsage(1).build();
    public final int a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final AudioAttributesCompat d;
    public final boolean e;
    public final Object f;

    /* JADX INFO: renamed from: androidx.media.a$a, reason: collision with other inner class name */
    public static final class C0141a {
        public int a;
        public AudioManager.OnAudioFocusChangeListener b;
        public Handler c;
        public AudioAttributesCompat d;
        public boolean e;

        public C0141a(int i) {
            this.d = a.g;
            setFocusGain(i);
        }

        private static boolean isValidFocusGain(int i) {
            return i == 1 || i == 2 || i == 3 || i == 4;
        }

        public a build() {
            if (this.b != null) {
                return new a(this.a, this.b, this.c, this.d, this.e);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        @kya
        public C0141a setAudioAttributes(@kya AudioAttributesCompat audioAttributesCompat) {
            if (audioAttributesCompat == null) {
                throw new NullPointerException("Illegal null AudioAttributes");
            }
            this.d = audioAttributesCompat;
            return this;
        }

        @kya
        public C0141a setFocusGain(int i) {
            if (isValidFocusGain(i)) {
                this.a = i;
                return this;
            }
            throw new IllegalArgumentException("Illegal audio focus gain type " + i);
        }

        @kya
        public C0141a setOnAudioFocusChangeListener(@kya AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
            return setOnAudioFocusChangeListener(onAudioFocusChangeListener, new Handler(Looper.getMainLooper()));
        }

        @kya
        public C0141a setWillPauseWhenDucked(boolean z) {
            this.e = z;
            return this;
        }

        @kya
        public C0141a setOnAudioFocusChangeListener(@kya AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, @kya Handler handler) {
            if (onAudioFocusChangeListener == null) {
                throw new IllegalArgumentException("OnAudioFocusChangeListener must not be null");
            }
            if (handler == null) {
                throw new IllegalArgumentException("Handler must not be null");
            }
            this.b = onAudioFocusChangeListener;
            this.c = handler;
            return this;
        }

        public C0141a(@kya a aVar) {
            this.d = a.g;
            if (aVar != null) {
                this.a = aVar.getFocusGain();
                this.b = aVar.getOnAudioFocusChangeListener();
                this.c = aVar.getFocusChangeHandler();
                this.d = aVar.getAudioAttributesCompat();
                this.e = aVar.willPauseWhenDucked();
                return;
            }
            throw new IllegalArgumentException("AudioFocusRequestCompat to copy must not be null");
        }
    }

    public static class b implements Handler.Callback, AudioManager.OnAudioFocusChangeListener {
        public static final int c = 2782386;
        public final Handler a;
        public final AudioManager.OnAudioFocusChangeListener b;

        public b(@kya AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, @kya Handler handler) {
            this.b = onAudioFocusChangeListener;
            this.a = new Handler(handler.getLooper(), this);
        }

        @Override // android.os.Handler.Callback
        public boolean handleMessage(Message message) {
            if (message.what != 2782386) {
                return false;
            }
            this.b.onAudioFocusChange(message.arg1);
            return true;
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(int i) {
            Handler handler = this.a;
            handler.sendMessage(Message.obtain(handler, c, i, 0));
        }
    }

    public a(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, AudioAttributesCompat audioAttributesCompat, boolean z) {
        this.a = i;
        this.c = handler;
        this.d = audioAttributesCompat;
        this.e = z;
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(a()).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    @smd(21)
    public AudioAttributes a() {
        AudioAttributesCompat audioAttributesCompat = this.d;
        if (audioAttributesCompat != null) {
            return (AudioAttributes) audioAttributesCompat.unwrap();
        }
        return null;
    }

    @smd(26)
    public AudioFocusRequest b() {
        return (AudioFocusRequest) this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        return this.a == aVar.a && this.e == aVar.e && w3b.equals(this.b, aVar.b) && w3b.equals(this.c, aVar.c) && w3b.equals(this.d, aVar.d);
    }

    @kya
    public AudioAttributesCompat getAudioAttributesCompat() {
        return this.d;
    }

    @kya
    public Handler getFocusChangeHandler() {
        return this.c;
    }

    public int getFocusGain() {
        return this.a;
    }

    @kya
    public AudioManager.OnAudioFocusChangeListener getOnAudioFocusChangeListener() {
        return this.b;
    }

    public int hashCode() {
        return w3b.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }

    public boolean willPauseWhenDucked() {
        return this.e;
    }
}
