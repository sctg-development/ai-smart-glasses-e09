package androidx.compose.foundation.lazy.layout;

import defpackage.dza;
import defpackage.k1b;

/* JADX INFO: loaded from: classes.dex */
public interface b {

    @dza
    public static final a a = a.b;

    public static final class a implements b {
        public static final /* synthetic */ a b = new a();

        private a() {
        }

        @Override // androidx.compose.foundation.lazy.layout.b
        public int getIndex(@dza Object obj) {
            return -1;
        }

        @Override // androidx.compose.foundation.lazy.layout.b
        @k1b
        public Void getKey(int i) {
            return null;
        }
    }

    int getIndex(@dza Object obj);

    @k1b
    Object getKey(int i);
}
