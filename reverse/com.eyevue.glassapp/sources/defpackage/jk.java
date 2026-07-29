package defpackage;

import com.iflytek.aikit.core.AiHelper;
import defpackage.p1i;
import java.nio.ByteBuffer;
import java.security.InvalidParameterException;

/* JADX INFO: loaded from: classes5.dex */
public abstract class jk<T, O extends p1i> {
    public int a;
    public ByteBuffer b;
    public final String e;
    public O h;
    public o2i c = o2i.MEM;
    public al d = al.BEGIN;
    public boolean f = false;
    public boolean g = false;

    public jk(O o, String str) {
        this.e = str;
        this.h = o;
        o.ref(this);
        this.a = zj.getAtomicHandle();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private T response() {
        return this;
    }

    private void sync(int i) {
        if (this.g) {
            d(this.a, "status", Integer.valueOf(this.d.getValue()));
        }
        a(this.a);
        if (this.b != null) {
            AiHelper.getInst().newDirectBuffer(i, this.e, this.b, this.c.getValue(), h().getValue(), this.d.getValue(), this.b.capacity());
        }
    }

    public abstract void a(int i);

    public void b(int i, String str, Boolean bool) {
        AiHelper.getInst().newBoolean(i, str, bool.booleanValue());
    }

    public T begin() {
        this.d = (al) i(this.d, al.BEGIN);
        return response();
    }

    public void c(int i, String str, Double d) {
        AiHelper.getInst().newDouble(i, str, d.doubleValue());
    }

    public T cont() {
        this.d = (al) i(this.d, al.CONTINUE);
        return response();
    }

    public void d(int i, String str, Integer num) {
        AiHelper.getInst().newInteger(i, str, num.intValue());
    }

    public T data(String str) {
        return data(str.getBytes());
    }

    public void e(int i, String str, byte[] bArr) {
        AiHelper.getInst().newBuffer(i, str, bArr, o2i.MEM.getValue(), u2i.OTHER.getValue(), al.ONCE.getValue());
    }

    public T end() {
        this.d = (al) i(this.d, al.END);
        return response();
    }

    public void f(int i) {
        sync(i);
        AiHelper.getInst().newBuilder(i, this.e, this.a);
    }

    public T file(String str) {
        this.c = o2i.FILE;
        return data(str);
    }

    public void finalize() throws Throwable {
        try {
            super.finalize();
        } catch (Throwable th) {
            th.printStackTrace();
        }
        AiHelper.getInst().f(this.a);
    }

    public void g(int i) {
        sync(i);
        AiHelper.getInst().newDesc(i, this.e, this.a);
    }

    public abstract u2i h();

    public <P> P i(P p, P p2) {
        if (p != p2) {
            this.f = true;
        }
        return p2;
    }

    public T once() {
        this.d = (al) i(this.d, al.ONCE);
        return response();
    }

    public T status(al alVar) {
        this.d = (al) i(this.d, alVar);
        return response();
    }

    public O valid() {
        if (this.g && this.b == null) {
            throw new InvalidParameterException();
        }
        return this.h;
    }

    public T data(ByteBuffer byteBuffer) {
        ByteBuffer byteBuffer2 = this.b;
        if (byteBuffer2 != null) {
            byteBuffer2.clear();
        }
        this.b = byteBuffer;
        this.g = true;
        return response();
    }

    public T file(ByteBuffer byteBuffer) {
        this.c = o2i.FILE;
        return data(byteBuffer);
    }

    public T data(byte[] bArr) {
        ByteBuffer byteBufferAllocateDirect = ByteBuffer.allocateDirect(bArr.length);
        byteBufferAllocateDirect.put(bArr);
        return data(byteBufferAllocateDirect);
    }

    public T file(byte[] bArr) {
        this.c = o2i.FILE;
        return data(bArr);
    }
}
