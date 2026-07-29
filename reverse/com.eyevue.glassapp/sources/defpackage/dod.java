package defpackage;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.appcompat.resources.R;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public final class dod {
    public static final String h = "ResourceManagerInternal";
    public static final boolean i = false;
    public static final String k = "appcompat_skip_skip";
    public static final String l = "android.graphics.drawable.VectorDrawable";
    public static dod m;
    public WeakHashMap<Context, taf<ColorStateList>> a;
    public rte<String, e> b;
    public taf<String> c;
    public final WeakHashMap<Context, q89<WeakReference<Drawable.ConstantState>>> d = new WeakHashMap<>(0);
    public TypedValue e;
    public boolean f;
    public f g;
    public static final PorterDuff.Mode j = PorterDuff.Mode.SRC_IN;
    public static final c n = new c(6);

    public static class a implements e {
        @Override // dod.e
        public Drawable createFromXmlInner(@kya Context context, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) {
            try {
                return qx.createFromXmlInner(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e);
                return null;
            }
        }
    }

    public static class b implements e {
        @Override // dod.e
        public Drawable createFromXmlInner(@kya Context context, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) {
            try {
                return rx.createFromXmlInner(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e);
                return null;
            }
        }
    }

    public static class c extends gc9<Integer, PorterDuffColorFilter> {
        public c(int i) {
            super(i);
        }

        private static int generateCacheKey(int i, PorterDuff.Mode mode) {
            return ((i + 31) * 31) + mode.hashCode();
        }

        public PorterDuffColorFilter a(int i, PorterDuff.Mode mode) {
            return get(Integer.valueOf(generateCacheKey(i, mode)));
        }

        public PorterDuffColorFilter b(int i, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return put(Integer.valueOf(generateCacheKey(i, mode)), porterDuffColorFilter);
        }
    }

    public static class d implements e {
        @Override // dod.e
        public Drawable createFromXmlInner(@kya Context context, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    ae2.c.inflate(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e);
                }
            }
            return null;
        }
    }

    public interface e {
        Drawable createFromXmlInner(@kya Context context, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme);
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    public interface f {
        @l1b
        Drawable createDrawableFor(@kya dod dodVar, @kya Context context, @ui4 int i);

        @l1b
        ColorStateList getTintListForDrawableRes(@kya Context context, @ui4 int i);

        @l1b
        PorterDuff.Mode getTintModeForDrawableRes(int i);

        boolean tintDrawable(@kya Context context, @ui4 int i, @kya Drawable drawable);

        boolean tintDrawableUsingColorFilter(@kya Context context, @ui4 int i, @kya Drawable drawable);
    }

    public static class g implements e {
        @Override // dod.e
        public Drawable createFromXmlInner(@kya Context context, @kya XmlPullParser xmlPullParser, @kya AttributeSet attributeSet, @l1b Resources.Theme theme) {
            try {
                return kbh.createFromXmlInner(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e);
                return null;
            }
        }
    }

    private void addDelegate(@kya String str, @kya e eVar) {
        if (this.b == null) {
            this.b = new rte<>();
        }
        this.b.put(str, eVar);
    }

    private synchronized boolean addDrawableToCache(@kya Context context, long j2, @kya Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            q89<WeakReference<Drawable.ConstantState>> q89Var = this.d.get(context);
            if (q89Var == null) {
                q89Var = new q89<>();
                this.d.put(context, q89Var);
            }
            q89Var.put(j2, new WeakReference<>(constantState));
            return true;
        } catch (Throwable th) {
            throw th;
        }
    }

    private void addTintListToCache(@kya Context context, @ui4 int i2, @kya ColorStateList colorStateList) {
        if (this.a == null) {
            this.a = new WeakHashMap<>();
        }
        taf<ColorStateList> tafVar = this.a.get(context);
        if (tafVar == null) {
            tafVar = new taf<>();
            this.a.put(context, tafVar);
        }
        tafVar.append(i2, colorStateList);
    }

    private void checkVectorDrawableSetup(@kya Context context) {
        if (this.f) {
            return;
        }
        this.f = true;
        Drawable drawable = getDrawable(context, R.drawable.abc_vector_test);
        if (drawable == null || !isVectorDrawable(drawable)) {
            this.f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    private static long createCacheKey(TypedValue typedValue) {
        return (((long) typedValue.assetCookie) << 32) | ((long) typedValue.data);
    }

    private Drawable createDrawableIfNeeded(@kya Context context, @ui4 int i2) {
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        context.getResources().getValue(i2, typedValue, true);
        long jCreateCacheKey = createCacheKey(typedValue);
        Drawable cachedDrawable = getCachedDrawable(context, jCreateCacheKey);
        if (cachedDrawable != null) {
            return cachedDrawable;
        }
        f fVar = this.g;
        Drawable drawableCreateDrawableFor = fVar == null ? null : fVar.createDrawableFor(this, context, i2);
        if (drawableCreateDrawableFor != null) {
            drawableCreateDrawableFor.setChangingConfigurations(typedValue.changingConfigurations);
            addDrawableToCache(context, jCreateCacheKey, drawableCreateDrawableFor);
        }
        return drawableCreateDrawableFor;
    }

    private static PorterDuffColorFilter createTintFilter(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return getPorterDuffColorFilter(colorStateList.getColorForState(iArr, 0), mode);
    }

    public static void e(Drawable drawable, ddg ddgVar, int[] iArr) {
        int[] state = drawable.getState();
        if (!ej4.canSafelyMutateDrawable(drawable) || drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z = ddgVar.d;
            if (z || ddgVar.c) {
                drawable.setColorFilter(createTintFilter(z ? ddgVar.a : null, ddgVar.c ? ddgVar.b : j, iArr));
            } else {
                drawable.clearColorFilter();
            }
        }
    }

    public static synchronized dod get() {
        try {
            if (m == null) {
                dod dodVar = new dod();
                m = dodVar;
                installDefaultInflateDelegates(dodVar);
            }
        } catch (Throwable th) {
            throw th;
        }
        return m;
    }

    private synchronized Drawable getCachedDrawable(@kya Context context, long j2) {
        q89<WeakReference<Drawable.ConstantState>> q89Var = this.d.get(context);
        if (q89Var == null) {
            return null;
        }
        WeakReference<Drawable.ConstantState> weakReference = q89Var.get(j2);
        if (weakReference != null) {
            Drawable.ConstantState constantState = weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            q89Var.remove(j2);
        }
        return null;
    }

    public static synchronized PorterDuffColorFilter getPorterDuffColorFilter(int i2, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterA;
        c cVar = n;
        porterDuffColorFilterA = cVar.a(i2, mode);
        if (porterDuffColorFilterA == null) {
            porterDuffColorFilterA = new PorterDuffColorFilter(i2, mode);
            cVar.b(i2, mode, porterDuffColorFilterA);
        }
        return porterDuffColorFilterA;
    }

    private ColorStateList getTintListFromCache(@kya Context context, @ui4 int i2) {
        taf<ColorStateList> tafVar;
        WeakHashMap<Context, taf<ColorStateList>> weakHashMap = this.a;
        if (weakHashMap == null || (tafVar = weakHashMap.get(context)) == null) {
            return null;
        }
        return tafVar.get(i2);
    }

    private static void installDefaultInflateDelegates(@kya dod dodVar) {
    }

    private static boolean isVectorDrawable(@kya Drawable drawable) {
        return (drawable instanceof kbh) || l.equals(drawable.getClass().getName());
    }

    private Drawable loadDrawableFromDelegates(@kya Context context, @ui4 int i2) {
        int next;
        rte<String, e> rteVar = this.b;
        if (rteVar == null || rteVar.isEmpty()) {
            return null;
        }
        taf<String> tafVar = this.c;
        if (tafVar != null) {
            String str = tafVar.get(i2);
            if (k.equals(str) || (str != null && this.b.get(str) == null)) {
                return null;
            }
        } else {
            this.c = new taf<>();
        }
        if (this.e == null) {
            this.e = new TypedValue();
        }
        TypedValue typedValue = this.e;
        Resources resources = context.getResources();
        resources.getValue(i2, typedValue, true);
        long jCreateCacheKey = createCacheKey(typedValue);
        Drawable cachedDrawable = getCachedDrawable(context, jCreateCacheKey);
        if (cachedDrawable != null) {
            return cachedDrawable;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(androidx.appcompat.widget.a.y)) {
            try {
                XmlResourceParser xml = resources.getXml(i2);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.c.append(i2, name);
                e eVar = this.b.get(name);
                if (eVar != null) {
                    cachedDrawable = eVar.createFromXmlInner(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (cachedDrawable != null) {
                    cachedDrawable.setChangingConfigurations(typedValue.changingConfigurations);
                    addDrawableToCache(context, jCreateCacheKey, cachedDrawable);
                }
            } catch (Exception e2) {
                Log.e(h, "Exception while inflating drawable", e2);
            }
        }
        if (cachedDrawable == null) {
            this.c.append(i2, k);
        }
        return cachedDrawable;
    }

    private Drawable tintDrawable(@kya Context context, @ui4 int i2, boolean z, @kya Drawable drawable) {
        ColorStateList colorStateListB = b(context, i2);
        if (colorStateListB == null) {
            f fVar = this.g;
            if ((fVar == null || !fVar.tintDrawable(context, i2, drawable)) && !f(context, i2, drawable) && z) {
                return null;
            }
            return drawable;
        }
        if (ej4.canSafelyMutateDrawable(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableWrap = mi4.wrap(drawable);
        mi4.setTintList(drawableWrap, colorStateListB);
        PorterDuff.Mode modeC = c(i2);
        if (modeC == null) {
            return drawableWrap;
        }
        mi4.setTintMode(drawableWrap, modeC);
        return drawableWrap;
    }

    public synchronized Drawable a(@kya Context context, @ui4 int i2, boolean z) {
        Drawable drawableLoadDrawableFromDelegates;
        try {
            checkVectorDrawableSetup(context);
            drawableLoadDrawableFromDelegates = loadDrawableFromDelegates(context, i2);
            if (drawableLoadDrawableFromDelegates == null) {
                drawableLoadDrawableFromDelegates = createDrawableIfNeeded(context, i2);
            }
            if (drawableLoadDrawableFromDelegates == null) {
                drawableLoadDrawableFromDelegates = gx2.getDrawable(context, i2);
            }
            if (drawableLoadDrawableFromDelegates != null) {
                drawableLoadDrawableFromDelegates = tintDrawable(context, i2, z, drawableLoadDrawableFromDelegates);
            }
            if (drawableLoadDrawableFromDelegates != null) {
                ej4.a(drawableLoadDrawableFromDelegates);
            }
        } catch (Throwable th) {
            throw th;
        }
        return drawableLoadDrawableFromDelegates;
    }

    public synchronized ColorStateList b(@kya Context context, @ui4 int i2) {
        ColorStateList tintListFromCache;
        tintListFromCache = getTintListFromCache(context, i2);
        if (tintListFromCache == null) {
            f fVar = this.g;
            tintListFromCache = fVar == null ? null : fVar.getTintListForDrawableRes(context, i2);
            if (tintListFromCache != null) {
                addTintListToCache(context, i2, tintListFromCache);
            }
        }
        return tintListFromCache;
    }

    public PorterDuff.Mode c(int i2) {
        f fVar = this.g;
        if (fVar == null) {
            return null;
        }
        return fVar.getTintModeForDrawableRes(i2);
    }

    public synchronized Drawable d(@kya Context context, @kya lbh lbhVar, @ui4 int i2) {
        try {
            Drawable drawableLoadDrawableFromDelegates = loadDrawableFromDelegates(context, i2);
            if (drawableLoadDrawableFromDelegates == null) {
                drawableLoadDrawableFromDelegates = lbhVar.a(i2);
            }
            if (drawableLoadDrawableFromDelegates == null) {
                return null;
            }
            return tintDrawable(context, i2, false, drawableLoadDrawableFromDelegates);
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean f(@kya Context context, @ui4 int i2, @kya Drawable drawable) {
        f fVar = this.g;
        return fVar != null && fVar.tintDrawableUsingColorFilter(context, i2, drawable);
    }

    public synchronized Drawable getDrawable(@kya Context context, @ui4 int i2) {
        return a(context, i2, false);
    }

    public synchronized void onConfigurationChanged(@kya Context context) {
        q89<WeakReference<Drawable.ConstantState>> q89Var = this.d.get(context);
        if (q89Var != null) {
            q89Var.clear();
        }
    }

    public synchronized void setHooks(f fVar) {
        this.g = fVar;
    }
}
