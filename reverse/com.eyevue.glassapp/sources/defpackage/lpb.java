package defpackage;

import java.util.Arrays;
import java.util.NoSuchElementException;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/changelist/Operations\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,475:1\n294#1,7:490\n283#1:497\n294#1,7:498\n284#1,2:505\n294#1,7:507\n33#2,7:476\n50#2,7:483\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/changelist/Operations\n*L\n283#1:490,7\n307#1:497\n307#1:498,7\n307#1:505,2\n406#1:507,7\n146#1:476,7\n173#1:483,7\n*E\n"})
public final class lpb extends mpb {

    @dza
    public static final a j = new a(null);
    public static final int k = 8;
    public static final int l = 1024;
    public static final int m = 16;
    public int c;
    public int e;
    public int g;
    public int h;
    public int i;

    @dza
    public yob[] b = new yob[16];

    @dza
    public int[] d = new int[16];

    @dza
    public Object[] f = new Object[16];

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        private a() {
        }
    }

    public final class b implements cpb {
        public int a;
        public int b;
        public int c;

        public b() {
        }

        @Override // defpackage.cpb
        /* JADX INFO: renamed from: getInt-w8GmfQM */
        public int mo1074getIntw8GmfQM(int i) {
            return lpb.this.d[this.b + i];
        }

        @Override // defpackage.cpb
        /* JADX INFO: renamed from: getObject-31yXWZQ */
        public <T> T mo1075getObject31yXWZQ(int i) {
            return (T) lpb.this.f[this.c + i];
        }

        @dza
        public final yob getOperation() {
            yob yobVar = lpb.this.b[this.a];
            t08.checkNotNull(yobVar);
            return yobVar;
        }

        public final boolean next() {
            if (this.a >= lpb.this.c) {
                return false;
            }
            yob operation = getOperation();
            this.b += operation.getInts();
            this.c += operation.getObjects();
            int i = this.a + 1;
            this.a = i;
            return i < lpb.this.c;
        }
    }

    @db8
    @p9f({"SMAP\nOperations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/changelist/Operations$WriteScope\n+ 2 Preconditions.kt\nandroidx/compose/runtime/PreconditionsKt\n*L\n1#1,475:1\n50#2,7:476\n50#2,7:483\n*S KotlinDebug\n*F\n+ 1 Operations.kt\nandroidx/compose/runtime/changelist/Operations$WriteScope\n*L\n335#1:476,7\n344#1:483,7\n*E\n"})
    public static final class c {

        @dza
        public final lpb a;

        private /* synthetic */ c(lpb lpbVar) {
            this.a = lpbVar;
        }

        /* JADX INFO: renamed from: box-impl, reason: not valid java name */
        public static final /* synthetic */ c m3114boximpl(lpb lpbVar) {
            return new c(lpbVar);
        }

        @dza
        /* JADX INFO: renamed from: constructor-impl, reason: not valid java name */
        public static lpb m3115constructorimpl(@dza lpb lpbVar) {
            return lpbVar;
        }

        /* JADX INFO: renamed from: equals-impl, reason: not valid java name */
        public static boolean m3116equalsimpl(lpb lpbVar, Object obj) {
            return (obj instanceof c) && t08.areEqual(lpbVar, ((c) obj).m3123unboximpl());
        }

        /* JADX INFO: renamed from: equals-impl0, reason: not valid java name */
        public static final boolean m3117equalsimpl0(lpb lpbVar, lpb lpbVar2) {
            return t08.areEqual(lpbVar, lpbVar2);
        }

        @dza
        /* JADX INFO: renamed from: getOperation-impl, reason: not valid java name */
        public static final yob m3118getOperationimpl(lpb lpbVar) {
            return lpbVar.peekOperation();
        }

        /* JADX INFO: renamed from: hashCode-impl, reason: not valid java name */
        public static int m3119hashCodeimpl(lpb lpbVar) {
            return lpbVar.hashCode();
        }

        /* JADX INFO: renamed from: setInt-A6tL2VI, reason: not valid java name */
        public static final void m3120setIntA6tL2VI(lpb lpbVar, int i, int i2) {
            int i3 = 1 << i;
            if (!((lpbVar.h & i3) == 0)) {
                gqc.throwIllegalStateException("Already pushed argument " + m3118getOperationimpl(lpbVar).mo5465intParamNamew8GmfQM(i));
            }
            lpbVar.h |= i3;
            lpbVar.d[lpbVar.m3112topIntIndexOfw8GmfQM(i)] = i2;
        }

        /* JADX INFO: renamed from: setObject-DKhxnng, reason: not valid java name */
        public static final <T> void m3121setObjectDKhxnng(lpb lpbVar, int i, T t) {
            int i2 = 1 << i;
            if (!((lpbVar.i & i2) == 0)) {
                gqc.throwIllegalStateException("Already pushed argument " + m3118getOperationimpl(lpbVar).mo5466objectParamName31yXWZQ(i));
            }
            lpbVar.i |= i2;
            lpbVar.f[lpbVar.m3113topObjectIndexOf31yXWZQ(i)] = t;
        }

        /* JADX INFO: renamed from: toString-impl, reason: not valid java name */
        public static String m3122toStringimpl(lpb lpbVar) {
            return "WriteScope(stack=" + lpbVar + ')';
        }

        public boolean equals(Object obj) {
            return m3116equalsimpl(this.a, obj);
        }

        public int hashCode() {
            return m3119hashCodeimpl(this.a);
        }

        public String toString() {
            return m3122toStringimpl(this.a);
        }

        /* JADX INFO: renamed from: unbox-impl, reason: not valid java name */
        public final /* synthetic */ lpb m3123unboximpl() {
            return this.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    public static final class d<T> extends ah8 implements gm6<T, CharSequence> {
        public final /* synthetic */ String b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(String str) {
            super(1);
            this.b = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.gm6
        @dza
        public final CharSequence invoke(T t) {
            return lpb.this.formatOpArgumentToString(t, this.b);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int createExpectedArgMask(int i) {
        if (i == 0) {
            return 0;
        }
        return (-1) >>> (32 - i);
    }

    private final String currentOpToDebugString(b bVar, String str) {
        yob operation = bVar.getOperation();
        if (operation.getInts() == 0 && operation.getObjects() == 0) {
            return operation.getName();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(operation.getName());
        sb.append('(');
        String strIndent = indent(str);
        int ints = operation.getInts();
        boolean z = true;
        for (int i = 0; i < ints; i++) {
            int iM5504constructorimpl = yob.q.m5504constructorimpl(i);
            String strMo5465intParamNamew8GmfQM = operation.mo5465intParamNamew8GmfQM(iM5504constructorimpl);
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append('\n');
            t08.checkNotNullExpressionValue(sb, "append('\\n')");
            sb.append(strIndent);
            sb.append(strMo5465intParamNamew8GmfQM);
            sb.append(" = ");
            sb.append(bVar.mo1074getIntw8GmfQM(iM5504constructorimpl));
        }
        int objects = operation.getObjects();
        for (int i2 = 0; i2 < objects; i2++) {
            int iM5515constructorimpl = yob.t.m5515constructorimpl(i2);
            String strMo5466objectParamName31yXWZQ = operation.mo5466objectParamName31yXWZQ(iM5515constructorimpl);
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append('\n');
            t08.checkNotNullExpressionValue(sb, "append('\\n')");
            sb.append(strIndent);
            sb.append(strMo5466objectParamName31yXWZQ);
            sb.append(" = ");
            sb.append(formatOpArgumentToString(bVar.mo1075getObject31yXWZQ(iM5515constructorimpl), strIndent));
        }
        sb.append('\n');
        t08.checkNotNullExpressionValue(sb, "append('\\n')");
        sb.append(str);
        sb.append(wja.d);
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    private final int determineNewSize(int i, int i2) {
        return y6d.coerceAtLeast(i + y6d.coerceAtMost(i, 1024), i2);
    }

    private final void ensureIntArgsSizeAtLeast(int i) {
        int[] iArr = this.d;
        int length = iArr.length;
        if (i > length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, determineNewSize(length, i));
            t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.d = iArrCopyOf;
        }
    }

    private final void ensureObjectArgsSizeAtLeast(int i) {
        Object[] objArr = this.f;
        int length = objArr.length;
        if (i > length) {
            Object[] objArrCopyOf = Arrays.copyOf(objArr, determineNewSize(length, i));
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.f = objArrCopyOf;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String formatOpArgumentToString(Object obj, String str) {
        if (obj == null) {
            return "null";
        }
        if (obj instanceof Object[]) {
            return toCollectionString(a80.asIterable((Object[]) obj), str);
        }
        if (obj instanceof int[]) {
            return toCollectionString(a80.asIterable((int[]) obj), str);
        }
        if (obj instanceof long[]) {
            return toCollectionString(a80.asIterable((long[]) obj), str);
        }
        if (obj instanceof float[]) {
            return toCollectionString(a80.asIterable((float[]) obj), str);
        }
        if (obj instanceof double[]) {
            return toCollectionString(a80.asIterable((double[]) obj), str);
        }
        if (obj instanceof Iterable) {
            return toCollectionString((Iterable) obj, str);
        }
        return obj instanceof mpb ? ((mpb) obj).toDebugString(str) : obj.toString();
    }

    private final String indent(String str) {
        return str + x88.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final yob peekOperation() {
        yob yobVar = this.b[this.c - 1];
        t08.checkNotNull(yobVar);
        return yobVar;
    }

    private final <T> String toCollectionString(Iterable<? extends T> iterable, String str) {
        return d92.joinToString$default(iterable, ", ", "[", "]", 0, null, new d(str), 24, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: topIntIndexOf-w8GmfQM, reason: not valid java name */
    public final int m3112topIntIndexOfw8GmfQM(int i) {
        return (this.e - peekOperation().getInts()) + i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: topObjectIndexOf-31yXWZQ, reason: not valid java name */
    public final int m3113topObjectIndexOf31yXWZQ(int i) {
        return (this.g - peekOperation().getObjects()) + i;
    }

    public final void clear() {
        this.c = 0;
        this.e = 0;
        q70.fill(this.f, (Object) null, 0, this.g);
        this.g = 0;
    }

    public final void drain(@dza gm6<? super b, u1h> gm6Var) {
        if (isNotEmpty()) {
            b bVar = new b();
            do {
                gm6Var.invoke(bVar);
            } while (bVar.next());
        }
        clear();
    }

    public final void executeAndFlushAllPendingOperations(@dza l40<?> l40Var, @dza g5f g5fVar, @dza bgd bgdVar) {
        if (isNotEmpty()) {
            b bVar = new b();
            do {
                bVar.getOperation().execute(bVar, l40Var, g5fVar, bgdVar);
            } while (bVar.next());
        }
        clear();
    }

    public final void forEach(@dza gm6<? super b, u1h> gm6Var) {
        if (isNotEmpty()) {
            b bVar = new b();
            do {
                gm6Var.invoke(bVar);
            } while (bVar.next());
        }
    }

    public final int getSize() {
        return this.c;
    }

    public final boolean isEmpty() {
        return getSize() == 0;
    }

    public final boolean isNotEmpty() {
        return getSize() != 0;
    }

    public final void pop() {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
        }
        yob[] yobVarArr = this.b;
        int i = this.c - 1;
        this.c = i;
        yob yobVar = yobVarArr[i];
        t08.checkNotNull(yobVar);
        this.b[this.c] = null;
        int objects = yobVar.getObjects();
        for (int i2 = 0; i2 < objects; i2++) {
            Object[] objArr = this.f;
            int i3 = this.g - 1;
            this.g = i3;
            objArr[i3] = null;
        }
        int ints = yobVar.getInts();
        for (int i4 = 0; i4 < ints; i4++) {
            int[] iArr = this.d;
            int i5 = this.e - 1;
            this.e = i5;
            iArr[i5] = 0;
        }
    }

    public final void popInto(@dza lpb lpbVar) {
        if (isEmpty()) {
            throw new NoSuchElementException("Cannot pop(), because the stack is empty.");
        }
        yob[] yobVarArr = this.b;
        int i = this.c - 1;
        this.c = i;
        yob yobVar = yobVarArr[i];
        t08.checkNotNull(yobVar);
        this.b[this.c] = null;
        lpbVar.pushOp(yobVar);
        int i2 = this.g;
        int i3 = lpbVar.g;
        int objects = yobVar.getObjects();
        for (int i4 = 0; i4 < objects; i4++) {
            i3--;
            i2--;
            Object[] objArr = lpbVar.f;
            Object[] objArr2 = this.f;
            objArr[i3] = objArr2[i2];
            objArr2[i2] = null;
        }
        int i5 = this.e;
        int i6 = lpbVar.e;
        int ints = yobVar.getInts();
        for (int i7 = 0; i7 < ints; i7++) {
            i6--;
            i5--;
            int[] iArr = lpbVar.d;
            int[] iArr2 = this.d;
            iArr[i6] = iArr2[i5];
            iArr2[i5] = 0;
        }
        this.g -= yobVar.getObjects();
        this.e -= yobVar.getInts();
    }

    public final void push(@dza yob yobVar) {
        if (!(yobVar.getInts() == 0 && yobVar.getObjects() == 0)) {
            gqc.throwIllegalArgumentException("Cannot push " + yobVar + " without arguments because it expects " + yobVar.getInts() + " ints and " + yobVar.getObjects() + " objects.");
        }
        pushOp(yobVar);
    }

    @nx7
    public final void pushOp(@dza yob yobVar) {
        this.h = 0;
        this.i = 0;
        int i = this.c;
        if (i == this.b.length) {
            Object[] objArrCopyOf = Arrays.copyOf(this.b, this.c + y6d.coerceAtMost(i, 1024));
            t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.b = (yob[]) objArrCopyOf;
        }
        ensureIntArgsSizeAtLeast(this.e + yobVar.getInts());
        ensureObjectArgsSizeAtLeast(this.g + yobVar.getObjects());
        yob[] yobVarArr = this.b;
        int i2 = this.c;
        this.c = i2 + 1;
        yobVarArr[i2] = yobVar;
        this.e += yobVar.getInts();
        this.g += yobVar.getObjects();
    }

    @Override // defpackage.mpb
    @dza
    public String toDebugString(@dza String str) {
        StringBuilder sb = new StringBuilder();
        if (isNotEmpty()) {
            b bVar = new b();
            int i = 1;
            while (true) {
                sb.append(str);
                int i2 = i + 1;
                sb.append(i);
                sb.append(". ");
                sb.append(currentOpToDebugString(bVar, str));
                t08.checkNotNullExpressionValue(sb, "append(value)");
                sb.append('\n');
                t08.checkNotNullExpressionValue(sb, "append('\\n')");
                if (!bVar.next()) {
                    break;
                }
                i = i2;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    @qz3(message = "toString() will return the default implementation from Any. Did you mean to use toDebugString()?", replaceWith = @bkd(expression = "toDebugString()", imports = {}))
    @dza
    public String toString() {
        return super.toString();
    }

    public final void push(@dza yob yobVar, @dza gm6<? super c, u1h> gm6Var) {
        pushOp(yobVar);
        gm6Var.invoke(c.m3114boximpl(c.m3115constructorimpl(this)));
        if (this.h == createExpectedArgMask(yobVar.getInts()) && this.i == createExpectedArgMask(yobVar.getObjects())) {
            return;
        }
        StringBuilder sb = new StringBuilder();
        int ints = yobVar.getInts();
        int i = 0;
        for (int i2 = 0; i2 < ints; i2++) {
            if (((1 << i2) & this.h) != 0) {
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(yobVar.mo5465intParamNamew8GmfQM(yob.q.m5504constructorimpl(i2)));
                i++;
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "StringBuilder().apply(builderAction).toString()");
        StringBuilder sb2 = new StringBuilder();
        int objects = yobVar.getObjects();
        int i3 = 0;
        for (int i4 = 0; i4 < objects; i4++) {
            if (((1 << i4) & this.i) != 0) {
                if (i > 0) {
                    sb2.append(", ");
                }
                sb2.append(yobVar.mo5466objectParamName31yXWZQ(yob.t.m5515constructorimpl(i4)));
                i3++;
            }
        }
        String string2 = sb2.toString();
        t08.checkNotNullExpressionValue(string2, "StringBuilder().apply(builderAction).toString()");
        gqc.throwIllegalStateException("Error while pushing " + yobVar + ". Not all arguments were provided. Missing " + i + " int arguments (" + string + ") and " + i3 + " object arguments (" + string2 + ").");
    }
}
