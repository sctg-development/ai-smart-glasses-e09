package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public abstract class mo0 implements ie0 {
    public ie0.a b;
    public ie0.a c;
    public ie0.a d;
    public ie0.a e;
    public ByteBuffer f;
    public ByteBuffer g;
    public boolean h;

    public mo0() {
        ByteBuffer byteBuffer = ie0.a;
        this.f = byteBuffer;
        this.g = byteBuffer;
        ie0.a aVar = ie0.a.e;
        this.d = aVar;
        this.e = aVar;
        this.b = aVar;
        this.c = aVar;
    }

    public final boolean a() {
        return this.g.hasRemaining();
    }

    public final ByteBuffer b(int i) {
        if (this.f.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        } else {
            this.f.clear();
        }
        ByteBuffer byteBuffer = this.f;
        this.g = byteBuffer;
        return byteBuffer;
    }

    @Override // defpackage.ie0
    public final ie0.a configure(ie0.a aVar) throws ie0.b {
        this.d = aVar;
        this.e = onConfigure(aVar);
        return isActive() ? this.e : ie0.a.e;
    }

    @Override // defpackage.ie0
    public final void flush() {
        this.g = ie0.a;
        this.h = false;
        this.b = this.d;
        this.c = this.e;
        onFlush();
    }

    @Override // defpackage.ie0
    @em1
    public ByteBuffer getOutput() {
        ByteBuffer byteBuffer = this.g;
        this.g = ie0.a;
        return byteBuffer;
    }

    @Override // defpackage.ie0
    @em1
    public boolean isActive() {
        return this.e != ie0.a.e;
    }

    @Override // defpackage.ie0
    @em1
    public boolean isEnded() {
        return this.h && this.g == ie0.a;
    }

    public ie0.a onConfigure(ie0.a aVar) throws ie0.b {
        return ie0.a.e;
    }

    public void onFlush() {
    }

    public void onQueueEndOfStream() {
    }

    public void onReset() {
    }

    @Override // defpackage.ie0
    public final void queueEndOfStream() {
        this.h = true;
        onQueueEndOfStream();
    }

    @Override // defpackage.ie0
    public final void reset() {
        ByteBuffer byteBuffer = ie0.a;
        this.g = byteBuffer;
        this.h = false;
        this.f = byteBuffer;
        ie0.a aVar = ie0.a.e;
        this.d = aVar;
        this.e = aVar;
        this.b = aVar;
        this.c = aVar;
        onReset();
    }
}
