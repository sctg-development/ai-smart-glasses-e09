package defpackage;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public class rwe extends bk3 {
    public final bk3.a<rwe> e;

    @l1b
    public ByteBuffer f;

    public rwe(bk3.a<rwe> aVar) {
        this.e = aVar;
    }

    @Override // defpackage.bk3, defpackage.le1
    public void clear() {
        super.clear();
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer != null) {
            byteBuffer.clear();
        }
    }

    public ByteBuffer grow(int i) {
        ByteBuffer byteBuffer = (ByteBuffer) r80.checkNotNull(this.f);
        r80.checkArgument(i >= byteBuffer.limit());
        ByteBuffer byteBufferOrder = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        int iPosition = byteBuffer.position();
        byteBuffer.position(0);
        byteBufferOrder.put(byteBuffer);
        byteBufferOrder.position(iPosition);
        byteBufferOrder.limit(i);
        this.f = byteBufferOrder;
        return byteBufferOrder;
    }

    public ByteBuffer init(long j, int i) {
        this.b = j;
        ByteBuffer byteBuffer = this.f;
        if (byteBuffer == null || byteBuffer.capacity() < i) {
            this.f = ByteBuffer.allocateDirect(i).order(ByteOrder.nativeOrder());
        }
        this.f.position(0);
        this.f.limit(i);
        return this.f;
    }

    @Override // defpackage.bk3
    public void release() {
        this.e.releaseOutputBuffer(this);
    }
}
