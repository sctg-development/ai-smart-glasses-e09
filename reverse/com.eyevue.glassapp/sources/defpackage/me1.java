package defpackage;

import java.nio.ByteBuffer;

/* JADX INFO: loaded from: classes3.dex */
@bw1
public abstract class me1 {
    public static final me1 a = new a();

    public class a extends me1 {
        @Override // defpackage.me1
        public en allocateDirectBuffer(int capacity) {
            return en.wrap(ByteBuffer.allocateDirect(capacity));
        }

        @Override // defpackage.me1
        public en allocateHeapBuffer(int capacity) {
            return en.wrap(new byte[capacity]);
        }
    }

    public static me1 unpooled() {
        return a;
    }

    public abstract en allocateDirectBuffer(int capacity);

    public abstract en allocateHeapBuffer(int capacity);
}
