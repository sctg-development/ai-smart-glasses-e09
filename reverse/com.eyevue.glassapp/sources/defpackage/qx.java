package defpackage;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.StateSet;
import android.util.Xml;
import androidx.appcompat.resources.R;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class qx extends jff implements bdg {
    public static final String n1 = "qx";
    public static final String o1 = "transition";
    public static final String p1 = "item";
    public static final String q1 = ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable";
    public static final String r1 = ": <transition> tag requires 'fromId' & 'toId' attributes";
    public static final String s1 = ": <item> tag requires a 'drawable' attribute or child tag defining a drawable";
    public c i1;
    public g j1;
    public int k1;
    public int l1;
    public boolean m1;

    public static class b extends g {
        public final Animatable a;

        public b(Animatable animatable) {
            super();
            this.a = animatable;
        }

        @Override // qx.g
        public void start() {
            this.a.start();
        }

        @Override // qx.g
        public void stop() {
            this.a.stop();
        }
    }

    public static class c extends jff.a {
        public static final long M = 4294967296L;
        public static final long N = 8589934592L;
        public q89<Long> K;
        public taf<Integer> L;

        public c(@l1b c cVar, @kya qx qxVar, @l1b Resources resources) {
            super(cVar, qxVar, resources);
            if (cVar != null) {
                this.K = cVar.K;
                this.L = cVar.L;
            } else {
                this.K = new q89<>();
                this.L = new taf<>();
            }
        }

        private static long generateTransitionKey(int i, int i2) {
            return ((long) i2) | (((long) i) << 32);
        }

        @Override // jff.a, ni4.d
        public void f() {
            this.K = this.K.clone();
            this.L = this.L.clone();
        }

        public int k(@kya int[] iArr, @kya Drawable drawable, int i) {
            int i2 = super.i(iArr, drawable);
            this.L.put(i2, Integer.valueOf(i));
            return i2;
        }

        public int l(int i, int i2, @kya Drawable drawable, boolean z) {
            int iAddChild = super.addChild(drawable);
            long jGenerateTransitionKey = generateTransitionKey(i, i2);
            long j = z ? 8589934592L : 0L;
            long j2 = iAddChild;
            this.K.append(jGenerateTransitionKey, Long.valueOf(j2 | j));
            if (z) {
                this.K.append(generateTransitionKey(i2, i), Long.valueOf(4294967296L | j2 | j));
            }
            return iAddChild;
        }

        public int m(int i) {
            if (i < 0) {
                return 0;
            }
            return this.L.get(i, 0).intValue();
        }

        public int n(@kya int[] iArr) {
            int iJ = super.j(iArr);
            return iJ >= 0 ? iJ : super.j(StateSet.WILD_CARD);
        }

        @Override // jff.a, android.graphics.drawable.Drawable.ConstantState
        @kya
        public Drawable newDrawable() {
            return new qx(this, null);
        }

        public int o(int i, int i2) {
            return (int) this.K.get(generateTransitionKey(i, i2), -1L).longValue();
        }

        public boolean p(int i, int i2) {
            return (this.K.get(generateTransitionKey(i, i2), -1L).longValue() & 4294967296L) != 0;
        }

        public boolean q(int i, int i2) {
            return (this.K.get(generateTransitionKey(i, i2), -1L).longValue() & 8589934592L) != 0;
        }

        @Override // jff.a, android.graphics.drawable.Drawable.ConstantState
        @kya
        public Drawable newDrawable(Resources resources) {
            return new qx(this, resources);
        }
    }

    public static class d extends g {
        public final rx a;

        public d(rx rxVar) {
            super();
            this.a = rxVar;
        }

        @Override // qx.g
        public void start() {
            this.a.start();
        }

        @Override // qx.g
        public void stop() {
            this.a.stop();
        }
    }

    public static class e extends g {
        public final ObjectAnimator a;
        public final boolean b;

        public e(AnimationDrawable animationDrawable, boolean z, boolean z2) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i = z ? numberOfFrames - 1 : 0;
            int i2 = z ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i, i2);
            ae2.b.setAutoCancel(objectAnimatorOfInt, true);
            objectAnimatorOfInt.setDuration(fVar.a());
            objectAnimatorOfInt.setInterpolator(fVar);
            this.b = z2;
            this.a = objectAnimatorOfInt;
        }

        @Override // qx.g
        public boolean canReverse() {
            return this.b;
        }

        @Override // qx.g
        public void reverse() {
            this.a.reverse();
        }

        @Override // qx.g
        public void start() {
            this.a.start();
        }

        @Override // qx.g
        public void stop() {
            this.a.cancel();
        }
    }

    public static class f implements TimeInterpolator {
        public int[] a;
        public int b;
        public int c;

        public f(AnimationDrawable animationDrawable, boolean z) {
            b(animationDrawable, z);
        }

        public int a() {
            return this.c;
        }

        public int b(AnimationDrawable animationDrawable, boolean z) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.b = numberOfFrames;
            int[] iArr = this.a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.a = new int[numberOfFrames];
            }
            int[] iArr2 = this.a;
            int i = 0;
            for (int i2 = 0; i2 < numberOfFrames; i2++) {
                int duration = animationDrawable.getDuration(z ? (numberOfFrames - i2) - 1 : i2);
                iArr2[i2] = duration;
                i += duration;
            }
            this.c = i;
            return i;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f) {
            int i = (int) ((f * this.c) + 0.5f);
            int i2 = this.b;
            int[] iArr = this.a;
            int i3 = 0;
            while (i3 < i2) {
                int i4 = iArr[i3];
                if (i < i4) {
                    break;
                }
                i -= i4;
                i3++;
            }
            return (i3 / i2) + (i3 < i2 ? i / this.c : 0.0f);
        }
    }

    public static abstract class g {
        private g() {
        }

        public boolean canReverse() {
            return false;
        }

        public void reverse() {
        }

        public abstract void start();

        public abstract void stop();
    }

    public qx() {
        this(null, null);
    }

    @l1b
    public static qx create(@kya Context context, @ui4 int i, @l1b Resources.Theme theme) {
        int next;
        try {
            Resources resources = context.getResources();
            XmlResourceParser xml = resources.getXml(i);
            AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next == 2) {
                return createFromXmlInner(context, resources, xml, attributeSetAsAttributeSet, theme);
            }
            throw new XmlPullParserException("No start tag found");
        } catch (IOException e2) {
            Log.e(n1, "parser error", e2);
            return null;
        } catch (XmlPullParserException e3) {
            Log.e(n1, "parser error", e3);
            return null;
        }
    }

    @kya
    public static qx createFromXmlInner(@kya Context context, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            qx qxVar = new qx();
            qxVar.inflate(context, resources, xmlPullParser, attributeSet, theme);
            return qxVar;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    private void inflateChildElements(@kya Context context, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    parseItem(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals(o1)) {
                    parseTransition(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    private void init() {
        onStateChange(getState());
    }

    private int parseItem(@kya Context context, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayObtainAttributes = pvg.obtainAttributes(resources, theme, attributeSet, R.styleable.AnimatedStateListDrawableItem);
        int resourceId = typedArrayObtainAttributes.getResourceId(R.styleable.AnimatedStateListDrawableItem_android_id, 0);
        int resourceId2 = typedArrayObtainAttributes.getResourceId(R.styleable.AnimatedStateListDrawableItem_android_drawable, -1);
        Drawable drawable = resourceId2 > 0 ? dod.get().getDrawable(context, resourceId2) : null;
        typedArrayObtainAttributes.recycle();
        int[] iArrK = k(attributeSet);
        if (drawable == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + s1);
            }
            drawable = xmlPullParser.getName().equals(kbh.Y) ? kbh.createFromXmlInner(resources, xmlPullParser, attributeSet, theme) : ae2.c.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawable != null) {
            return this.i1.k(iArrK, drawable, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + s1);
    }

    private int parseTransition(@kya Context context, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayObtainAttributes = pvg.obtainAttributes(resources, theme, attributeSet, R.styleable.AnimatedStateListDrawableTransition);
        int resourceId = typedArrayObtainAttributes.getResourceId(R.styleable.AnimatedStateListDrawableTransition_android_fromId, -1);
        int resourceId2 = typedArrayObtainAttributes.getResourceId(R.styleable.AnimatedStateListDrawableTransition_android_toId, -1);
        int resourceId3 = typedArrayObtainAttributes.getResourceId(R.styleable.AnimatedStateListDrawableTransition_android_drawable, -1);
        Drawable drawable = resourceId3 > 0 ? dod.get().getDrawable(context, resourceId3) : null;
        boolean z = typedArrayObtainAttributes.getBoolean(R.styleable.AnimatedStateListDrawableTransition_android_reversible, false);
        typedArrayObtainAttributes.recycle();
        if (drawable == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + q1);
            }
            drawable = xmlPullParser.getName().equals(rx.H) ? rx.createFromXmlInner(context, resources, xmlPullParser, attributeSet, theme) : ae2.c.createFromXmlInner(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawable == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + q1);
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.i1.l(resourceId, resourceId2, drawable, z);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + r1);
    }

    private boolean selectTransition(int i) {
        int iD;
        int iO;
        g bVar;
        g gVar = this.j1;
        if (gVar == null) {
            iD = d();
        } else {
            if (i == this.k1) {
                return true;
            }
            if (i == this.l1 && gVar.canReverse()) {
                gVar.reverse();
                this.k1 = this.l1;
                this.l1 = i;
                return true;
            }
            iD = this.k1;
            gVar.stop();
        }
        this.j1 = null;
        this.l1 = -1;
        this.k1 = -1;
        c cVar = this.i1;
        int iM = cVar.m(iD);
        int iM2 = cVar.m(i);
        if (iM2 == 0 || iM == 0 || (iO = cVar.o(iM, iM2)) < 0) {
            return false;
        }
        boolean zQ = cVar.q(iM, iM2);
        f(iO);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.p(iM, iM2), zQ);
        } else {
            if (!(current instanceof rx)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((rx) current);
        }
        bVar.start();
        this.j1 = bVar;
        this.l1 = iD;
        this.k1 = i;
        return true;
    }

    private void updateStateFromTypedArray(TypedArray typedArray) {
        c cVar = this.i1;
        cVar.d |= ae2.c.getChangingConfigurations(typedArray);
        cVar.setVariablePadding(typedArray.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_variablePadding, cVar.i));
        cVar.setConstantSize(typedArray.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_constantSize, cVar.l));
        cVar.setEnterFadeDuration(typedArray.getInt(R.styleable.AnimatedStateListDrawableCompat_android_enterFadeDuration, cVar.A));
        cVar.setExitFadeDuration(typedArray.getInt(R.styleable.AnimatedStateListDrawableCompat_android_exitFadeDuration, cVar.B));
        setDither(typedArray.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_dither, cVar.x));
    }

    public void addState(@kya int[] iArr, @kya Drawable drawable, int i) {
        w3b.requireNonNull(drawable);
        this.i1.k(iArr, drawable, i);
        onStateChange(getState());
    }

    public <T extends Drawable & Animatable> void addTransition(int i, int i2, @kya T t, boolean z) {
        w3b.requireNonNull(t);
        this.i1.l(i, i2, t, z);
    }

    @Override // defpackage.jff, defpackage.ni4
    public void b() {
        super.b();
        this.m1 = false;
    }

    @Override // defpackage.jff, defpackage.ni4
    public void g(@kya ni4.d dVar) {
        super.g(dVar);
        if (dVar instanceof c) {
            this.i1 = (c) dVar;
        }
    }

    @Override // defpackage.jff
    public void inflate(@kya Context context, @kya Resources resources, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) throws XmlPullParserException, IOException {
        TypedArray typedArrayObtainAttributes = pvg.obtainAttributes(resources, theme, attributeSet, R.styleable.AnimatedStateListDrawableCompat);
        setVisible(typedArrayObtainAttributes.getBoolean(R.styleable.AnimatedStateListDrawableCompat_android_visible, true), true);
        updateStateFromTypedArray(typedArrayObtainAttributes);
        i(resources);
        typedArrayObtainAttributes.recycle();
        inflateChildElements(context, resources, xmlPullParser, attributeSet, theme);
        init();
    }

    @Override // defpackage.jff, defpackage.ni4, android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // defpackage.ni4, android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        super.jumpToCurrentState();
        g gVar = this.j1;
        if (gVar != null) {
            gVar.stop();
            this.j1 = null;
            f(this.k1);
            this.k1 = -1;
            this.l1 = -1;
        }
    }

    @Override // defpackage.jff, defpackage.ni4, android.graphics.drawable.Drawable
    @kya
    public Drawable mutate() {
        if (!this.m1 && super.mutate() == this) {
            this.i1.f();
            this.m1 = true;
        }
        return this;
    }

    @Override // defpackage.jff, defpackage.ni4, android.graphics.drawable.Drawable
    public boolean onStateChange(@kya int[] iArr) {
        int iN = this.i1.n(iArr);
        boolean z = iN != d() && (selectTransition(iN) || f(iN));
        Drawable current = getCurrent();
        return current != null ? z | current.setState(iArr) : z;
    }

    @Override // defpackage.jff
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public c j() {
        return new c(this.i1, this, null);
    }

    @Override // defpackage.ni4, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z, boolean z2) {
        boolean visible = super.setVisible(z, z2);
        g gVar = this.j1;
        if (gVar != null && (visible || z2)) {
            if (z) {
                gVar.start();
            } else {
                jumpToCurrentState();
            }
        }
        return visible;
    }

    public qx(@l1b c cVar, @l1b Resources resources) {
        super(null);
        this.k1 = -1;
        this.l1 = -1;
        g(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }
}
