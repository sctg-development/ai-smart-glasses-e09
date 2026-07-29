package defpackage;

import com.iflytek.aikit.core.AiHelper;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: loaded from: classes5.dex */
public abstract class zj {
    public static final AtomicInteger e = new AtomicInteger(0);
    public b d;
    public int b = 0;
    public al c = al.BEGIN;
    public int a = getAtomicHandle();

    public static class b {
        public ByteBuffer a;
        public b b;

        private b() {
        }

        public ByteBuffer getBuffer() {
            return this.a;
        }

        public b getLastData() {
            return this.b;
        }

        public void setBuffer(ByteBuffer byteBuffer) {
            this.a = byteBuffer;
        }

        public void setLastData(b bVar) {
            this.b = bVar;
        }
    }

    private void clearInputData() {
        while (true) {
            b bVar = this.d;
            if (bVar == null) {
                return;
            }
            bVar.getBuffer().clear();
            this.d.setBuffer(null);
            this.d = this.d.getLastData();
        }
    }

    public static int getAtomicHandle() {
        return e.incrementAndGet();
    }

    public void a(String str, ByteBuffer byteBuffer, o2i o2iVar, u2i u2iVar) {
        if (byteBuffer == null) {
            return;
        }
        if (u2iVar.equals(u2i.OTHER)) {
            AiHelper.getInst().newBuffer(this.a, str, byteBuffer.array(), o2iVar.getValue(), u2iVar.getValue(), this.c.getValue());
        } else {
            f(str, byteBuffer, o2iVar, u2iVar.getValue());
        }
    }

    public void b(String str, ByteBuffer byteBuffer, u2i u2iVar) {
        if (byteBuffer == null) {
            return;
        }
        a(str, byteBuffer, o2i.MEM, u2iVar);
    }

    public void c(String str, byte[] bArr) {
        if (bArr == null) {
            return;
        }
        e(str, bArr, u2i.OTHER);
    }

    public void clean() {
        AiHelper.getInst().paramClear(this.a);
        AiHelper.getInst().inputClear(this.a);
        clearInputData();
        this.b = 0;
    }

    public void d(String str, byte[] bArr, o2i o2iVar, u2i u2iVar) {
        if (bArr == null) {
            return;
        }
        if (u2iVar.equals(u2i.OTHER)) {
            AiHelper.getInst().newBuffer(this.a, str, bArr, o2iVar.getValue(), u2iVar.getValue(), this.c.getValue());
            return;
        }
        int length = bArr.length;
        u2i u2iVar2 = u2i.TEXT;
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(length + (u2iVar == u2iVar2 ? 2 : 0));
        byteBufferAllocateDirect.put(bArr);
        if (u2iVar == u2iVar2) {
            byteBufferAllocateDirect.put((byte) 0);
        }
        if (this.d == null) {
            b bVar = new b();
            this.d = bVar;
            bVar.a = byteBufferAllocateDirect;
        } else {
            b bVar2 = new b();
            bVar2.setBuffer(byteBufferAllocateDirect);
            bVar2.setLastData(this.d);
            this.d = bVar2;
        }
        f(str, byteBufferAllocateDirect, o2iVar, u2iVar.getValue());
    }

    public void e(String str, byte[] bArr, u2i u2iVar) {
        if (bArr == null) {
            return;
        }
        d(str, bArr, o2i.MEM, u2iVar);
    }

    public void f(String str, ByteBuffer byteBuffer, o2i o2iVar, int i) {
        AiHelper.getInst().newDirectBuffer(this.a, str, byteBuffer, o2iVar.getValue(), i, this.c.getValue(), byteBuffer.capacity());
    }

    public void finalize() throws Throwable {
        super.finalize();
        clearInputData();
    }

    public void g(String str, byte[] bArr, o2i o2iVar, int i, int i2) {
        if (bArr != null) {
            AiHelper.getInst().newCustom(this.a, str, bArr, o2iVar.getValue(), i, i2);
        }
    }

    public String toString() {
        return AiHelper.getInst().paramToString(this.a);
    }
}
