package defpackage;

import android.R;

/* JADX INFO: loaded from: classes.dex */
public enum eba {
    Copy(0),
    Paste(1),
    Cut(2),
    SelectAll(3);

    public final int a;
    public final int b;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[eba.values().length];
            try {
                iArr[eba.Copy.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[eba.Paste.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[eba.Cut.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[eba.SelectAll.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    eba(int i) {
        this.a = i;
        this.b = i;
    }

    public final int getId() {
        return this.a;
    }

    public final int getOrder() {
        return this.b;
    }

    public final int getTitleResource() {
        int i = a.a[ordinal()];
        if (i == 1) {
            return R.string.copy;
        }
        if (i == 2) {
            return R.string.paste;
        }
        if (i == 3) {
            return R.string.cut;
        }
        if (i == 4) {
            return R.string.selectAll;
        }
        throw new ixa();
    }
}
