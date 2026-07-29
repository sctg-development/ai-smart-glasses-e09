package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes5.dex */
@xv1
public abstract class ne1 {
    public static final ne1 a = new a();

    public class a extends ne1 {
        @Override // defpackage.ne1
        public dn allocateDirectBuffer(int capacity) {
            return dn.wrap(ByteBuffer.allocateDirect(capacity));
        }

        @Override // defpackage.ne1
        public dn allocateHeapBuffer(int capacity) {
            return dn.wrap(new byte[capacity]);
        }
    }

    public static ne1 unpooled() {
        return a;
    }

    public abstract dn allocateDirectBuffer(int capacity);

    public abstract dn allocateHeapBuffer(int capacity);
}
