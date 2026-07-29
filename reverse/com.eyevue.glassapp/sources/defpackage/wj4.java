package defpackage;

import android.os.Looper;

/* JADX INFO: loaded from: classes3.dex */
@f4h
public interface wj4 {
    public static final wj4 a = new a();

    public class a implements wj4 {
        @Override // defpackage.wj4
        @l1b
        public oj4 acquireSession(@l1b vj4.a aVar, androidx.media3.common.a aVar2) {
            if (aVar2.s == null) {
                return null;
            }
            return new dx4(new oj4.a(new i4h(1), hhc.J1));
        }

        @Override // defpackage.wj4
        public int getCryptoType(androidx.media3.common.a aVar) {
            return aVar.s != null ? 1 : 0;
        }

        @Override // defpackage.wj4
        public void setPlayer(Looper looper, uic uicVar) {
        }
    }

    public interface b {
        public static final b a = new b() { // from class: xj4
            @Override // wj4.b
            public final void release() {
                wj4.b.lambda$static$0();
            }
        };

        /* JADX INFO: Access modifiers changed from: private */
        static /* synthetic */ void lambda$static$0() {
        }

        void release();
    }

    @l1b
    oj4 acquireSession(@l1b vj4.a aVar, androidx.media3.common.a aVar2);

    int getCryptoType(androidx.media3.common.a aVar);

    default b preacquireSession(@l1b vj4.a aVar, androidx.media3.common.a aVar2) {
        return b.a;
    }

    default void prepare() {
    }

    default void release() {
    }

    void setPlayer(Looper looper, uic uicVar);
}
