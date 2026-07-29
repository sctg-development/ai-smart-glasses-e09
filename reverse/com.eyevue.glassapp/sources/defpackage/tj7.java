package defpackage;

/* JADX INFO: loaded from: classes.dex */
@bk7
public final class tj7 {
    public static final int i = 0;
    public final boolean a;
    public final int b;
    public final boolean c;
    public final int d;
    public final int e;

    @k1b
    public final zfc f;

    @dza
    public final r19 g;

    @dza
    public static final a h = new a(null);

    @dza
    public static final tj7 j = new tj7(false, 0, false, 0, 0, null, null, 127, null);

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final tj7 getDefault() {
            return tj7.j;
        }

        private a() {
        }
    }

    @qz3(level = uz3.HIDDEN, message = "Please use the new constructor that takes optional platformImeOptions parameter.")
    public /* synthetic */ tj7(boolean z, int i2, boolean z2, int i3, int i4, oo3 oo3Var) {
        this(z, i2, z2, i3, i4);
    }

    /* JADX INFO: renamed from: copy-YTHSh70$default, reason: not valid java name */
    public static /* synthetic */ tj7 m4496copyYTHSh70$default(tj7 tj7Var, boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = tj7Var.a;
        }
        if ((i5 & 2) != 0) {
            i2 = tj7Var.b;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            z2 = tj7Var.c;
        }
        boolean z3 = z2;
        if ((i5 & 8) != 0) {
            i3 = tj7Var.d;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            i4 = tj7Var.e;
        }
        int i8 = i4;
        if ((i5 & 32) != 0) {
            zfcVar = tj7Var.f;
        }
        return tj7Var.m4499copyYTHSh70(z, i6, z3, i7, i8, zfcVar);
    }

    /* JADX INFO: renamed from: copy-uxg59PA$default, reason: not valid java name */
    public static /* synthetic */ tj7 m4497copyuxg59PA$default(tj7 tj7Var, boolean z, int i2, boolean z2, int i3, int i4, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = tj7Var.a;
        }
        if ((i5 & 2) != 0) {
            i2 = tj7Var.b;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            z2 = tj7Var.c;
        }
        boolean z3 = z2;
        if ((i5 & 8) != 0) {
            i3 = tj7Var.d;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            i4 = tj7Var.e;
        }
        return tj7Var.m4500copyuxg59PA(z, i6, z3, i7, i4);
    }

    /* JADX INFO: renamed from: copy-wBHncE4$default, reason: not valid java name */
    public static /* synthetic */ tj7 m4498copywBHncE4$default(tj7 tj7Var, boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar, r19 r19Var, int i5, Object obj) {
        if ((i5 & 1) != 0) {
            z = tj7Var.a;
        }
        if ((i5 & 2) != 0) {
            i2 = tj7Var.b;
        }
        int i6 = i2;
        if ((i5 & 4) != 0) {
            z2 = tj7Var.c;
        }
        boolean z3 = z2;
        if ((i5 & 8) != 0) {
            i3 = tj7Var.d;
        }
        int i7 = i3;
        if ((i5 & 16) != 0) {
            i4 = tj7Var.e;
        }
        int i8 = i4;
        if ((i5 & 32) != 0) {
            zfcVar = tj7Var.f;
        }
        zfc zfcVar2 = zfcVar;
        if ((i5 & 64) != 0) {
            r19Var = tj7Var.g;
        }
        return tj7Var.m4501copywBHncE4(z, i6, z3, i7, i8, zfcVar2, r19Var);
    }

    @qz3(level = uz3.HIDDEN, message = "Please use the new copy function that takes optional hintLocales parameter.")
    /* JADX INFO: renamed from: copy-YTHSh70, reason: not valid java name */
    public final /* synthetic */ tj7 m4499copyYTHSh70(boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar) {
        return new tj7(z, i2, z2, i3, i4, zfcVar, this.g, (oo3) null);
    }

    @qz3(level = uz3.HIDDEN, message = "Please use the new copy function that takes optional platformImeOptions parameter.")
    /* JADX INFO: renamed from: copy-uxg59PA, reason: not valid java name */
    public final /* synthetic */ tj7 m4500copyuxg59PA(boolean z, int i2, boolean z2, int i3, int i4) {
        return new tj7(z, i2, z2, i3, i4, this.f, this.g, (oo3) null);
    }

    @dza
    /* JADX INFO: renamed from: copy-wBHncE4, reason: not valid java name */
    public final tj7 m4501copywBHncE4(boolean z, int i2, boolean z2, int i3, int i4, @k1b zfc zfcVar, @dza r19 r19Var) {
        return new tj7(z, i2, z2, i3, i4, zfcVar, r19Var, (oo3) null);
    }

    public boolean equals(@k1b Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tj7)) {
            return false;
        }
        tj7 tj7Var = (tj7) obj;
        return this.a == tj7Var.a && df8.m1307equalsimpl0(this.b, tj7Var.b) && this.c == tj7Var.c && ff8.m1795equalsimpl0(this.d, tj7Var.d) && sj7.m4345equalsimpl0(this.e, tj7Var.e) && t08.areEqual(this.f, tj7Var.f) && t08.areEqual(this.g, tj7Var.g);
    }

    public final boolean getAutoCorrect() {
        return this.c;
    }

    /* JADX INFO: renamed from: getCapitalization-IUNYP9k, reason: not valid java name */
    public final int m4502getCapitalizationIUNYP9k() {
        return this.b;
    }

    @dza
    public final r19 getHintLocales() {
        return this.g;
    }

    /* JADX INFO: renamed from: getImeAction-eUduSuo, reason: not valid java name */
    public final int m4503getImeActioneUduSuo() {
        return this.e;
    }

    /* JADX INFO: renamed from: getKeyboardType-PjHm6EE, reason: not valid java name */
    public final int m4504getKeyboardTypePjHm6EE() {
        return this.d;
    }

    @k1b
    public final zfc getPlatformImeOptions() {
        return this.f;
    }

    public final boolean getSingleLine() {
        return this.a;
    }

    public int hashCode() {
        int iHashCode = ((((((((Boolean.hashCode(this.a) * 31) + df8.m1308hashCodeimpl(this.b)) * 31) + Boolean.hashCode(this.c)) * 31) + ff8.m1796hashCodeimpl(this.d)) * 31) + sj7.m4346hashCodeimpl(this.e)) * 31;
        zfc zfcVar = this.f;
        return ((iHashCode + (zfcVar != null ? zfcVar.hashCode() : 0)) * 31) + this.g.hashCode();
    }

    @dza
    public String toString() {
        return "ImeOptions(singleLine=" + this.a + ", capitalization=" + ((Object) df8.m1309toStringimpl(this.b)) + ", autoCorrect=" + this.c + ", keyboardType=" + ((Object) ff8.m1797toStringimpl(this.d)) + ", imeAction=" + ((Object) sj7.m4347toStringimpl(this.e)) + ", platformImeOptions=" + this.f + ", hintLocales=" + this.g + ')';
    }

    @qz3(level = uz3.HIDDEN, message = "Please use the new constructor that takes optional hintLocales parameter.")
    public /* synthetic */ tj7(boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar, oo3 oo3Var) {
        this(z, i2, z2, i3, i4, zfcVar);
    }

    public /* synthetic */ tj7(boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar, r19 r19Var, oo3 oo3Var) {
        this(z, i2, z2, i3, i4, zfcVar, r19Var);
    }

    private tj7(boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar, r19 r19Var) {
        this.a = z;
        this.b = i2;
        this.c = z2;
        this.d = i3;
        this.e = i4;
        this.f = zfcVar;
        this.g = r19Var;
    }

    public /* synthetic */ tj7(boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar, r19 r19Var, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? df8.b.m1317getNoneIUNYP9k() : i2, (i5 & 4) != 0 ? true : z2, (i5 & 8) != 0 ? ff8.b.m1816getTextPjHm6EE() : i3, (i5 & 16) != 0 ? sj7.b.m4358getDefaulteUduSuo() : i4, (i5 & 32) != 0 ? null : zfcVar, (i5 & 64) != 0 ? r19.c.getEmpty() : r19Var, (oo3) null);
    }

    public /* synthetic */ tj7(boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? df8.b.m1317getNoneIUNYP9k() : i2, (i5 & 4) != 0 ? true : z2, (i5 & 8) != 0 ? ff8.b.m1816getTextPjHm6EE() : i3, (i5 & 16) != 0 ? sj7.b.m4358getDefaulteUduSuo() : i4, (i5 & 32) != 0 ? null : zfcVar, (oo3) null);
    }

    private tj7(boolean z, int i2, boolean z2, int i3, int i4, zfc zfcVar) {
        this(z, i2, z2, i3, i4, zfcVar, r19.c.getEmpty(), (oo3) null);
    }

    public /* synthetic */ tj7(boolean z, int i2, boolean z2, int i3, int i4, int i5, oo3 oo3Var) {
        this((i5 & 1) != 0 ? false : z, (i5 & 2) != 0 ? df8.b.m1317getNoneIUNYP9k() : i2, (i5 & 4) != 0 ? true : z2, (i5 & 8) != 0 ? ff8.b.m1816getTextPjHm6EE() : i3, (i5 & 16) != 0 ? sj7.b.m4358getDefaulteUduSuo() : i4, (oo3) null);
    }

    private tj7(boolean z, int i2, boolean z2, int i3, int i4) {
        this(z, i2, z2, i3, i4, null, null, 64, null);
    }
}
