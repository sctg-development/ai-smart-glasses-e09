package defpackage;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.text.Layout;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import java.io.ByteArrayOutputStream;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Objects;

/* JADX INFO: loaded from: classes3.dex */
public final class d93 {
    public static final int A = 0;
    public static final int B = 1;
    public static final int C = 2;
    public static final int D = 1;
    public static final int E = 2;
    public static final float t = -3.4028235E38f;
    public static final int u = Integer.MIN_VALUE;
    public static final int v = 0;
    public static final int w = 1;
    public static final int x = 2;
    public static final int y = 0;
    public static final int z = 1;

    @l1b
    public final CharSequence a;

    @l1b
    public final Layout.Alignment b;

    @l1b
    public final Layout.Alignment c;

    @l1b
    public final Bitmap d;
    public final float e;
    public final int f;
    public final int g;
    public final float h;
    public final int i;
    public final float j;
    public final float k;
    public final boolean l;
    public final int m;
    public final int n;
    public final float o;
    public final int p;
    public final float q;

    @f4h
    public final int r;

    @Deprecated
    public static final d93 s = new c().setText("").build();
    public static final String F = x8h.intToStringMaxRadix(0);
    public static final String G = x8h.intToStringMaxRadix(17);
    public static final String H = x8h.intToStringMaxRadix(1);
    public static final String I = x8h.intToStringMaxRadix(2);
    public static final String J = x8h.intToStringMaxRadix(3);
    public static final String K = x8h.intToStringMaxRadix(18);
    public static final String L = x8h.intToStringMaxRadix(4);
    public static final String M = x8h.intToStringMaxRadix(5);
    public static final String N = x8h.intToStringMaxRadix(6);
    public static final String O = x8h.intToStringMaxRadix(7);
    public static final String P = x8h.intToStringMaxRadix(8);
    public static final String Q = x8h.intToStringMaxRadix(9);
    public static final String R = x8h.intToStringMaxRadix(10);
    public static final String S = x8h.intToStringMaxRadix(11);
    public static final String T = x8h.intToStringMaxRadix(12);
    public static final String U = x8h.intToStringMaxRadix(13);
    public static final String V = x8h.intToStringMaxRadix(14);
    public static final String W = x8h.intToStringMaxRadix(15);
    public static final String X = x8h.intToStringMaxRadix(16);
    public static final String Y = x8h.intToStringMaxRadix(19);

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface b {
    }

    @f4h
    public static final class c {

        @l1b
        public CharSequence a;

        @l1b
        public Bitmap b;

        @l1b
        public Layout.Alignment c;

        @l1b
        public Layout.Alignment d;
        public float e;
        public int f;
        public int g;
        public float h;
        public int i;
        public int j;
        public float k;
        public float l;
        public float m;
        public boolean n;

        @m92
        public int o;
        public int p;
        public float q;
        public int r;

        public d93 build() {
            return new d93(this.a, this.c, this.d, this.b, this.e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r);
        }

        @vn1
        public c clearWindowColor() {
            this.n = false;
            return this;
        }

        @r1d
        @l1b
        public Bitmap getBitmap() {
            return this.b;
        }

        @r1d
        public float getBitmapHeight() {
            return this.m;
        }

        @r1d
        public float getLine() {
            return this.e;
        }

        @r1d
        public int getLineAnchor() {
            return this.g;
        }

        @r1d
        public int getLineType() {
            return this.f;
        }

        @r1d
        public float getPosition() {
            return this.h;
        }

        @r1d
        public int getPositionAnchor() {
            return this.i;
        }

        @r1d
        public float getSize() {
            return this.l;
        }

        @r1d
        @l1b
        public CharSequence getText() {
            return this.a;
        }

        @r1d
        @l1b
        public Layout.Alignment getTextAlignment() {
            return this.c;
        }

        @r1d
        public float getTextSize() {
            return this.k;
        }

        @r1d
        public int getTextSizeType() {
            return this.j;
        }

        @r1d
        public int getVerticalType() {
            return this.p;
        }

        @m92
        @r1d
        public int getWindowColor() {
            return this.o;
        }

        @r1d
        public int getZIndex() {
            return this.r;
        }

        public boolean isWindowColorSet() {
            return this.n;
        }

        @vn1
        public c setBitmap(Bitmap bitmap) {
            this.b = bitmap;
            this.a = null;
            return this;
        }

        @vn1
        public c setBitmapHeight(float f) {
            this.m = f;
            return this;
        }

        @vn1
        public c setLine(float f, int i) {
            this.e = f;
            this.f = i;
            return this;
        }

        @vn1
        public c setLineAnchor(int i) {
            this.g = i;
            return this;
        }

        @vn1
        public c setMultiRowAlignment(@l1b Layout.Alignment alignment) {
            this.d = alignment;
            return this;
        }

        @vn1
        public c setPosition(float f) {
            this.h = f;
            return this;
        }

        @vn1
        public c setPositionAnchor(int i) {
            this.i = i;
            return this;
        }

        @vn1
        public c setShearDegrees(float f) {
            this.q = f;
            return this;
        }

        @vn1
        public c setSize(float f) {
            this.l = f;
            return this;
        }

        @vn1
        public c setText(CharSequence charSequence) {
            this.a = charSequence;
            this.b = null;
            return this;
        }

        @vn1
        public c setTextAlignment(@l1b Layout.Alignment alignment) {
            this.c = alignment;
            return this;
        }

        @vn1
        public c setTextSize(float f, int i) {
            this.k = f;
            this.j = i;
            return this;
        }

        @vn1
        public c setVerticalType(int i) {
            this.p = i;
            return this;
        }

        @vn1
        public c setWindowColor(@m92 int i) {
            this.o = i;
            this.n = true;
            return this;
        }

        @vn1
        public c setZIndex(int i) {
            this.r = i;
            return this;
        }

        public c() {
            this.a = null;
            this.b = null;
            this.c = null;
            this.d = null;
            this.e = -3.4028235E38f;
            this.f = Integer.MIN_VALUE;
            this.g = Integer.MIN_VALUE;
            this.h = -3.4028235E38f;
            this.i = Integer.MIN_VALUE;
            this.j = Integer.MIN_VALUE;
            this.k = -3.4028235E38f;
            this.l = -3.4028235E38f;
            this.m = -3.4028235E38f;
            this.n = false;
            this.o = -16777216;
            this.p = Integer.MIN_VALUE;
        }

        private c(d93 d93Var) {
            this.a = d93Var.a;
            this.b = d93Var.d;
            this.c = d93Var.b;
            this.d = d93Var.c;
            this.e = d93Var.e;
            this.f = d93Var.f;
            this.g = d93Var.g;
            this.h = d93Var.h;
            this.i = d93Var.i;
            this.j = d93Var.n;
            this.k = d93Var.o;
            this.l = d93Var.j;
            this.m = d93Var.k;
            this.n = d93Var.l;
            this.o = d93Var.m;
            this.p = d93Var.p;
            this.q = d93Var.q;
            this.r = d93Var.r;
        }
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface d {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface e {
    }

    @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
    @Documented
    @Retention(RetentionPolicy.SOURCE)
    public @interface f {
    }

    @f4h
    public static d93 fromBundle(Bundle bundle) {
        c cVar = new c();
        CharSequence charSequence = bundle.getCharSequence(F);
        if (charSequence != null) {
            cVar.setText(charSequence);
            ArrayList parcelableArrayList = bundle.getParcelableArrayList(G);
            if (parcelableArrayList != null) {
                SpannableString spannableStringValueOf = SpannableString.valueOf(charSequence);
                Iterator it = parcelableArrayList.iterator();
                while (it.hasNext()) {
                    vc3.unbundleAndApplyCustomSpan((Bundle) it.next(), spannableStringValueOf);
                }
                cVar.setText(spannableStringValueOf);
            }
        }
        Layout.Alignment alignment = (Layout.Alignment) bundle.getSerializable(H);
        if (alignment != null) {
            cVar.setTextAlignment(alignment);
        }
        Layout.Alignment alignment2 = (Layout.Alignment) bundle.getSerializable(I);
        if (alignment2 != null) {
            cVar.setMultiRowAlignment(alignment2);
        }
        Bitmap bitmap = (Bitmap) bundle.getParcelable(J);
        if (bitmap != null) {
            cVar.setBitmap(bitmap);
        } else {
            byte[] byteArray = bundle.getByteArray(K);
            if (byteArray != null) {
                cVar.setBitmap(BitmapFactory.decodeByteArray(byteArray, 0, byteArray.length));
            }
        }
        String str = L;
        if (bundle.containsKey(str)) {
            String str2 = M;
            if (bundle.containsKey(str2)) {
                cVar.setLine(bundle.getFloat(str), bundle.getInt(str2));
            }
        }
        String str3 = N;
        if (bundle.containsKey(str3)) {
            cVar.setLineAnchor(bundle.getInt(str3));
        }
        String str4 = O;
        if (bundle.containsKey(str4)) {
            cVar.setPosition(bundle.getFloat(str4));
        }
        String str5 = P;
        if (bundle.containsKey(str5)) {
            cVar.setPositionAnchor(bundle.getInt(str5));
        }
        String str6 = R;
        if (bundle.containsKey(str6)) {
            String str7 = Q;
            if (bundle.containsKey(str7)) {
                cVar.setTextSize(bundle.getFloat(str6), bundle.getInt(str7));
            }
        }
        String str8 = S;
        if (bundle.containsKey(str8)) {
            cVar.setSize(bundle.getFloat(str8));
        }
        String str9 = T;
        if (bundle.containsKey(str9)) {
            cVar.setBitmapHeight(bundle.getFloat(str9));
        }
        String str10 = U;
        if (bundle.containsKey(str10)) {
            cVar.setWindowColor(bundle.getInt(str10));
        }
        if (!bundle.getBoolean(V, false)) {
            cVar.clearWindowColor();
        }
        String str11 = W;
        if (bundle.containsKey(str11)) {
            cVar.setVerticalType(bundle.getInt(str11));
        }
        String str12 = X;
        if (bundle.containsKey(str12)) {
            cVar.setShearDegrees(bundle.getFloat(str12));
        }
        String str13 = Y;
        if (bundle.containsKey(str13)) {
            cVar.setZIndex(bundle.getInt(str13));
        }
        return cVar.build();
    }

    private Bundle toBundleWithoutBitmap() {
        Bundle bundle = new Bundle();
        CharSequence charSequence = this.a;
        if (charSequence != null) {
            bundle.putCharSequence(F, charSequence);
            CharSequence charSequence2 = this.a;
            if (charSequence2 instanceof Spanned) {
                ArrayList<Bundle> arrayListBundleCustomSpans = vc3.bundleCustomSpans((Spanned) charSequence2);
                if (!arrayListBundleCustomSpans.isEmpty()) {
                    bundle.putParcelableArrayList(G, arrayListBundleCustomSpans);
                }
            }
        }
        bundle.putSerializable(H, this.b);
        bundle.putSerializable(I, this.c);
        bundle.putFloat(L, this.e);
        bundle.putInt(M, this.f);
        bundle.putInt(N, this.g);
        bundle.putFloat(O, this.h);
        bundle.putInt(P, this.i);
        bundle.putInt(Q, this.n);
        bundle.putFloat(R, this.o);
        bundle.putFloat(S, this.j);
        bundle.putFloat(T, this.k);
        bundle.putBoolean(V, this.l);
        bundle.putInt(U, this.m);
        bundle.putInt(W, this.p);
        bundle.putFloat(X, this.q);
        bundle.putInt(Y, this.r);
        return bundle;
    }

    @f4h
    public c buildUpon() {
        return new c();
    }

    public boolean equals(@l1b Object obj) {
        Bitmap bitmap;
        Bitmap bitmap2;
        if (this == obj) {
            return true;
        }
        if (obj == null || d93.class != obj.getClass()) {
            return false;
        }
        d93 d93Var = (d93) obj;
        return TextUtils.equals(this.a, d93Var.a) && this.b == d93Var.b && this.c == d93Var.c && ((bitmap = this.d) != null ? !((bitmap2 = d93Var.d) == null || !bitmap.sameAs(bitmap2)) : d93Var.d == null) && this.e == d93Var.e && this.f == d93Var.f && this.g == d93Var.g && this.h == d93Var.h && this.i == d93Var.i && this.j == d93Var.j && this.k == d93Var.k && this.l == d93Var.l && this.m == d93Var.m && this.n == d93Var.n && this.o == d93Var.o && this.p == d93Var.p && this.q == d93Var.q && this.r == d93Var.r;
    }

    public int hashCode() {
        return Objects.hash(this.a, this.b, this.c, this.d, Float.valueOf(this.e), Integer.valueOf(this.f), Integer.valueOf(this.g), Float.valueOf(this.h), Integer.valueOf(this.i), Float.valueOf(this.j), Float.valueOf(this.k), Boolean.valueOf(this.l), Integer.valueOf(this.m), Integer.valueOf(this.n), Float.valueOf(this.o), Integer.valueOf(this.p), Float.valueOf(this.q), Integer.valueOf(this.r));
    }

    @f4h
    public Bundle toBinderBasedBundle() {
        Bundle bundleWithoutBitmap = toBundleWithoutBitmap();
        Bitmap bitmap = this.d;
        if (bitmap != null) {
            bundleWithoutBitmap.putParcelable(J, bitmap);
        }
        return bundleWithoutBitmap;
    }

    @f4h
    @Deprecated
    public Bundle toBundle() {
        return toBinderBasedBundle();
    }

    @f4h
    public Bundle toSerializableBundle() {
        Bundle bundleWithoutBitmap = toBundleWithoutBitmap();
        if (this.d != null) {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            r80.checkState(this.d.compress(Bitmap.CompressFormat.PNG, 0, byteArrayOutputStream));
            bundleWithoutBitmap.putByteArray(K, byteArrayOutputStream.toByteArray());
        }
        return bundleWithoutBitmap;
    }

    private d93(@l1b CharSequence charSequence, @l1b Layout.Alignment alignment, @l1b Layout.Alignment alignment2, @l1b Bitmap bitmap, float f2, int i, int i2, float f3, int i3, int i4, float f4, float f5, float f6, boolean z2, int i5, int i6, float f7, int i7) {
        if (charSequence == null) {
            r80.checkNotNull(bitmap);
        } else {
            r80.checkArgument(bitmap == null);
        }
        if (charSequence instanceof Spanned) {
            this.a = SpannedString.valueOf(charSequence);
        } else if (charSequence != null) {
            this.a = charSequence.toString();
        } else {
            this.a = null;
        }
        this.b = alignment;
        this.c = alignment2;
        this.d = bitmap;
        this.e = f2;
        this.f = i;
        this.g = i2;
        this.h = f3;
        this.i = i3;
        this.j = f5;
        this.k = f6;
        this.l = z2;
        this.m = i5;
        this.n = i4;
        this.o = f4;
        this.p = i6;
        this.q = f7;
        this.r = i7;
    }
}
