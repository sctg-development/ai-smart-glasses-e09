package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class cdg extends ContextWrapper {
    public static final Object c = new Object();
    public static ArrayList<WeakReference<cdg>> d;
    public final Resources a;
    public final Resources.Theme b;

    private cdg(@kya Context context) {
        super(context);
        if (!lbh.shouldBeUsed()) {
            this.a = new edg(this, context.getResources());
            this.b = null;
            return;
        }
        lbh lbhVar = new lbh(this, context.getResources());
        this.a = lbhVar;
        Resources.Theme themeNewTheme = lbhVar.newTheme();
        this.b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    private static boolean shouldWrap(@kya Context context) {
        if ((context instanceof cdg) || (context.getResources() instanceof edg) || (context.getResources() instanceof lbh)) {
            return false;
        }
        return lbh.shouldBeUsed();
    }

    public static Context wrap(@kya Context context) {
        if (!shouldWrap(context)) {
            return context;
        }
        synchronized (c) {
            try {
                ArrayList<WeakReference<cdg>> arrayList = d;
                if (arrayList == null) {
                    d = new ArrayList<>();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference<cdg> weakReference = d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            d.remove(size);
                        }
                    }
                    for (int size2 = d.size() - 1; size2 >= 0; size2--) {
                        WeakReference<cdg> weakReference2 = d.get(size2);
                        cdg cdgVar = weakReference2 != null ? weakReference2.get() : null;
                        if (cdgVar != null && cdgVar.getBaseContext() == context) {
                            return cdgVar;
                        }
                    }
                }
                cdg cdgVar2 = new cdg(context);
                d.add(new WeakReference<>(cdgVar2));
                return cdgVar2;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i) {
        Resources.Theme theme = this.b;
        if (theme == null) {
            super.setTheme(i);
        } else {
            theme.applyStyle(i, true);
        }
    }
}
