package androidx.transition;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.util.Xml;
import android.view.InflateException;
import android.view.ViewGroup;
import defpackage.kya;
import defpackage.nrf;
import defpackage.pvg;
import defpackage.q2c;
import defpackage.qh0;
import defpackage.qx;
import defpackage.svg;
import defpackage.t60;
import java.io.IOException;
import java.lang.reflect.Constructor;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes3.dex */
public class s {
    public static final Class<?>[] b = {Context.class, AttributeSet.class};
    public static final t60<String, Constructor<?>> c = new t60<>();
    public final Context a;

    private s(@kya Context context) {
        this.a = context;
    }

    private Object createCustom(AttributeSet attributeSet, Class<?> cls, String str) {
        Object objNewInstance;
        Class<? extends U> clsAsSubclass;
        String attributeValue = attributeSet.getAttributeValue(null, "class");
        if (attributeValue == null) {
            throw new InflateException(str + " tag must have a 'class' attribute");
        }
        try {
            t60<String, Constructor<?>> t60Var = c;
            synchronized (t60Var) {
                try {
                    Constructor<?> constructor = t60Var.get(attributeValue);
                    if (constructor == null && (clsAsSubclass = Class.forName(attributeValue, false, this.a.getClassLoader()).asSubclass(cls)) != 0) {
                        constructor = clsAsSubclass.getConstructor(b);
                        constructor.setAccessible(true);
                        t60Var.put(attributeValue, constructor);
                    }
                    objNewInstance = constructor.newInstance(this.a, attributeSet);
                } catch (Throwable th) {
                    throw th;
                }
            }
            return objNewInstance;
        } catch (Exception e) {
            throw new InflateException("Could not instantiate " + cls + " class " + attributeValue, e);
        }
    }

    private q createTransitionFromXml(XmlPullParser xmlPullParser, AttributeSet attributeSet, q qVar) throws XmlPullParserException, IOException {
        q vVar;
        int depth = xmlPullParser.getDepth();
        v vVar2 = qVar instanceof v ? (v) qVar : null;
        loop0: while (true) {
            vVar = null;
            while (true) {
                int next = xmlPullParser.next();
                if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                    break loop0;
                }
                if (next == 2) {
                    String name = xmlPullParser.getName();
                    if ("fade".equals(name)) {
                        vVar = new i(this.a, attributeSet);
                    } else if ("changeBounds".equals(name)) {
                        vVar = new c(this.a, attributeSet);
                    } else if ("slide".equals(name)) {
                        vVar = new o(this.a, attributeSet);
                    } else if ("explode".equals(name)) {
                        vVar = new h(this.a, attributeSet);
                    } else if ("changeImageTransform".equals(name)) {
                        vVar = new e(this.a, attributeSet);
                    } else if ("changeTransform".equals(name)) {
                        vVar = new g(this.a, attributeSet);
                    } else if ("changeClipBounds".equals(name)) {
                        vVar = new d(this.a, attributeSet);
                    } else if (svg.h.f.equals(name)) {
                        vVar = new qh0(this.a, attributeSet);
                    } else if ("changeScroll".equals(name)) {
                        vVar = new f(this.a, attributeSet);
                    } else if ("transitionSet".equals(name)) {
                        vVar = new v(this.a, attributeSet);
                    } else if (qx.o1.equals(name)) {
                        vVar = (q) createCustom(attributeSet, q.class, qx.o1);
                    } else if ("targets".equals(name)) {
                        getTargetIds(xmlPullParser, attributeSet, qVar);
                    } else if ("arcMotion".equals(name)) {
                        if (qVar == null) {
                            throw new RuntimeException("Invalid use of arcMotion element");
                        }
                        qVar.setPathMotion(new b(this.a, attributeSet));
                    } else if ("pathMotion".equals(name)) {
                        if (qVar == null) {
                            throw new RuntimeException("Invalid use of pathMotion element");
                        }
                        qVar.setPathMotion((q2c) createCustom(attributeSet, q2c.class, "pathMotion"));
                    } else {
                        if (!"patternPathMotion".equals(name)) {
                            throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                        }
                        if (qVar == null) {
                            throw new RuntimeException("Invalid use of patternPathMotion element");
                        }
                        qVar.setPathMotion(new m(this.a, attributeSet));
                    }
                    if (vVar == null) {
                        continue;
                    } else {
                        if (!xmlPullParser.isEmptyElementTag()) {
                            createTransitionFromXml(xmlPullParser, attributeSet, vVar);
                        }
                        if (vVar2 != null) {
                            break;
                        }
                        if (qVar != null) {
                            throw new InflateException("Could not add transition to another transition.");
                        }
                    }
                }
            }
            vVar2.addTransition(vVar);
        }
        return vVar;
    }

    private u createTransitionManagerFromXml(XmlPullParser xmlPullParser, AttributeSet attributeSet, ViewGroup viewGroup) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        u uVar = null;
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                break;
            }
            if (next == 2) {
                String name = xmlPullParser.getName();
                if (name.equals("transitionManager")) {
                    uVar = new u();
                } else {
                    if (!name.equals(qx.o1) || uVar == null) {
                        throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                    }
                    loadTransition(attributeSet, xmlPullParser, viewGroup, uVar);
                }
            }
        }
        return uVar;
    }

    public static s from(Context context) {
        return new s(context);
    }

    @nrf({"RestrictedApi"})
    private void getTargetIds(XmlPullParser xmlPullParser, AttributeSet attributeSet, q qVar) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth();
        while (true) {
            int next = xmlPullParser.next();
            if ((next == 3 && xmlPullParser.getDepth() <= depth) || next == 1) {
                return;
            }
            if (next == 2) {
                if (!xmlPullParser.getName().equals("target")) {
                    throw new RuntimeException("Unknown scene name: " + xmlPullParser.getName());
                }
                TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(attributeSet, p.a);
                int namedResourceId = pvg.getNamedResourceId(typedArrayObtainStyledAttributes, xmlPullParser, "targetId", 1, 0);
                if (namedResourceId != 0) {
                    qVar.addTarget(namedResourceId);
                } else {
                    int namedResourceId2 = pvg.getNamedResourceId(typedArrayObtainStyledAttributes, xmlPullParser, "excludeId", 2, 0);
                    if (namedResourceId2 != 0) {
                        qVar.excludeTarget(namedResourceId2, true);
                    } else {
                        String namedString = pvg.getNamedString(typedArrayObtainStyledAttributes, xmlPullParser, "targetName", 4);
                        if (namedString != null) {
                            qVar.addTarget(namedString);
                        } else {
                            String namedString2 = pvg.getNamedString(typedArrayObtainStyledAttributes, xmlPullParser, "excludeName", 5);
                            if (namedString2 != null) {
                                qVar.excludeTarget(namedString2, true);
                            } else {
                                String namedString3 = pvg.getNamedString(typedArrayObtainStyledAttributes, xmlPullParser, "excludeClass", 3);
                                if (namedString3 != null) {
                                    try {
                                        qVar.excludeTarget(Class.forName(namedString3), true);
                                    } catch (ClassNotFoundException e) {
                                        typedArrayObtainStyledAttributes.recycle();
                                        throw new RuntimeException("Could not create " + namedString3, e);
                                    }
                                } else {
                                    String namedString4 = pvg.getNamedString(typedArrayObtainStyledAttributes, xmlPullParser, "targetClass", 0);
                                    if (namedString4 != null) {
                                        qVar.addTarget(Class.forName(namedString4));
                                    }
                                }
                            }
                        }
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }
        }
    }

    @nrf({"RestrictedApi"})
    private void loadTransition(AttributeSet attributeSet, XmlPullParser xmlPullParser, ViewGroup viewGroup, u uVar) throws Resources.NotFoundException {
        q qVarInflateTransition;
        TypedArray typedArrayObtainStyledAttributes = this.a.obtainStyledAttributes(attributeSet, p.b);
        int namedResourceId = pvg.getNamedResourceId(typedArrayObtainStyledAttributes, xmlPullParser, qx.o1, 2, -1);
        int namedResourceId2 = pvg.getNamedResourceId(typedArrayObtainStyledAttributes, xmlPullParser, "fromScene", 0, -1);
        n sceneForLayout = namedResourceId2 < 0 ? null : n.getSceneForLayout(viewGroup, namedResourceId2, this.a);
        int namedResourceId3 = pvg.getNamedResourceId(typedArrayObtainStyledAttributes, xmlPullParser, "toScene", 1, -1);
        n sceneForLayout2 = namedResourceId3 >= 0 ? n.getSceneForLayout(viewGroup, namedResourceId3, this.a) : null;
        if (namedResourceId >= 0 && (qVarInflateTransition = inflateTransition(namedResourceId)) != null) {
            if (sceneForLayout2 == null) {
                throw new RuntimeException("No toScene for transition ID " + namedResourceId);
            }
            if (sceneForLayout == null) {
                uVar.setTransition(sceneForLayout2, qVarInflateTransition);
            } else {
                uVar.setTransition(sceneForLayout, sceneForLayout2, qVarInflateTransition);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    public q inflateTransition(int i) {
        XmlResourceParser xml = this.a.getResources().getXml(i);
        try {
            try {
                q qVarCreateTransitionFromXml = createTransitionFromXml(xml, Xml.asAttributeSet(xml), null);
                xml.close();
                return qVarCreateTransitionFromXml;
            } catch (IOException e) {
                throw new InflateException(xml.getPositionDescription() + ": " + e.getMessage(), e);
            } catch (XmlPullParserException e2) {
                throw new InflateException(e2.getMessage(), e2);
            }
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }

    public u inflateTransitionManager(int i, ViewGroup viewGroup) {
        XmlResourceParser xml = this.a.getResources().getXml(i);
        try {
            try {
                u uVarCreateTransitionManagerFromXml = createTransitionManagerFromXml(xml, Xml.asAttributeSet(xml), viewGroup);
                xml.close();
                return uVarCreateTransitionManagerFromXml;
            } catch (IOException e) {
                InflateException inflateException = new InflateException(xml.getPositionDescription() + ": " + e.getMessage());
                inflateException.initCause(e);
                throw inflateException;
            } catch (XmlPullParserException e2) {
                InflateException inflateException2 = new InflateException(e2.getMessage());
                inflateException2.initCause(e2);
                throw inflateException2;
            }
        } catch (Throwable th) {
            xml.close();
            throw th;
        }
    }
}
