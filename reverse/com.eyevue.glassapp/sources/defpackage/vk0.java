package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@o55
public final class vk0 {

    @dza
    public static final a e = new a(null);
    public static final int f = 8;
    public static int g;

    @dza
    public final List<xk0> a;

    @k1b
    public ocd b;

    @k1b
    public final gm6<String, u1h> c;
    public final int d;

    @p9f({"SMAP\nAutofill.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Autofill.kt\nandroidx/compose/ui/autofill/AutofillNode$Companion\n+ 2 JvmActuals.jvm.kt\nandroidx/compose/ui/platform/JvmActuals_jvmKt\n*L\n1#1,105:1\n36#2:106\n*S KotlinDebug\n*F\n+ 1 Autofill.kt\nandroidx/compose/ui/autofill/AutofillNode$Companion\n*L\n82#1:106\n*E\n"})
    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final int generateId() {
            int i;
            synchronized (this) {
                a aVar = vk0.e;
                vk0.g++;
                i = vk0.g;
            }
            return i;
        }

        private a() {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public vk0(@dza List<? extends xk0> list, @k1b ocd ocdVar, @k1b gm6<? super String, u1h> gm6Var) {
        this.a = list;
        this.b = ocdVar;
        this.c = gm6Var;
        this.d = e.generateId();
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vk0)) {
            return false;
        }
        vk0 vk0Var = (vk0) obj;
        return t08.areEqual(this.a, vk0Var.a) && t08.areEqual(this.b, vk0Var.b) && this.c == vk0Var.c;
    }

    @dza
    public final List<xk0> getAutofillTypes() {
        return this.a;
    }

    @k1b
    public final ocd getBoundingBox() {
        return this.b;
    }

    public final int getId() {
        return this.d;
    }

    @k1b
    public final gm6<String, u1h> getOnFill() {
        return this.c;
    }

    public int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        ocd ocdVar = this.b;
        int iHashCode2 = (iHashCode + (ocdVar != null ? ocdVar.hashCode() : 0)) * 31;
        gm6<String, u1h> gm6Var = this.c;
        return iHashCode2 + (gm6Var != null ? gm6Var.hashCode() : 0);
    }

    public final void setBoundingBox(@k1b ocd ocdVar) {
        this.b = ocdVar;
    }

    public /* synthetic */ vk0(List list, ocd ocdVar, gm6 gm6Var, int i, oo3 oo3Var) {
        this((i & 1) != 0 ? t82.emptyList() : list, (i & 2) != 0 ? null : ocdVar, gm6Var);
    }
}
