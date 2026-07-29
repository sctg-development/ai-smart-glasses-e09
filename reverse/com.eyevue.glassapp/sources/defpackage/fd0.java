package defpackage;

import android.media.AudioFocusRequest;
import android.media.AudioManager;
import android.os.Handler;
import android.os.Looper;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class fd0 {
    public final int a;
    public final AudioManager.OnAudioFocusChangeListener b;
    public final Handler c;
    public final dc0 d;
    public final boolean e;

    @l1b
    public final Object f;

    public static final class b {
        public int a;

        @l1b
        public AudioManager.OnAudioFocusChangeListener b;

        @l1b
        public Handler c;
        public dc0 d;
        public boolean e;

        private static boolean isValidFocusGain(int i) {
            return i == 1 || i == 2 || i == 3 || i == 4;
        }

        public fd0 build() {
            AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener = this.b;
            if (onAudioFocusChangeListener != null) {
                return new fd0(this.a, onAudioFocusChangeListener, (Handler) r80.checkNotNull(this.c), this.d, this.e);
            }
            throw new IllegalStateException("Can't build an AudioFocusRequestCompat instance without a listener");
        }

        @vn1
        public b setAudioAttributes(dc0 dc0Var) {
            r80.checkNotNull(dc0Var);
            this.d = dc0Var;
            return this;
        }

        @vn1
        public b setFocusGain(int i) {
            r80.checkArgument(isValidFocusGain(i));
            this.a = i;
            return this;
        }

        @vn1
        public b setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener) {
            return setOnAudioFocusChangeListener(onAudioFocusChangeListener, new Handler(Looper.getMainLooper()));
        }

        @vn1
        public b setWillPauseWhenDucked(boolean z) {
            this.e = z;
            return this;
        }

        public b(int i) {
            this.d = dc0.h;
            this.a = i;
        }

        @vn1
        public b setOnAudioFocusChangeListener(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            r80.checkNotNull(onAudioFocusChangeListener);
            r80.checkNotNull(handler);
            this.b = onAudioFocusChangeListener;
            this.c = handler;
            return this;
        }

        private b(fd0 fd0Var) {
            this.a = fd0Var.getFocusGain();
            this.b = fd0Var.getOnAudioFocusChangeListener();
            this.c = fd0Var.getFocusChangeHandler();
            this.d = fd0Var.getAudioAttributes();
            this.e = fd0Var.willPauseWhenDucked();
        }
    }

    public static class c implements AudioManager.OnAudioFocusChangeListener {
        public final Handler a;
        public final AudioManager.OnAudioFocusChangeListener b;

        public c(AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler) {
            this.b = onAudioFocusChangeListener;
            this.a = x8h.createHandler(handler.getLooper(), null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public /* synthetic */ void lambda$onAudioFocusChange$0(int i) {
            this.b.onAudioFocusChange(i);
        }

        @Override // android.media.AudioManager.OnAudioFocusChangeListener
        public void onAudioFocusChange(final int i) {
            x8h.postOrRun(this.a, new Runnable() { // from class: gd0
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$onAudioFocusChange$0(i);
                }
            });
        }
    }

    public fd0(int i, AudioManager.OnAudioFocusChangeListener onAudioFocusChangeListener, Handler handler, dc0 dc0Var, boolean z) {
        this.a = i;
        this.c = handler;
        this.d = dc0Var;
        this.e = z;
        this.b = onAudioFocusChangeListener;
        this.f = new AudioFocusRequest.Builder(i).setAudioAttributes(dc0Var.getAudioAttributesV21().a).setWillPauseWhenDucked(z).setOnAudioFocusChangeListener(onAudioFocusChangeListener, handler).build();
    }

    @smd(26)
    public AudioFocusRequest a() {
        return (AudioFocusRequest) r80.checkNotNull(this.f);
    }

    public b buildUpon() {
        return new b();
    }

    public boolean equals(@l1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof fd0)) {
            return false;
        }
        fd0 fd0Var = (fd0) obj;
        return this.a == fd0Var.a && this.e == fd0Var.e && Objects.equals(this.b, fd0Var.b) && Objects.equals(this.c, fd0Var.c) && Objects.equals(this.d, fd0Var.d);
    }

    public dc0 getAudioAttributes() {
        return this.d;
    }

    public Handler getFocusChangeHandler() {
        return this.c;
    }

    public int getFocusGain() {
        return this.a;
    }

    public AudioManager.OnAudioFocusChangeListener getOnAudioFocusChangeListener() {
        return this.b;
    }

    public int hashCode() {
        return Objects.hash(Integer.valueOf(this.a), this.b, this.c, this.d, Boolean.valueOf(this.e));
    }

    public boolean willPauseWhenDucked() {
        return this.e;
    }
}
