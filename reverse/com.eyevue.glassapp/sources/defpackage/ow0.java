package defpackage;

import android.os.Build;
import android.os.Bundle;
import android.service.credentials.BeginGetCredentialResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public final class ow0 {

    @dza
    public static final c e = new c(null);

    @dza
    public final List<i63> a;

    @dza
    public final List<u7> b;

    @dza
    public final List<lg0> c;

    @k1b
    public final jgd d;

    @smd(34)
    public static final class a {

        @dza
        public static final a a = new a();

        @dza
        public static final String b = "androidx.credentials.provider.BeginGetCredentialResponse";

        private a() {
        }

        @lb8
        @la4
        public static final void asBundle(@dza Bundle bundle, @dza ow0 ow0Var) {
            t08.checkNotNullParameter(bundle, "bundle");
            t08.checkNotNullParameter(ow0Var, "response");
            bundle.putParcelable(b, zx0.a.convertToFrameworkResponse(ow0Var));
        }

        @lb8
        @la4
        @k1b
        public static final ow0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            BeginGetCredentialResponse beginGetCredentialResponse = (BeginGetCredentialResponse) bundle.getParcelable(b, BeginGetCredentialResponse.class);
            if (beginGetCredentialResponse != null) {
                return zx0.a.convertToJetpackResponse(beginGetCredentialResponse);
            }
            return null;
        }
    }

    public static final class b {

        @dza
        public List<i63> a = new ArrayList();

        @dza
        public List<u7> b = new ArrayList();

        @dza
        public List<lg0> c = new ArrayList();

        @k1b
        public jgd d;

        @dza
        public final b addAction(@dza u7 u7Var) {
            t08.checkNotNullParameter(u7Var, "action");
            this.b.add(u7Var);
            return this;
        }

        @dza
        public final b addAuthenticationAction(@dza lg0 lg0Var) {
            t08.checkNotNullParameter(lg0Var, "authenticationAction");
            this.c.add(lg0Var);
            return this;
        }

        @dza
        public final b addCredentialEntry(@dza i63 i63Var) {
            t08.checkNotNullParameter(i63Var, "entry");
            this.a.add(i63Var);
            return this;
        }

        @dza
        public final ow0 build() {
            return new ow0(d92.toList(this.a), d92.toList(this.b), d92.toList(this.c), this.d);
        }

        @dza
        public final b setActions(@dza List<u7> list) {
            t08.checkNotNullParameter(list, "actions");
            this.b = d92.toMutableList((Collection) list);
            return this;
        }

        @dza
        public final b setAuthenticationActions(@dza List<lg0> list) {
            t08.checkNotNullParameter(list, "authenticationEntries");
            this.c = d92.toMutableList((Collection) list);
            return this;
        }

        @dza
        public final b setCredentialEntries(@dza List<? extends i63> list) {
            t08.checkNotNullParameter(list, "entries");
            this.a = d92.toMutableList((Collection) list);
            return this;
        }

        @dza
        public final b setRemoteEntry(@k1b jgd jgdVar) {
            this.d = jgdVar;
            return this;
        }
    }

    public static final class c {
        public /* synthetic */ c(oo3 oo3Var) {
            this();
        }

        @lb8
        @dza
        public final Bundle asBundle(@dza ow0 ow0Var) {
            t08.checkNotNullParameter(ow0Var, "response");
            Bundle bundle = new Bundle();
            if (Build.VERSION.SDK_INT >= 34) {
                a.asBundle(bundle, ow0Var);
            }
            return bundle;
        }

        @lb8
        @k1b
        public final ow0 fromBundle(@dza Bundle bundle) {
            t08.checkNotNullParameter(bundle, "bundle");
            if (Build.VERSION.SDK_INT >= 34) {
                return a.fromBundle(bundle);
            }
            return null;
        }

        private c() {
        }
    }

    public ow0() {
        this(null, null, null, null, 15, null);
    }

    @lb8
    @dza
    public static final Bundle asBundle(@dza ow0 ow0Var) {
        return e.asBundle(ow0Var);
    }

    @lb8
    @k1b
    public static final ow0 fromBundle(@dza Bundle bundle) {
        return e.fromBundle(bundle);
    }

    @dza
    public final List<u7> getActions() {
        return this.b;
    }

    @dza
    public final List<lg0> getAuthenticationActions() {
        return this.c;
    }

    @dza
    public final List<i63> getCredentialEntries() {
        return this.a;
    }

    @k1b
    public final jgd getRemoteEntry() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ow0(@dza List<? extends i63> list, @dza List<u7> list2, @dza List<lg0> list3, @k1b jgd jgdVar) {
        t08.checkNotNullParameter(list, "credentialEntries");
        t08.checkNotNullParameter(list2, "actions");
        t08.checkNotNullParameter(list3, "authenticationActions");
        this.a = list;
        this.b = list2;
        this.c = list3;
        this.d = jgdVar;
    }

    public /* synthetic */ ow0(List list, List list2, List list3, jgd jgdVar, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? t82.emptyList() : list, (i & 2) != 0 ? t82.emptyList() : list2, (i & 4) != 0 ? t82.emptyList() : list3, (i & 8) != 0 ? null : jgdVar);
    }
}
