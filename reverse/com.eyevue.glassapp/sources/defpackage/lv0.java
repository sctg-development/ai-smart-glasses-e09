package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.service.credentials.BeginCreateCredentialResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class lv0 {

    @dza
    public static final c c = new c(null);

    @dza
    public final List<r53> a;

    @k1b
    public final jgd b;

    @smd(34)
    public static final class a {

        @dza
        public static final a a = new a();

        @dza
        public static final String b = "androidx.credentials.provider.BeginCreateCredentialResponse";

        private a() {
        }

        @lb8
        @la4
        public static final void asBundle(@dza Bundle bundle, @dza lv0 lv0Var) {
            t08.checkNotNullParameter(bundle, "bundle");
            t08.checkNotNullParameter(lv0Var, "response");
            bundle.putParcelable(b, iw0.a.convertToFrameworkResponse(lv0Var));
        }

        @lb8
        @la4
        @k1b
        public static final lv0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            BeginCreateCredentialResponse beginCreateCredentialResponse = (BeginCreateCredentialResponse) bundle.getParcelable(b, BeginCreateCredentialResponse.class);
            if (beginCreateCredentialResponse != null) {
                return iw0.a.convertToJetpackResponse(beginCreateCredentialResponse);
            }
            return null;
        }
    }

    public static final class b {

        @dza
        public List<r53> a = new ArrayList();

        @k1b
        public jgd b;

        @dza
        public final b addCreateEntry(@dza r53 r53Var) {
            t08.checkNotNullParameter(r53Var, "createEntry");
            this.a.add(r53Var);
            return this;
        }

        @dza
        public final lv0 build() {
            return new lv0(d92.toList(this.a), this.b);
        }

        @dza
        public final b setCreateEntries(@dza List<r53> list) {
            t08.checkNotNullParameter(list, "createEntries");
            this.a = d92.toMutableList((Collection) list);
            return this;
        }

        @dza
        public final b setRemoteEntry(@k1b jgd jgdVar) {
            this.b = jgdVar;
            return this;
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final Bundle asBundle(@dza lv0 lv0Var) {
            t08.checkNotNullParameter(lv0Var, "response");
            Bundle bundle = new Bundle();
            if (Build.VERSION.SDK_INT >= 34) {
                a.asBundle(bundle, lv0Var);
            }
            return bundle;
        }

        @lb8
        @k1b
        public final lv0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            if (Build.VERSION.SDK_INT >= 34) {
                return a.fromBundle(bundle);
            }
            return null;
        }

        private c() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public lv0() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    @lb8
    @dza
    public static final Bundle asBundle(@dza lv0 lv0Var) {
        return c.asBundle(lv0Var);
    }

    @lb8
    @k1b
    public static final lv0 fromBundle(@dza Bundle bundle) {
        return c.fromBundle(bundle);
    }

    @dza
    public final List<r53> getCreateEntries() {
        return this.a;
    }

    @k1b
    public final jgd getRemoteEntry() {
        return this.b;
    }

    public lv0(@dza List<r53> list, @k1b jgd jgdVar) {
        t08.checkNotNullParameter(list, "createEntries");
        this.a = list;
        this.b = jgdVar;
    }

    public /* synthetic */ lv0(List list, jgd jgdVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? t82.emptyList() : list, (i & 2) != 0 ? null : jgdVar);
    }
}
