package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import android.view.InflateException;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.SubMenu;
import android.view.View;
import androidx.appcompat.R;
import androidx.appcompat.view.menu.h;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
@fpd({fpd.a.LIBRARY_GROUP_PREFIX})
public class yqf extends MenuInflater {
    public static final String e = "SupportMenuInflater";
    public static final String f = "menu";
    public static final String g = "group";
    public static final String h = "item";
    public static final int i = 0;
    public static final Class<?>[] j;
    public static final Class<?>[] k;
    public final Object[] a;
    public final Object[] b;
    public Context c;
    public Object d;

    public static class a implements MenuItem.OnMenuItemClickListener {
        public static final Class<?>[] c = {MenuItem.class};
        public Object a;
        public Method b;

        public a(Object obj, String str) {
            this.a = obj;
            Class<?> cls = obj.getClass();
            try {
                this.b = cls.getMethod(str, c);
            } catch (Exception e) {
                InflateException inflateException = new InflateException("Couldn't resolve menu item onClick handler " + str + " in class " + cls.getName());
                inflateException.initCause(e);
                throw inflateException;
            }
        }

        @Override // android.view.MenuItem.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            try {
                if (this.b.getReturnType() == Boolean.TYPE) {
                    return ((Boolean) this.b.invoke(this.a, menuItem)).booleanValue();
                }
                this.b.invoke(this.a, menuItem);
                return true;
            } catch (Exception e) {
                throw new RuntimeException(e);
            }
        }
    }

    public class b {
        public static final int G = 0;
        public static final int H = 0;
        public static final int I = 0;
        public static final int J = 0;
        public static final int K = 0;
        public static final boolean L = false;
        public static final boolean M = true;
        public static final boolean N = true;
        public y8 A;
        public CharSequence B;
        public CharSequence C;
        public ColorStateList D = null;
        public PorterDuff.Mode E = null;
        public Menu a;
        public int b;
        public int c;
        public int d;
        public int e;
        public boolean f;
        public boolean g;
        public boolean h;
        public int i;
        public int j;
        public CharSequence k;
        public CharSequence l;
        public int m;
        public char n;
        public int o;
        public char p;
        public int q;
        public int r;
        public boolean s;
        public boolean t;
        public boolean u;
        public int v;
        public int w;
        public String x;
        public String y;
        public String z;

        public b(Menu menu) {
            this.a = menu;
            resetGroup();
        }

        private char getShortcut(String str) {
            if (str == null) {
                return (char) 0;
            }
            return str.charAt(0);
        }

        private <T> T newInstance(String str, Class<?>[] clsArr, Object[] objArr) {
            try {
                Constructor<?> constructor = Class.forName(str, false, yqf.this.c.getClassLoader()).getConstructor(clsArr);
                constructor.setAccessible(true);
                return (T) constructor.newInstance(objArr);
            } catch (Exception e) {
                Log.w(yqf.e, "Cannot instantiate class: " + str, e);
                return null;
            }
        }

        private void setItem(MenuItem menuItem) {
            boolean z = false;
            menuItem.setChecked(this.s).setVisible(this.t).setEnabled(this.u).setCheckable(this.r >= 1).setTitleCondensed(this.l).setIcon(this.m);
            int i = this.v;
            if (i >= 0) {
                menuItem.setShowAsAction(i);
            }
            if (this.z != null) {
                if (yqf.this.c.isRestricted()) {
                    throw new IllegalStateException("The android:onClick attribute cannot be used within a restricted context");
                }
                menuItem.setOnMenuItemClickListener(new a(yqf.this.a(), this.z));
            }
            if (this.r >= 2) {
                if (menuItem instanceof h) {
                    ((h) menuItem).setExclusiveCheckable(true);
                } else if (menuItem instanceof fba) {
                    ((fba) menuItem).setExclusiveCheckable(true);
                }
            }
            String str = this.x;
            if (str != null) {
                menuItem.setActionView((View) newInstance(str, yqf.j, yqf.this.a));
                z = true;
            }
            int i2 = this.w;
            if (i2 > 0) {
                if (z) {
                    Log.w(yqf.e, "Ignoring attribute 'itemActionViewLayout'. Action view already specified.");
                } else {
                    menuItem.setActionView(i2);
                }
            }
            y8 y8Var = this.A;
            if (y8Var != null) {
                cba.setActionProvider(menuItem, y8Var);
            }
            cba.setContentDescription(menuItem, this.B);
            cba.setTooltipText(menuItem, this.C);
            cba.setAlphabeticShortcut(menuItem, this.n, this.o);
            cba.setNumericShortcut(menuItem, this.p, this.q);
            PorterDuff.Mode mode = this.E;
            if (mode != null) {
                cba.setIconTintMode(menuItem, mode);
            }
            ColorStateList colorStateList = this.D;
            if (colorStateList != null) {
                cba.setIconTintList(menuItem, colorStateList);
            }
        }

        public void addItem() {
            this.h = true;
            setItem(this.a.add(this.b, this.i, this.j, this.k));
        }

        public SubMenu addSubMenuItem() {
            this.h = true;
            SubMenu subMenuAddSubMenu = this.a.addSubMenu(this.b, this.i, this.j, this.k);
            setItem(subMenuAddSubMenu.getItem());
            return subMenuAddSubMenu;
        }

        public boolean hasAddedItem() {
            return this.h;
        }

        public void readGroup(AttributeSet attributeSet) {
            TypedArray typedArrayObtainStyledAttributes = yqf.this.c.obtainStyledAttributes(attributeSet, R.styleable.MenuGroup);
            this.b = typedArrayObtainStyledAttributes.getResourceId(R.styleable.MenuGroup_android_id, 0);
            this.c = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_menuCategory, 0);
            this.d = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_orderInCategory, 0);
            this.e = typedArrayObtainStyledAttributes.getInt(R.styleable.MenuGroup_android_checkableBehavior, 0);
            this.f = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_visible, true);
            this.g = typedArrayObtainStyledAttributes.getBoolean(R.styleable.MenuGroup_android_enabled, true);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void readItem(AttributeSet attributeSet) {
            fdg fdgVarObtainStyledAttributes = fdg.obtainStyledAttributes(yqf.this.c, attributeSet, R.styleable.MenuItem);
            this.i = fdgVarObtainStyledAttributes.getResourceId(R.styleable.MenuItem_android_id, 0);
            this.j = (fdgVarObtainStyledAttributes.getInt(R.styleable.MenuItem_android_menuCategory, this.c) & (-65536)) | (fdgVarObtainStyledAttributes.getInt(R.styleable.MenuItem_android_orderInCategory, this.d) & 65535);
            this.k = fdgVarObtainStyledAttributes.getText(R.styleable.MenuItem_android_title);
            this.l = fdgVarObtainStyledAttributes.getText(R.styleable.MenuItem_android_titleCondensed);
            this.m = fdgVarObtainStyledAttributes.getResourceId(R.styleable.MenuItem_android_icon, 0);
            this.n = getShortcut(fdgVarObtainStyledAttributes.getString(R.styleable.MenuItem_android_alphabeticShortcut));
            this.o = fdgVarObtainStyledAttributes.getInt(R.styleable.MenuItem_alphabeticModifiers, 4096);
            this.p = getShortcut(fdgVarObtainStyledAttributes.getString(R.styleable.MenuItem_android_numericShortcut));
            this.q = fdgVarObtainStyledAttributes.getInt(R.styleable.MenuItem_numericModifiers, 4096);
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.MenuItem_android_checkable)) {
                this.r = fdgVarObtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_checkable, false) ? 1 : 0;
            } else {
                this.r = this.e;
            }
            this.s = fdgVarObtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_checked, false);
            this.t = fdgVarObtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_visible, this.f);
            this.u = fdgVarObtainStyledAttributes.getBoolean(R.styleable.MenuItem_android_enabled, this.g);
            this.v = fdgVarObtainStyledAttributes.getInt(R.styleable.MenuItem_showAsAction, -1);
            this.z = fdgVarObtainStyledAttributes.getString(R.styleable.MenuItem_android_onClick);
            this.w = fdgVarObtainStyledAttributes.getResourceId(R.styleable.MenuItem_actionLayout, 0);
            this.x = fdgVarObtainStyledAttributes.getString(R.styleable.MenuItem_actionViewClass);
            String string = fdgVarObtainStyledAttributes.getString(R.styleable.MenuItem_actionProviderClass);
            this.y = string;
            boolean z = string != null;
            if (z && this.w == 0 && this.x == null) {
                this.A = (y8) newInstance(string, yqf.k, yqf.this.b);
            } else {
                if (z) {
                    Log.w(yqf.e, "Ignoring attribute 'actionProviderClass'. Action view already specified.");
                }
                this.A = null;
            }
            this.B = fdgVarObtainStyledAttributes.getText(R.styleable.MenuItem_contentDescription);
            this.C = fdgVarObtainStyledAttributes.getText(R.styleable.MenuItem_tooltipText);
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.MenuItem_iconTintMode)) {
                this.E = ej4.parseTintMode(fdgVarObtainStyledAttributes.getInt(R.styleable.MenuItem_iconTintMode, -1), this.E);
            } else {
                this.E = null;
            }
            if (fdgVarObtainStyledAttributes.hasValue(R.styleable.MenuItem_iconTint)) {
                this.D = fdgVarObtainStyledAttributes.getColorStateList(R.styleable.MenuItem_iconTint);
            } else {
                this.D = null;
            }
            fdgVarObtainStyledAttributes.recycle();
            this.h = false;
        }

        public void resetGroup() {
            this.b = 0;
            this.c = 0;
            this.d = 0;
            this.e = 0;
            this.f = true;
            this.g = true;
        }
    }

    static {
        Class<?>[] clsArr = {Context.class};
        j = clsArr;
        k = clsArr;
    }

    public yqf(Context context) {
        super(context);
        this.c = context;
        Object[] objArr = {context};
        this.a = objArr;
        this.b = objArr;
    }

    private Object findRealOwner(Object obj) {
        return (!(obj instanceof Activity) && (obj instanceof ContextWrapper)) ? findRealOwner(((ContextWrapper) obj).getBaseContext()) : obj;
    }

    private void parseMenu(XmlPullParser xmlPullParser, AttributeSet attributeSet, Menu menu) throws XmlPullParserException, IOException {
        b bVar = new b(menu);
        int eventType = xmlPullParser.getEventType();
        do {
            if (eventType == 2) {
                String name = xmlPullParser.getName();
                if (name.equals(f)) {
                    eventType = xmlPullParser.next();
                    break;
                }
                throw new RuntimeException("Expecting menu, got " + name);
            }
            eventType = xmlPullParser.next();
        } while (eventType != 1);
        boolean z = false;
        boolean z2 = false;
        String str = null;
        while (!z) {
            if (eventType == 1) {
                throw new RuntimeException("Unexpected end of document");
            }
            if (eventType != 2) {
                if (eventType == 3) {
                    String name2 = xmlPullParser.getName();
                    if (z2 && name2.equals(str)) {
                        z2 = false;
                        str = null;
                    } else if (name2.equals("group")) {
                        bVar.resetGroup();
                    } else if (name2.equals("item")) {
                        if (!bVar.hasAddedItem()) {
                            y8 y8Var = bVar.A;
                            if (y8Var == null || !y8Var.hasSubMenu()) {
                                bVar.addItem();
                            } else {
                                bVar.addSubMenuItem();
                            }
                        }
                    } else if (name2.equals(f)) {
                        z = true;
                    }
                }
            } else if (!z2) {
                String name3 = xmlPullParser.getName();
                if (name3.equals("group")) {
                    bVar.readGroup(attributeSet);
                } else if (name3.equals("item")) {
                    bVar.readItem(attributeSet);
                } else if (name3.equals(f)) {
                    parseMenu(xmlPullParser, attributeSet, bVar.addSubMenuItem());
                } else {
                    str = name3;
                    z2 = true;
                }
            }
            eventType = xmlPullParser.next();
        }
    }

    public Object a() {
        if (this.d == null) {
            this.d = findRealOwner(this.c);
        }
        return this.d;
    }

    @Override // android.view.MenuInflater
    public void inflate(@zj8 int i2, Menu menu) {
        if (!(menu instanceof xqf)) {
            super.inflate(i2, menu);
            return;
        }
        XmlResourceParser layout = null;
        try {
            try {
                try {
                    layout = this.c.getResources().getLayout(i2);
                    parseMenu(layout, Xml.asAttributeSet(layout), menu);
                    if (layout != null) {
                        layout.close();
                    }
                } catch (IOException e2) {
                    throw new InflateException("Error inflating menu XML", e2);
                }
            } catch (XmlPullParserException e3) {
                throw new InflateException("Error inflating menu XML", e3);
            }
        } catch (Throwable th) {
            if (layout != null) {
                layout.close();
            }
            throw th;
        }
    }
}
