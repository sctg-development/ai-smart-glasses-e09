package defpackage;

import java.util.Arrays;

/* JADX INFO: loaded from: classes7.dex */
public final class m98 {

    @dza
    public Object[] a = new Object[8];

    @dza
    public int[] b;
    public int c;

    public static final class a {

        @dza
        public static final a a = new a();

        private a() {
        }
    }

    public m98() {
        int[] iArr = new int[8];
        for (int i = 0; i < 8; i++) {
            iArr[i] = -1;
        }
        this.b = iArr;
        this.c = -1;
    }

    private final String prettyString(Object obj) {
        String serialName;
        hhe hheVar = obj instanceof hhe ? (hhe) obj : null;
        return (hheVar == null || (serialName = hheVar.getSerialName()) == null) ? String.valueOf(obj) : serialName;
    }

    private final void resize() {
        int i = this.c * 2;
        Object[] objArrCopyOf = Arrays.copyOf(this.a, i);
        t08.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
        this.a = objArrCopyOf;
        int[] iArrCopyOf = Arrays.copyOf(this.b, i);
        t08.checkNotNullExpressionValue(iArrCopyOf, "copyOf(...)");
        this.b = iArrCopyOf;
    }

    @dza
    public final String getPath() {
        StringBuilder sb = new StringBuilder();
        sb.append("$");
        int i = this.c + 1;
        for (int i2 = 0; i2 < i; i2++) {
            Object obj = this.a[i2];
            if (obj instanceof hhe) {
                hhe hheVar = (hhe) obj;
                if (!t08.areEqual(hheVar.getKind(), knf.b.a)) {
                    int i3 = this.b[i2];
                    if (i3 >= 0) {
                        sb.append(".");
                        sb.append(hheVar.getElementName(i3));
                    }
                } else if (this.b[i2] != -1) {
                    sb.append("[");
                    sb.append(this.b[i2]);
                    sb.append("]");
                }
            } else if (obj != a.a) {
                sb.append("[");
                sb.append("'");
                sb.append(obj);
                sb.append("'");
                sb.append("]");
            }
        }
        String string = sb.toString();
        t08.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    public final void popDescriptor() {
        int i = this.c;
        int[] iArr = this.b;
        if (iArr[i] == -2) {
            iArr[i] = -1;
            this.c = i - 1;
        }
        int i2 = this.c;
        if (i2 != -1) {
            this.c = i2 - 1;
        }
    }

    public final void pushDescriptor(@dza hhe hheVar) {
        t08.checkNotNullParameter(hheVar, "sd");
        int i = this.c + 1;
        this.c = i;
        if (i == this.a.length) {
            resize();
        }
        this.a[i] = hheVar;
    }

    public final void resetCurrentMapKey() {
        int[] iArr = this.b;
        int i = this.c;
        if (iArr[i] == -2) {
            this.a[i] = a.a;
        }
    }

    @dza
    public String toString() {
        return getPath();
    }

    public final void updateCurrentMapKey(@k1b Object obj) {
        int[] iArr = this.b;
        int i = this.c;
        if (iArr[i] != -2) {
            int i2 = i + 1;
            this.c = i2;
            if (i2 == this.a.length) {
                resize();
            }
        }
        Object[] objArr = this.a;
        int i3 = this.c;
        objArr[i3] = obj;
        this.b[i3] = -2;
    }

    public final void updateDescriptorIndex(int i) {
        this.b[this.c] = i;
    }
}
