package defpackage;

import android.os.Build;
import android.os.Bundle;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public class i8a {
    public static final int e = 1;
    public static final int f = 2;

    @fpd({fpd.a.LIBRARY})
    public static final String g = "androidx.mediarouter.media.MediaRouterParams.TEST_PRIVATE_UI";
    public final int a;
    public final boolean b;
    public final boolean c;
    public final Bundle d;

    @fpd({fpd.a.LIBRARY})
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    public i8a(@kya a aVar) {
        this.a = aVar.a;
        this.b = aVar.b;
        this.c = aVar.c;
        Bundle bundle = aVar.d;
        this.d = bundle == null ? Bundle.EMPTY : new Bundle(bundle);
    }

    public int getDialogType() {
        return this.a;
    }

    @kya
    @fpd({fpd.a.LIBRARY})
    public Bundle getExtras() {
        return this.d;
    }

    public boolean isOutputSwitcherEnabled() {
        return this.b;
    }

    public boolean isTransferToLocalEnabled() {
        return this.c;
    }

    public static final class a {
        public int a;
        public boolean b;
        public boolean c;
        public Bundle d;

        public a() {
            this.a = 1;
        }

        @kya
        public i8a build() {
            return new i8a(this);
        }

        @kya
        public a setDialogType(int i) {
            this.a = i;
            return this;
        }

        @kya
        @fpd({fpd.a.LIBRARY})
        public a setExtras(@l1b Bundle bundle) {
            this.d = bundle == null ? null : new Bundle(bundle);
            return this;
        }

        @kya
        public a setOutputSwitcherEnabled(boolean z) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.b = z;
            }
            return this;
        }

        @kya
        public a setTransferToLocalEnabled(boolean z) {
            if (Build.VERSION.SDK_INT >= 30) {
                this.c = z;
            }
            return this;
        }

        public a(@kya i8a i8aVar) {
            this.a = 1;
            if (i8aVar != null) {
                this.a = i8aVar.a;
                this.b = i8aVar.b;
                this.c = i8aVar.c;
                this.d = i8aVar.d == null ? null : new Bundle(i8aVar.d);
                return;
            }
            throw new NullPointerException("params should not be null!");
        }
    }
}
