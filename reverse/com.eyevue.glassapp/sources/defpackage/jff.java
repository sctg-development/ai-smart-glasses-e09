package defpackage;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.appcompat.resources.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class jff extends ni4 {
    public static final String g1 = "StateListDrawableCompat";
    public static final boolean h1 = false;
    public a Y;
    public boolean Z;

    public static class a extends ni4.d {
        public int[][] J;

        public a(a aVar, jff jffVar, Resources resources) {
            super(aVar, jffVar, resources);
            if (aVar != null) {
                this.J = aVar.J;
            } else {
                this.J = new int[d()][];
            }
        }

        @Override // ni4.d
        public void f() {
            int[][] iArr = this.J;
            int[][] iArr2 = new int[iArr.length][];
            for (int length = iArr.length - 1; length >= 0; length--) {
                int[] iArr3 = this.J[length];
                iArr2[length] = iArr3 != null ? (int[]) iArr3.clone() : null;
            }
            this.J = iArr2;
        }

        @Override // ni4.d
        public void growArray(int i, int i2) {
            super.growArray(i, i2);
            int[][] iArr = new int[i2][];
            System.arraycopy(this.J, 0, iArr, 0, i);
            this.J = iArr;
        }

        public int i(int[] iArr, Drawable drawable) {
            int iAddChild = addChild(drawable);
            this.J[iAddChild] = iArr;
            return iAddChild;
        }

        public int j(int[] iArr) {
            int[][] iArr2 = this.J;
            int childCount = getChildCount();
            for (int i = 0; i < childCount; i++) {
                if (StateSet.stateSetMatches(iArr2[i], iArr)) {
                    return i;
                }
            }
            return -1;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @kya
        public Drawable newDrawable() {
            return new jff(this, null);
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        @kya
        public Drawable newDrawable(Resources resources) {
            return new jff(this, resources);
        }
    }

    public jff() {
        this(null, null);
    }

    private void inflateChildElements(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        a aVar = this.Y;
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next2 = xmlPullParser.next();
            if (next2 == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next2 == 3) {
                return;
            }
            if (next2 == 2 && depth2 <= depth && xmlPullParser.getName().equals("item")) {
                TypedArray typedArrayObtainAttributes = pvg.obtainAttributes(resources, theme, attributeSet, R.styleable.StateListDrawableItem);
                int resourceId = typedArrayObtainAttributes.getResourceId(R.styleable.StateListDrawableItem_android_drawable, -1);
                Drawable drawable = resourceId > 0 ? dod.get().getDrawable(context, resourceId) : null;
                typedArrayObtainAttributes.recycle();
                int[] iArrK = k(attributeSet);
                if (drawable == null) {
                    do {
                        next = xmlPullParser.next();
                    } while (next == 4);
                    if (next != 2) {
                        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + qx.s1);
                    }
                    drawable = ae2.c.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
                }
                aVar.i(iArrK, drawable);
            }
        }
    }

    private void updateStateFromTypedArray(TypedArray typedArray) {
        a aVar = this.Y;
        aVar.d |= ae2.c.getChangingConfigurations(typedArray);
        aVar.i = typedArray.getBoolean(R.styleable.StateListDrawable_android_variablePadding, aVar.i);
        aVar.l = typedArray.getBoolean(R.styleable.StateListDrawable_android_constantSize, aVar.l);
        aVar.A = typedArray.getInt(R.styleable.StateListDrawable_android_enterFadeDuration, aVar.A);
        aVar.B = typedArray.getInt(R.styleable.StateListDrawable_android_exitFadeDuration, aVar.B);
        aVar.x = typedArray.getBoolean(R.styleable.StateListDrawable_android_dither, aVar.x);
    }

    public void addState(int[] iArr, Drawable drawable) {
        if (drawable != null) {
            this.Y.i(iArr, drawable);
            onStateChange(getState());
        }
    }

    @Override // defpackage.ni4, android.graphics.drawable.Drawable
    @smd(21)
    public void applyTheme(@kya Resources.Theme theme) {
        super.applyTheme(theme);
        onStateChange(getState());
    }

    @Override // defpackage.ni4
    public void b() {
        super.b();
        this.Z = false;
    }

    @Override // defpackage.ni4
    public void g(@kya ni4.d dVar) {
        super.g(dVar);
        if (dVar instanceof a) {
            this.Y = (a) dVar;
        }
    }

    public void inflate(@kya Context context, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = pvg.obtainAttributes(resources, theme, attributeSet, R.styleable.StateListDrawable);
        setVisible(typedArrayObtainAttributes.getBoolean(R.styleable.StateListDrawable_android_visible, true), true);
        updateStateFromTypedArray(typedArrayObtainAttributes);
        i(resources);
        typedArrayObtainAttributes.recycle();
        inflateChildElements(context, resources, xmlPullParser, attributeSet, theme);
        onStateChange(getState());
    }

    @Override // defpackage.ni4, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // defpackage.ni4
    public a j() {
        return new a(this.Y, this, null);
    }

    public int[] k(AttributeSet attributeSet) {
        int attributeCount = attributeSet.getAttributeCount();
        int[] iArr = new int[attributeCount];
        int i = 0;
        for (int i2 = 0; i2 < attributeCount; i2++) {
            int attributeNameResource = attributeSet.getAttributeNameResource(i2);
            if (attributeNameResource != 0 && attributeNameResource != 16842960 && attributeNameResource != 16843161) {
                int i3 = i + 1;
                if (!attributeSet.getAttributeBooleanValue(i2, false)) {
                    attributeNameResource = -attributeNameResource;
                }
                iArr[i] = attributeNameResource;
                i = i3;
            }
        }
        return StateSet.trimStateSet(iArr, i);
    }

    public int l() {
        return this.Y.getChildCount();
    }

    public Drawable m(int i) {
        return this.Y.getChild(i);
    }

    @Override // defpackage.ni4, android.graphics.drawable.Drawable
    @kya
    public Drawable mutate() {
        if (!this.Z && super.mutate() == this) {
            this.Y.f();
            this.Z = true;
        }
        return this;
    }

    public int n(int[] iArr) {
        return this.Y.j(iArr);
    }

    public a o() {
        return this.Y;
    }

    @Override // defpackage.ni4, android.graphics.drawable.Drawable
    public boolean onStateChange(@kya int[] iArr) {
        boolean zOnStateChange = super.onStateChange(iArr);
        int iJ = this.Y.j(iArr);
        if (iJ < 0) {
            iJ = this.Y.j(StateSet.WILD_CARD);
        }
        return f(iJ) || zOnStateChange;
    }

    public int[] p(int i) {
        return this.Y.J[i];
    }

    public jff(a aVar, Resources resources) {
        g(new a(aVar, this, resources));
        onStateChange(getState());
    }

    public jff(@l1b a aVar) {
        if (aVar != null) {
            g(aVar);
        }
    }
}
