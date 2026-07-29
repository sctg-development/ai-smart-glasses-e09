package com.google.android.material.badge;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import com.google.android.material.R;
import defpackage.a64;
import defpackage.b0i;
import defpackage.fj4;
import defpackage.fpd;
import defpackage.g1g;
import defpackage.kya;
import defpackage.l1b;
import defpackage.m92;
import defpackage.qb0;
import defpackage.qnf;
import defpackage.qp9;
import defpackage.rjc;
import defpackage.rnf;
import defpackage.t7g;
import defpackage.tkf;
import java.util.Locale;

/* JADX INFO: loaded from: classes4.dex */
@fpd({fpd.a.LIBRARY_GROUP})
public final class BadgeState {
    public static final int m = 4;
    public static final String n = "badge";
    public final State a;
    public final State b;
    public final float c;
    public final float d;
    public final float e;
    public final float f;
    public final float g;
    public final float h;
    public final float i;
    public final int j;
    public final int k;
    public int l;

    public BadgeState(Context context, @b0i int i, @qb0 int i2, @qnf int i3, @l1b State state) {
        State state2 = new State();
        this.b = state2;
        state = state == null ? new State() : state;
        if (i != 0) {
            state.a = i;
        }
        TypedArray typedArrayGenerateTypedArray = generateTypedArray(context, state.a, i2, i3);
        Resources resources = context.getResources();
        this.c = typedArrayGenerateTypedArray.getDimensionPixelSize(R.styleable.Badge_badgeRadius, -1);
        this.i = typedArrayGenerateTypedArray.getDimensionPixelSize(R.styleable.Badge_badgeWidePadding, resources.getDimensionPixelSize(R.dimen.mtrl_badge_long_text_horizontal_padding));
        this.j = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_horizontal_edge_offset);
        this.k = context.getResources().getDimensionPixelSize(R.dimen.mtrl_badge_text_horizontal_edge_offset);
        this.d = typedArrayGenerateTypedArray.getDimensionPixelSize(R.styleable.Badge_badgeWithTextRadius, -1);
        this.e = typedArrayGenerateTypedArray.getDimension(R.styleable.Badge_badgeWidth, resources.getDimension(R.dimen.m3_badge_size));
        this.g = typedArrayGenerateTypedArray.getDimension(R.styleable.Badge_badgeWithTextWidth, resources.getDimension(R.dimen.m3_badge_with_text_size));
        this.f = typedArrayGenerateTypedArray.getDimension(R.styleable.Badge_badgeHeight, resources.getDimension(R.dimen.m3_badge_size));
        this.h = typedArrayGenerateTypedArray.getDimension(R.styleable.Badge_badgeWithTextHeight, resources.getDimension(R.dimen.m3_badge_with_text_size));
        boolean z = true;
        this.l = typedArrayGenerateTypedArray.getInt(R.styleable.Badge_offsetAlignmentMode, 1);
        state2.F = state.F == -2 ? 255 : state.F;
        state2.N = state.N == null ? context.getString(R.string.mtrl_badge_numberless_content_description) : state.N;
        state2.Q = state.Q == 0 ? R.plurals.mtrl_badge_content_description : state.Q;
        state2.X = state.X == 0 ? R.string.mtrl_exceed_max_badge_number_content_description : state.X;
        if (state.Z != null && !state.Z.booleanValue()) {
            z = false;
        }
        state2.Z = Boolean.valueOf(z);
        state2.L = state.L == -2 ? typedArrayGenerateTypedArray.getInt(R.styleable.Badge_maxCharacterCount, 4) : state.L;
        if (state.H != -2) {
            state2.H = state.H;
        } else if (typedArrayGenerateTypedArray.hasValue(R.styleable.Badge_number)) {
            state2.H = typedArrayGenerateTypedArray.getInt(R.styleable.Badge_number, 0);
        } else {
            state2.H = -1;
        }
        state2.e = Integer.valueOf(state.e == null ? typedArrayGenerateTypedArray.getResourceId(R.styleable.Badge_badgeShapeAppearance, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.e.intValue());
        state2.f = Integer.valueOf(state.f == null ? typedArrayGenerateTypedArray.getResourceId(R.styleable.Badge_badgeShapeAppearanceOverlay, 0) : state.f.intValue());
        state2.m = Integer.valueOf(state.m == null ? typedArrayGenerateTypedArray.getResourceId(R.styleable.Badge_badgeWithTextShapeAppearance, R.style.ShapeAppearance_M3_Sys_Shape_Corner_Full) : state.m.intValue());
        state2.C = Integer.valueOf(state.C == null ? typedArrayGenerateTypedArray.getResourceId(R.styleable.Badge_badgeWithTextShapeAppearanceOverlay, 0) : state.C.intValue());
        state2.b = Integer.valueOf(state.b == null ? readColorFromAttributes(context, typedArrayGenerateTypedArray, R.styleable.Badge_backgroundColor) : state.b.intValue());
        state2.d = Integer.valueOf(state.d == null ? typedArrayGenerateTypedArray.getResourceId(R.styleable.Badge_badgeTextAppearance, R.style.TextAppearance_MaterialComponents_Badge) : state.d.intValue());
        if (state.c != null) {
            state2.c = state.c;
        } else if (typedArrayGenerateTypedArray.hasValue(R.styleable.Badge_badgeTextColor)) {
            state2.c = Integer.valueOf(readColorFromAttributes(context, typedArrayGenerateTypedArray, R.styleable.Badge_badgeTextColor));
        } else {
            state2.c = Integer.valueOf(new g1g(context, state2.d.intValue()).getTextColor().getDefaultColor());
        }
        state2.Y = Integer.valueOf(state.Y == null ? typedArrayGenerateTypedArray.getInt(R.styleable.Badge_badgeGravity, 8388661) : state.Y.intValue());
        state2.g1 = Integer.valueOf(state.g1 == null ? typedArrayGenerateTypedArray.getDimensionPixelOffset(R.styleable.Badge_horizontalOffset, 0) : state.g1.intValue());
        state2.h1 = Integer.valueOf(state.h1 == null ? typedArrayGenerateTypedArray.getDimensionPixelOffset(R.styleable.Badge_verticalOffset, 0) : state.h1.intValue());
        state2.i1 = Integer.valueOf(state.i1 == null ? typedArrayGenerateTypedArray.getDimensionPixelOffset(R.styleable.Badge_horizontalOffsetWithText, state2.g1.intValue()) : state.i1.intValue());
        state2.j1 = Integer.valueOf(state.j1 == null ? typedArrayGenerateTypedArray.getDimensionPixelOffset(R.styleable.Badge_verticalOffsetWithText, state2.h1.intValue()) : state.j1.intValue());
        state2.k1 = Integer.valueOf(state.k1 == null ? 0 : state.k1.intValue());
        state2.l1 = Integer.valueOf(state.l1 != null ? state.l1.intValue() : 0);
        typedArrayGenerateTypedArray.recycle();
        if (state.M == null) {
            state2.M = Locale.getDefault(Locale.Category.FORMAT);
        } else {
            state2.M = state.M;
        }
        this.a = state;
    }

    private TypedArray generateTypedArray(Context context, @b0i int i, @qb0 int i2, @qnf int i3) {
        AttributeSet attributeSet;
        int styleAttribute;
        if (i != 0) {
            AttributeSet drawableXml = fj4.parseDrawableXml(context, i, n);
            styleAttribute = drawableXml.getStyleAttribute();
            attributeSet = drawableXml;
        } else {
            attributeSet = null;
            styleAttribute = 0;
        }
        return t7g.obtainStyledAttributes(context, attributeSet, R.styleable.Badge, i2, styleAttribute == 0 ? i3 : styleAttribute, new int[0]);
    }

    private static int readColorFromAttributes(Context context, @kya TypedArray typedArray, @rnf int i) {
        return qp9.getColorStateList(context, typedArray, i).getDefaultColor();
    }

    public void A(@a64(unit = 1) int i) {
        this.a.l1 = Integer.valueOf(i);
        this.b.l1 = Integer.valueOf(i);
    }

    public void B(int i) {
        this.a.F = i;
        this.b.F = i;
    }

    public void C(@m92 int i) {
        this.a.b = Integer.valueOf(i);
        this.b.b = Integer.valueOf(i);
    }

    public void D(int i) {
        this.a.Y = Integer.valueOf(i);
        this.b.Y = Integer.valueOf(i);
    }

    public void E(int i) {
        this.a.f = Integer.valueOf(i);
        this.b.f = Integer.valueOf(i);
    }

    public void F(int i) {
        this.a.e = Integer.valueOf(i);
        this.b.e = Integer.valueOf(i);
    }

    public void G(@m92 int i) {
        this.a.c = Integer.valueOf(i);
        this.b.c = Integer.valueOf(i);
    }

    public void H(int i) {
        this.a.C = Integer.valueOf(i);
        this.b.C = Integer.valueOf(i);
    }

    public void I(int i) {
        this.a.m = Integer.valueOf(i);
        this.b.m = Integer.valueOf(i);
    }

    public void J(@tkf int i) {
        this.a.X = i;
        this.b.X = i;
    }

    public void K(CharSequence charSequence) {
        this.a.N = charSequence;
        this.b.N = charSequence;
    }

    public void L(@rjc int i) {
        this.a.Q = i;
        this.b.Q = i;
    }

    public void M(@a64(unit = 1) int i) {
        this.a.i1 = Integer.valueOf(i);
        this.b.i1 = Integer.valueOf(i);
    }

    public void N(@a64(unit = 1) int i) {
        this.a.g1 = Integer.valueOf(i);
        this.b.g1 = Integer.valueOf(i);
    }

    public void O(int i) {
        this.a.L = i;
        this.b.L = i;
    }

    public void P(int i) {
        this.a.H = i;
        this.b.H = i;
    }

    public void Q(Locale locale) {
        this.a.M = locale;
        this.b.M = locale;
    }

    public void R(@qnf int i) {
        this.a.d = Integer.valueOf(i);
        this.b.d = Integer.valueOf(i);
    }

    public void S(@a64(unit = 1) int i) {
        this.a.j1 = Integer.valueOf(i);
        this.b.j1 = Integer.valueOf(i);
    }

    public void T(@a64(unit = 1) int i) {
        this.a.h1 = Integer.valueOf(i);
        this.b.h1 = Integer.valueOf(i);
    }

    public void U(boolean z) {
        this.a.Z = Boolean.valueOf(z);
        this.b.Z = Boolean.valueOf(z);
    }

    public void a() {
        P(-1);
    }

    @a64(unit = 1)
    public int b() {
        return this.b.k1.intValue();
    }

    @a64(unit = 1)
    public int c() {
        return this.b.l1.intValue();
    }

    public int d() {
        return this.b.F;
    }

    @m92
    public int e() {
        return this.b.b.intValue();
    }

    public int f() {
        return this.b.Y.intValue();
    }

    public int g() {
        return this.b.f.intValue();
    }

    public int h() {
        return this.b.e.intValue();
    }

    @m92
    public int i() {
        return this.b.c.intValue();
    }

    public int j() {
        return this.b.C.intValue();
    }

    public int k() {
        return this.b.m.intValue();
    }

    @tkf
    public int l() {
        return this.b.X;
    }

    public CharSequence m() {
        return this.b.N;
    }

    @rjc
    public int n() {
        return this.b.Q;
    }

    @a64(unit = 1)
    public int o() {
        return this.b.i1.intValue();
    }

    @a64(unit = 1)
    public int p() {
        return this.b.g1.intValue();
    }

    public int q() {
        return this.b.L;
    }

    public int r() {
        return this.b.H;
    }

    public Locale s() {
        return this.b.M;
    }

    public State t() {
        return this.a;
    }

    @qnf
    public int u() {
        return this.b.d.intValue();
    }

    @a64(unit = 1)
    public int v() {
        return this.b.j1.intValue();
    }

    @a64(unit = 1)
    public int w() {
        return this.b.h1.intValue();
    }

    public boolean x() {
        return this.b.H != -1;
    }

    public boolean y() {
        return this.b.Z.booleanValue();
    }

    public void z(@a64(unit = 1) int i) {
        this.a.k1 = Integer.valueOf(i);
        this.b.k1 = Integer.valueOf(i);
    }

    public static final class State implements Parcelable {
        public static final Parcelable.Creator<State> CREATOR = new a();
        public static final int m1 = -1;
        public static final int n1 = -2;

        @qnf
        public Integer C;
        public int F;
        public int H;
        public int L;
        public Locale M;

        @l1b
        public CharSequence N;

        @rjc
        public int Q;

        @tkf
        public int X;
        public Integer Y;
        public Boolean Z;

        @b0i
        public int a;

        @m92
        public Integer b;

        @m92
        public Integer c;

        @qnf
        public Integer d;

        @qnf
        public Integer e;

        @qnf
        public Integer f;

        @a64(unit = 1)
        public Integer g1;

        @a64(unit = 1)
        public Integer h1;

        @a64(unit = 1)
        public Integer i1;

        @a64(unit = 1)
        public Integer j1;

        @a64(unit = 1)
        public Integer k1;

        @a64(unit = 1)
        public Integer l1;

        @qnf
        public Integer m;

        public class a implements Parcelable.Creator<State> {
            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @kya
            public State createFromParcel(@kya Parcel parcel) {
                return new State(parcel);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // android.os.Parcelable.Creator
            @kya
            public State[] newArray(int i) {
                return new State[i];
            }
        }

        public State() {
            this.F = 255;
            this.H = -2;
            this.L = -2;
            this.Z = Boolean.TRUE;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(@kya Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeSerializable(this.b);
            parcel.writeSerializable(this.c);
            parcel.writeSerializable(this.d);
            parcel.writeSerializable(this.e);
            parcel.writeSerializable(this.f);
            parcel.writeSerializable(this.m);
            parcel.writeSerializable(this.C);
            parcel.writeInt(this.F);
            parcel.writeInt(this.H);
            parcel.writeInt(this.L);
            CharSequence charSequence = this.N;
            parcel.writeString(charSequence == null ? null : charSequence.toString());
            parcel.writeInt(this.Q);
            parcel.writeSerializable(this.Y);
            parcel.writeSerializable(this.g1);
            parcel.writeSerializable(this.h1);
            parcel.writeSerializable(this.i1);
            parcel.writeSerializable(this.j1);
            parcel.writeSerializable(this.k1);
            parcel.writeSerializable(this.l1);
            parcel.writeSerializable(this.Z);
            parcel.writeSerializable(this.M);
        }

        public State(@kya Parcel parcel) {
            this.F = 255;
            this.H = -2;
            this.L = -2;
            this.Z = Boolean.TRUE;
            this.a = parcel.readInt();
            this.b = (Integer) parcel.readSerializable();
            this.c = (Integer) parcel.readSerializable();
            this.d = (Integer) parcel.readSerializable();
            this.e = (Integer) parcel.readSerializable();
            this.f = (Integer) parcel.readSerializable();
            this.m = (Integer) parcel.readSerializable();
            this.C = (Integer) parcel.readSerializable();
            this.F = parcel.readInt();
            this.H = parcel.readInt();
            this.L = parcel.readInt();
            this.N = parcel.readString();
            this.Q = parcel.readInt();
            this.Y = (Integer) parcel.readSerializable();
            this.g1 = (Integer) parcel.readSerializable();
            this.h1 = (Integer) parcel.readSerializable();
            this.i1 = (Integer) parcel.readSerializable();
            this.j1 = (Integer) parcel.readSerializable();
            this.k1 = (Integer) parcel.readSerializable();
            this.l1 = (Integer) parcel.readSerializable();
            this.Z = (Boolean) parcel.readSerializable();
            this.M = (Locale) parcel.readSerializable();
        }
    }
}
