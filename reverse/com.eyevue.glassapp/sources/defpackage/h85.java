package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import androidx.media3.exoplayer.s;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Objects;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public final class h85 implements yf7 {
    public final b a;
    public final ak3 b;
    public final si7 c;

    @l1b
    public lx8<Bitmap> d;
    public long e;
    public boolean f;

    public class a extends si7 {
        public a() {
        }

        @Override // defpackage.bk3
        public void release() {
            clear();
        }
    }

    public interface b {
        lx8<Bitmap> resolve(c cVar);
    }

    public static final class c {
        public final Uri a;

        public c(Uri uri) {
            this.a = uri;
        }
    }

    public static final class d implements yf7.a {
        public final b b;

        public d(b bVar) {
            this.b = bVar;
        }

        @Override // yf7.a
        public int supportsFormat(androidx.media3.common.a aVar) {
            int i;
            if (Objects.equals(aVar.o, hfa.U0)) {
                i = 4;
            } else {
                i = hfa.isImage(aVar.o) ? 1 : 0;
            }
            return s.create(i);
        }

        @Override // yf7.a
        public h85 createImageDecoder() {
            return new h85(this.b, null);
        }
    }

    public /* synthetic */ h85(b bVar, a aVar) {
        this(bVar);
    }

    private void resetState() {
        lx8<Bitmap> lx8Var = this.d;
        if (lx8Var != null) {
            lx8Var.cancel(false);
            this.d = null;
        }
        this.f = false;
        this.b.clear();
        this.c.release();
    }

    @Override // defpackage.wj3
    public void flush() {
        resetState();
    }

    @Override // defpackage.wj3
    public String getName() {
        return "externallyLoadedImageDecoder";
    }

    @Override // defpackage.wj3
    public void release() {
        resetState();
    }

    @Override // defpackage.wj3
    public void setOutputStartTimeUs(long j) {
    }

    private h85(b bVar) {
        this.a = bVar;
        this.b = new ak3(1);
        this.c = new a();
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.wj3
    @l1b
    public ak3 dequeueInputBuffer() {
        if (this.d == null) {
            return this.b;
        }
        return null;
    }

    @Override // defpackage.yf7, defpackage.wj3
    @l1b
    public si7 dequeueOutputBuffer() throws zf7 {
        if (this.f) {
            this.c.addFlag(4);
            this.f = false;
            return this.c;
        }
        lx8<Bitmap> lx8Var = this.d;
        if (lx8Var != null) {
            try {
                if (lx8Var.isDone()) {
                    try {
                        this.c.e = (Bitmap) np6.getDone(this.d);
                        si7 si7Var = this.c;
                        si7Var.b = this.e;
                        this.d = null;
                        return si7Var;
                    } catch (CancellationException e) {
                        throw new zf7(e);
                    } catch (ExecutionException e2) {
                        throw new zf7(e2.getCause());
                    }
                }
            } catch (Throwable th) {
                this.d = null;
                throw th;
            }
        }
        return null;
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // defpackage.yf7, defpackage.wj3
    public void queueInputBuffer(ak3 ak3Var) {
        if (ak3Var.isEndOfStream()) {
            this.f = true;
            ak3Var.clear();
            return;
        }
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(ak3Var.d);
        r80.checkState(byteBuffer.hasArray());
        this.d = this.a.resolve(new c(Uri.parse(new String(byteBuffer.array(), byteBuffer.arrayOffset(), byteBuffer.remaining(), StandardCharsets.UTF_8))));
        this.e = ak3Var.f;
        ak3Var.clear();
    }
}
