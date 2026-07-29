package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.util.Xml;
import android.view.MotionEvent;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.AccelerateInterpolator;
import android.view.animation.AnimationUtils;
import android.view.animation.AnticipateInterpolator;
import android.view.animation.BounceInterpolator;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.Interpolator;
import android.view.animation.OvershootInterpolator;
import androidx.constraintlayout.widget.R;
import defpackage.de8;
import defpackage.dn4;
import defpackage.itg;
import defpackage.ld8;
import defpackage.li3;
import defpackage.rc4;
import defpackage.wja;
import defpackage.xnb;
import defpackage.zia;
import java.io.IOException;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final int A = -1;
    public static final int B = -2;
    public static final int C = -1;
    public static final int D = 0;
    public static final int E = 1;
    public static final int F = 2;
    public static final String G = "MotionScene";
    public static final String H = "Transition";
    public static final String I = "OnSwipe";
    public static final String J = "OnClick";
    public static final String K = "StateSet";
    public static final String L = "Include";
    public static final String M = "include";
    public static final String N = "KeyFrameSet";
    public static final String O = "ConstraintSet";
    public static final String P = "ViewTransition";
    public static final int Q = 0;
    public static final int R = 1;
    public static final int S = 2;
    public static final int T = 3;
    public static final int U = 4;
    public static final int V = 5;
    public static final int W = 6;
    public static final String v = "MotionScene";
    public static final boolean w = false;
    public static final int x = 8;
    public static final int y = 0;
    public static final int z = 1;
    public final MotionLayout a;
    public MotionEvent n;
    public MotionLayout.i q;
    public boolean r;
    public final g s;
    public float t;
    public float u;
    public androidx.constraintlayout.widget.f b = null;
    public C0119b c = null;
    public boolean d = false;
    public ArrayList<C0119b> e = new ArrayList<>();
    public C0119b f = null;
    public ArrayList<C0119b> g = new ArrayList<>();
    public SparseArray<androidx.constraintlayout.widget.d> h = new SparseArray<>();
    public HashMap<String, Integer> i = new HashMap<>();
    public SparseIntArray j = new SparseIntArray();
    public boolean k = false;
    public int l = 400;
    public int m = 0;
    public boolean o = false;
    public boolean p = false;

    public class a implements Interpolator {
        public final /* synthetic */ dn4 a;

        public a(final b this$0, final dn4 val$easing) {
            this.a = val$easing;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float v) {
            return (float) this.a.get(v);
        }
    }

    public b(MotionLayout layout) {
        this.a = layout;
        this.s = new g(layout);
    }

    private int getId(Context context, String idString) {
        int identifier;
        if (idString.contains(rc4.b)) {
            identifier = context.getResources().getIdentifier(idString.substring(idString.indexOf(47) + 1), "id", context.getPackageName());
            if (this.k) {
                System.out.println("id getMap res = " + identifier);
            }
        } else {
            identifier = -1;
        }
        if (identifier != -1) {
            return identifier;
        }
        if (idString.length() > 1) {
            return Integer.parseInt(idString.substring(1));
        }
        Log.e("MotionScene", "error in parsing id");
        return identifier;
    }

    private int getIndex(C0119b transition) {
        int i = transition.a;
        if (i == -1) {
            throw new IllegalArgumentException("The transition must have an id");
        }
        for (int i2 = 0; i2 < this.e.size(); i2++) {
            if (this.e.get(i2).a == i) {
                return i2;
            }
        }
        return -1;
    }

    private int getRealID(int stateId) {
        int iStateGetConstraintID;
        androidx.constraintlayout.widget.f fVar = this.b;
        return (fVar == null || (iStateGetConstraintID = fVar.stateGetConstraintID(stateId, -1, -1)) == -1) ? stateId : iStateGetConstraintID;
    }

    private boolean hasCycleDependency(int key) {
        int i = this.j.get(key);
        int size = this.j.size();
        while (i > 0) {
            if (i == key) {
                return true;
            }
            int i2 = size - 1;
            if (size < 0) {
                return true;
            }
            i = this.j.get(i);
            size = i2;
        }
        return false;
    }

    private boolean isProcessingTouch() {
        return this.q != null;
    }

    public static String l(Context context, int resourceId, XmlPullParser pullParser) {
        return ".(" + li3.getName(context, resourceId) + ".xml:" + pullParser.getLineNumber() + ") \"" + pullParser.getName() + "\"";
    }

    /* JADX WARN: Code duplicated, block: B:50:0x00ab  */
    private void load(Context context, int resourceId) {
        XmlResourceParser xml = context.getResources().getXml(resourceId);
        try {
            int eventType = xml.getEventType();
            C0119b c0119b = null;
            while (true) {
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    if (this.k) {
                        System.out.println("parsing = " + name);
                    }
                    switch (name) {
                        case "MotionScene":
                            parseMotionSceneTags(context, xml);
                            break;
                        case "Transition":
                            ArrayList<C0119b> arrayList = this.e;
                            c0119b = new C0119b(this, context, xml);
                            arrayList.add(c0119b);
                            if (this.c == null && !c0119b.b) {
                                this.c = c0119b;
                                if (c0119b.l != null) {
                                    this.c.l.setRTL(this.r);
                                }
                            }
                            if (!c0119b.b) {
                                break;
                            } else {
                                if (c0119b.c == -1) {
                                    this.f = c0119b;
                                } else {
                                    this.g.add(c0119b);
                                }
                                this.e.remove(c0119b);
                                break;
                            }
                            break;
                        case "OnSwipe":
                            if (c0119b == null) {
                                String resourceEntryName = context.getResources().getResourceEntryName(resourceId);
                                int lineNumber = xml.getLineNumber();
                                StringBuilder sb = new StringBuilder();
                                sb.append(" OnSwipe (");
                                sb.append(resourceEntryName);
                                sb.append(".xml:");
                                sb.append(lineNumber);
                                sb.append(wja.d);
                            }
                            if (c0119b == null) {
                                break;
                            } else {
                                c0119b.l = new c(context, this.a, xml);
                                break;
                            }
                            break;
                        case "OnClick":
                            if (c0119b == null) {
                                break;
                            } else {
                                c0119b.addOnClick(context, xml);
                                break;
                            }
                            break;
                        case "StateSet":
                            this.b = new androidx.constraintlayout.widget.f(context, xml);
                            break;
                        case "ConstraintSet":
                            parseConstraintSet(context, xml);
                            break;
                        case "include":
                        case "Include":
                            parseInclude(context, xml);
                            break;
                        case "KeyFrameSet":
                            de8 de8Var = new de8(context, xml);
                            if (c0119b == null) {
                                break;
                            } else {
                                c0119b.k.add(de8Var);
                                break;
                            }
                            break;
                        case "ViewTransition":
                            this.s.add(new f(context, xml));
                            break;
                    }
                }
                eventType = xml.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:31:0x0098  */
    /* JADX WARN: Code duplicated, block: B:9:0x0046  */
    private int parseConstraintSet(Context context, XmlPullParser parser) {
        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
        dVar.setForceId(false);
        int attributeCount = parser.getAttributeCount();
        int id = -1;
        int id2 = -1;
        for (int i = 0; i < attributeCount; i++) {
            String attributeName = parser.getAttributeName(i);
            String attributeValue = parser.getAttributeValue(i);
            if (this.k) {
                System.out.println("id string = " + attributeValue);
            }
            attributeName.hashCode();
            switch (attributeName) {
                case "deriveConstraintsFrom":
                    id2 = getId(context, attributeValue);
                    break;
                case "constraintRotate":
                    try {
                        dVar.d = Integer.parseInt(attributeValue);
                        break;
                    } catch (NumberFormatException unused) {
                        attributeValue.hashCode();
                        switch (attributeValue) {
                            case "x_left":
                                dVar.d = 4;
                                break;
                            case "left":
                                dVar.d = 2;
                                break;
                            case "none":
                                dVar.d = 0;
                                break;
                            case "right":
                                dVar.d = 1;
                                break;
                            case "x_right":
                                dVar.d = 3;
                                break;
                        }
                        break;
                    }
                    break;
                case "id":
                    id = getId(context, attributeValue);
                    this.i.put(stripID(attributeValue), Integer.valueOf(id));
                    dVar.b = li3.getName(context, id);
                    break;
                default:
                    break;
            }
        }
        if (id != -1) {
            if (this.a.X1 != 0) {
                dVar.setValidateOnParse(true);
            }
            dVar.load(context, parser);
            if (id2 != -1) {
                this.j.put(id, id2);
            }
            this.h.put(id, dVar);
        }
        return id;
    }

    private void parseInclude(Context context, XmlPullParser mainParser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(mainParser), R.styleable.include);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.include_constraintSet) {
                parseInclude(context, typedArrayObtainStyledAttributes.getResourceId(index, -1));
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void parseMotionSceneTags(Context context, XmlPullParser parser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.MotionScene);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i = 0; i < indexCount; i++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i);
            if (index == R.styleable.MotionScene_defaultDuration) {
                int i2 = typedArrayObtainStyledAttributes.getInt(index, this.l);
                this.l = i2;
                if (i2 < 8) {
                    this.l = 8;
                }
            } else if (index == R.styleable.MotionScene_layoutDuringTransition) {
                this.m = typedArrayObtainStyledAttributes.getInteger(index, 0);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    private void readConstraintChain(int key, MotionLayout motionLayout) {
        androidx.constraintlayout.widget.d dVar = this.h.get(key);
        dVar.c = dVar.b;
        int i = this.j.get(key);
        if (i > 0) {
            readConstraintChain(i, motionLayout);
            androidx.constraintlayout.widget.d dVar2 = this.h.get(i);
            if (dVar2 == null) {
                Log.e("MotionScene", "ERROR! invalid deriveConstraintsFrom: @id/" + li3.getName(this.a.getContext(), i));
                return;
            }
            dVar.c += rc4.b + dVar2.c;
            dVar.readFallback(dVar2);
        } else {
            dVar.c += "  layout";
            dVar.readFallback(motionLayout);
        }
        dVar.applyDeltaFrom(dVar);
    }

    public static String stripID(String id) {
        if (id == null) {
            return "";
        }
        int iIndexOf = id.indexOf(47);
        return iIndexOf < 0 ? id : id.substring(iIndexOf + 1);
    }

    public void A(float dx, float dy) {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return;
        }
        this.c.l.m(dx, dy);
    }

    public void B(MotionEvent event, int currentState, MotionLayout motionLayout) {
        MotionLayout.i iVar;
        MotionEvent motionEvent;
        RectF rectF = new RectF();
        if (this.q == null) {
            this.q = this.a.Q();
        }
        this.q.addMovement(event);
        if (currentState != -1) {
            int action = event.getAction();
            boolean z2 = false;
            if (action == 0) {
                this.t = event.getRawX();
                this.u = event.getRawY();
                this.n = event;
                this.o = false;
                if (this.c.l != null) {
                    RectF rectFB = this.c.l.b(this.a, rectF);
                    if (rectFB != null && !rectFB.contains(this.n.getX(), this.n.getY())) {
                        this.n = null;
                        this.o = true;
                        return;
                    }
                    RectF rectFG = this.c.l.g(this.a, rectF);
                    if (rectFG == null || rectFG.contains(this.n.getX(), this.n.getY())) {
                        this.p = false;
                    } else {
                        this.p = true;
                    }
                    this.c.l.o(this.t, this.u);
                    return;
                }
                return;
            }
            if (action == 2 && !this.o) {
                float rawY = event.getRawY() - this.u;
                float rawX = event.getRawX() - this.t;
                if ((rawX == 0.0d && rawY == 0.0d) || (motionEvent = this.n) == null) {
                    return;
                }
                C0119b c0119bBestTransitionFor = bestTransitionFor(currentState, rawX, rawY, motionEvent);
                if (c0119bBestTransitionFor != null) {
                    motionLayout.setTransition(c0119bBestTransitionFor);
                    RectF rectFG2 = this.c.l.g(this.a, rectF);
                    if (rectFG2 != null && !rectFG2.contains(this.n.getX(), this.n.getY())) {
                        z2 = true;
                    }
                    this.p = z2;
                    this.c.l.p(this.t, this.u);
                }
            }
        }
        if (this.o) {
            return;
        }
        C0119b c0119b = this.c;
        if (c0119b != null && c0119b.l != null && !this.p) {
            this.c.l.j(event, this.q, currentState, this);
        }
        this.t = event.getRawX();
        this.u = event.getRawY();
        if (event.getAction() != 1 || (iVar = this.q) == null) {
            return;
        }
        iVar.recycle();
        this.q = null;
        int i = motionLayout.F1;
        if (i != -1) {
            f(motionLayout, i);
        }
    }

    public void C(MotionLayout motionLayout) {
        for (int i = 0; i < this.h.size(); i++) {
            int iKeyAt = this.h.keyAt(i);
            if (hasCycleDependency(iKeyAt)) {
                Log.e("MotionScene", "Cannot be derived from yourself");
                return;
            }
            readConstraintChain(iKeyAt, motionLayout);
        }
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0039  */
    /* JADX WARN: Code duplicated, block: B:40:0x007b  */
    /* JADX WARN: Code duplicated, block: B:45:0x0096  */
    /* JADX WARN: Code duplicated, block: B:48:0x006d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:56:0x0087 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:58:0x0075 A[SYNTHETIC] */
    public void D(int beginId, int endId) {
        int iStateGetConstraintID;
        int iStateGetConstraintID2;
        C0119b c0119b;
        Iterator<C0119b> it;
        C0119b c0119b2;
        C0119b c0119b3;
        C0119b next;
        androidx.constraintlayout.widget.f fVar = this.b;
        if (fVar != null) {
            iStateGetConstraintID = fVar.stateGetConstraintID(beginId, -1, -1);
            if (iStateGetConstraintID == -1) {
                iStateGetConstraintID = beginId;
            }
            iStateGetConstraintID2 = this.b.stateGetConstraintID(endId, -1, -1);
            if (iStateGetConstraintID2 == -1) {
            }
            c0119b = this.c;
            if (c0119b == null && c0119b.c == endId && this.c.d == beginId) {
                return;
            }
            it = this.e.iterator();
            while (true) {
                if (it.hasNext()) {
                    c0119b2 = this.f;
                    for (C0119b c0119b4 : this.g) {
                        if (c0119b4.c == endId) {
                            c0119b2 = c0119b4;
                        }
                    }
                    c0119b3 = new C0119b(this, c0119b2);
                    c0119b3.d = iStateGetConstraintID;
                    c0119b3.c = iStateGetConstraintID2;
                    if (iStateGetConstraintID != -1) {
                        this.e.add(c0119b3);
                    }
                    this.c = c0119b3;
                    return;
                }
                next = it.next();
                if ((next.c != iStateGetConstraintID2 && next.d == iStateGetConstraintID) || (next.c == endId && next.d == beginId)) {
                    break;
                }
            }
            this.c = next;
            if (next != null || next.l == null) {
            }
            this.c.l.setRTL(this.r);
            return;
        }
        iStateGetConstraintID = beginId;
        iStateGetConstraintID2 = endId;
        c0119b = this.c;
        if (c0119b == null) {
        }
        it = this.e.iterator();
        while (true) {
            if (it.hasNext()) {
                c0119b2 = this.f;
                while (r3.hasNext()) {
                    if (c0119b4.c == endId) {
                        c0119b2 = c0119b4;
                    }
                }
                c0119b3 = new C0119b(this, c0119b2);
                c0119b3.d = iStateGetConstraintID;
                c0119b3.c = iStateGetConstraintID2;
                if (iStateGetConstraintID != -1) {
                    this.e.add(c0119b3);
                }
                this.c = c0119b3;
                return;
            }
            next = it.next();
            if (next.c != iStateGetConstraintID2) {
            }
        }
        this.c = next;
        if (next != null) {
        }
    }

    public void E() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return;
        }
        this.c.l.q();
    }

    public boolean F() {
        Iterator<C0119b> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().l != null) {
                return true;
            }
        }
        C0119b c0119b = this.c;
        return (c0119b == null || c0119b.l == null) ? false : true;
    }

    public void addOnClickListeners(MotionLayout motionLayout, int currentState) {
        for (C0119b c0119b : this.e) {
            if (c0119b.m.size() > 0) {
                Iterator it = c0119b.m.iterator();
                while (it.hasNext()) {
                    ((C0119b.a) it.next()).removeOnClickListeners(motionLayout);
                }
            }
        }
        for (C0119b c0119b2 : this.g) {
            if (c0119b2.m.size() > 0) {
                Iterator it2 = c0119b2.m.iterator();
                while (it2.hasNext()) {
                    ((C0119b.a) it2.next()).removeOnClickListeners(motionLayout);
                }
            }
        }
        for (C0119b c0119b3 : this.e) {
            if (c0119b3.m.size() > 0) {
                Iterator it3 = c0119b3.m.iterator();
                while (it3.hasNext()) {
                    ((C0119b.a) it3.next()).addOnClickListeners(motionLayout, currentState, c0119b3);
                }
            }
        }
        for (C0119b c0119b4 : this.g) {
            if (c0119b4.m.size() > 0) {
                Iterator it4 = c0119b4.m.iterator();
                while (it4.hasNext()) {
                    ((C0119b.a) it4.next()).addOnClickListeners(motionLayout, currentState, c0119b4);
                }
            }
        }
    }

    public void addTransition(C0119b transition) {
        int index = getIndex(transition);
        if (index == -1) {
            this.e.add(transition);
        } else {
            this.e.set(index, transition);
        }
    }

    public boolean applyViewTransition(int viewTransitionId, zia motionController) {
        return this.s.d(viewTransitionId, motionController);
    }

    public C0119b bestTransitionFor(int currentState, float dx, float dy, MotionEvent lastTouchDown) {
        if (currentState == -1) {
            return this.c;
        }
        List<C0119b> transitionsWithState = getTransitionsWithState(currentState);
        RectF rectF = new RectF();
        float f = 0.0f;
        C0119b c0119b = null;
        for (C0119b c0119b2 : transitionsWithState) {
            if (!c0119b2.o && c0119b2.l != null) {
                c0119b2.l.setRTL(this.r);
                RectF rectFG = c0119b2.l.g(this.a, rectF);
                if (rectFG == null || lastTouchDown == null || rectFG.contains(lastTouchDown.getX(), lastTouchDown.getY())) {
                    RectF rectFB = c0119b2.l.b(this.a, rectF);
                    if (rectFB == null || lastTouchDown == null || rectFB.contains(lastTouchDown.getX(), lastTouchDown.getY())) {
                        float fA = c0119b2.l.a(dx, dy);
                        if (c0119b2.l.l && lastTouchDown != null) {
                            float x2 = lastTouchDown.getX() - c0119b2.l.i;
                            float y2 = lastTouchDown.getY() - c0119b2.l.j;
                            fA = ((float) (Math.atan2(dy + y2, dx + x2) - Math.atan2(x2, y2))) * 10.0f;
                        }
                        float f2 = fA * (c0119b2.c == currentState ? -1.0f : 1.1f);
                        if (f2 > f) {
                            c0119b = c0119b2;
                            f = f2;
                        }
                    }
                }
            }
        }
        return c0119b;
    }

    public void disableAutoTransition(boolean disable) {
        this.d = disable;
    }

    public void enableViewTransition(int id, boolean enable) {
        this.s.e(id, enable);
    }

    public boolean f(MotionLayout motionLayout, int currentState) {
        C0119b c0119b;
        if (isProcessingTouch() || this.d) {
            return false;
        }
        for (C0119b c0119b2 : this.e) {
            if (c0119b2.n != 0 && ((c0119b = this.c) != c0119b2 || !c0119b.isTransitionFlag(2))) {
                if (currentState == c0119b2.d && (c0119b2.n == 4 || c0119b2.n == 2)) {
                    MotionLayout.m mVar = MotionLayout.m.FINISHED;
                    motionLayout.setState(mVar);
                    motionLayout.setTransition(c0119b2);
                    if (c0119b2.n == 4) {
                        motionLayout.transitionToEnd();
                        motionLayout.setState(MotionLayout.m.SETUP);
                        motionLayout.setState(MotionLayout.m.MOVING);
                    } else {
                        motionLayout.setProgress(1.0f);
                        motionLayout.K(true);
                        motionLayout.setState(MotionLayout.m.SETUP);
                        motionLayout.setState(MotionLayout.m.MOVING);
                        motionLayout.setState(mVar);
                        motionLayout.R();
                    }
                    return true;
                }
                if (currentState == c0119b2.c && (c0119b2.n == 3 || c0119b2.n == 1)) {
                    MotionLayout.m mVar2 = MotionLayout.m.FINISHED;
                    motionLayout.setState(mVar2);
                    motionLayout.setTransition(c0119b2);
                    if (c0119b2.n == 3) {
                        motionLayout.transitionToStart();
                        motionLayout.setState(MotionLayout.m.SETUP);
                        motionLayout.setState(MotionLayout.m.MOVING);
                    } else {
                        motionLayout.setProgress(0.0f);
                        motionLayout.K(true);
                        motionLayout.setState(MotionLayout.m.SETUP);
                        motionLayout.setState(MotionLayout.m.MOVING);
                        motionLayout.setState(mVar2);
                        motionLayout.R();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public int g() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0;
        }
        return this.c.l.getAutoCompleteMode();
    }

    public int gatPathMotionArc() {
        C0119b c0119b = this.c;
        if (c0119b != null) {
            return c0119b.p;
        }
        return -1;
    }

    public androidx.constraintlayout.widget.d getConstraintSet(Context context, String id) {
        if (this.k) {
            PrintStream printStream = System.out;
            printStream.println("id " + id);
            printStream.println("size " + this.h.size());
        }
        for (int i = 0; i < this.h.size(); i++) {
            int iKeyAt = this.h.keyAt(i);
            String resourceName = context.getResources().getResourceName(iKeyAt);
            if (this.k) {
                System.out.println("Id for <" + i + "> is <" + resourceName + "> looking for <" + id + ">");
            }
            if (id.equals(resourceName)) {
                return this.h.get(iKeyAt);
            }
        }
        return null;
    }

    public int[] getConstraintSetIds() {
        int size = this.h.size();
        int[] iArr = new int[size];
        for (int i = 0; i < size; i++) {
            iArr[i] = this.h.keyAt(i);
        }
        return iArr;
    }

    public ArrayList<C0119b> getDefinedTransitions() {
        return this.e;
    }

    public int getDuration() {
        C0119b c0119b = this.c;
        return c0119b != null ? c0119b.h : this.l;
    }

    public Interpolator getInterpolator() {
        int i = this.c.e;
        if (i == -2) {
            return AnimationUtils.loadInterpolator(this.a.getContext(), this.c.g);
        }
        if (i == -1) {
            return new a(this, dn4.getInterpolator(this.c.f));
        }
        if (i == 0) {
            return new AccelerateDecelerateInterpolator();
        }
        if (i == 1) {
            return new AccelerateInterpolator();
        }
        if (i == 2) {
            return new DecelerateInterpolator();
        }
        if (i == 4) {
            return new BounceInterpolator();
        }
        if (i == 5) {
            return new OvershootInterpolator();
        }
        if (i != 6) {
            return null;
        }
        return new AnticipateInterpolator();
    }

    public void getKeyFrames(zia motionController) {
        C0119b c0119b = this.c;
        if (c0119b != null) {
            Iterator it = c0119b.k.iterator();
            while (it.hasNext()) {
                ((de8) it.next()).addFrames(motionController);
            }
        } else {
            C0119b c0119b2 = this.f;
            if (c0119b2 != null) {
                Iterator it2 = c0119b2.k.iterator();
                while (it2.hasNext()) {
                    ((de8) it2.next()).addFrames(motionController);
                }
            }
        }
    }

    public float getPathPercent(View view, int position) {
        return 0.0f;
    }

    public float getStaggered() {
        C0119b c0119b = this.c;
        if (c0119b != null) {
            return c0119b.i;
        }
        return 0.0f;
    }

    public C0119b getTransitionById(int id) {
        for (C0119b c0119b : this.e) {
            if (c0119b.a == id) {
                return c0119b;
            }
        }
        return null;
    }

    public List<C0119b> getTransitionsWithState(int stateId) {
        int realID = getRealID(stateId);
        ArrayList arrayList = new ArrayList();
        for (C0119b c0119b : this.e) {
            if (c0119b.d == realID || c0119b.c == realID) {
                arrayList.add(c0119b);
            }
        }
        return arrayList;
    }

    public androidx.constraintlayout.widget.d h(int id) {
        return i(id, -1, -1);
    }

    public androidx.constraintlayout.widget.d i(int id, int width, int height) {
        int iStateGetConstraintID;
        if (this.k) {
            PrintStream printStream = System.out;
            printStream.println("id " + id);
            printStream.println("size " + this.h.size());
        }
        androidx.constraintlayout.widget.f fVar = this.b;
        if (fVar != null && (iStateGetConstraintID = fVar.stateGetConstraintID(id, width, height)) != -1) {
            id = iStateGetConstraintID;
        }
        if (this.h.get(id) != null) {
            return this.h.get(id);
        }
        Log.e("MotionScene", "Warning could not find ConstraintSet id/" + li3.getName(this.a.getContext(), id) + " In MotionScene");
        SparseArray<androidx.constraintlayout.widget.d> sparseArray = this.h;
        return sparseArray.get(sparseArray.keyAt(0));
    }

    public boolean isViewTransitionEnabled(int id) {
        return this.s.g(id);
    }

    public int j() {
        C0119b c0119b = this.c;
        if (c0119b == null) {
            return -1;
        }
        return c0119b.c;
    }

    public ld8 k(Context context, int type, int target, int position) {
        C0119b c0119b = this.c;
        if (c0119b == null) {
            return null;
        }
        for (de8 de8Var : c0119b.k) {
            for (Integer num : de8Var.getKeys()) {
                if (target == num.intValue()) {
                    for (ld8 ld8Var : de8Var.getKeyFramesForView(num.intValue())) {
                        if (ld8Var.a == position && ld8Var.d == type) {
                            return ld8Var;
                        }
                    }
                }
            }
        }
        return null;
    }

    public int lookUpConstraintId(String id) {
        Integer num = this.i.get(id);
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public String lookUpConstraintName(int id) {
        for (Map.Entry<String, Integer> entry : this.i.entrySet()) {
            Integer value = entry.getValue();
            if (value != null && value.intValue() == id) {
                return entry.getKey();
            }
        }
        return null;
    }

    public float m() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0.0f;
        }
        return this.c.l.d();
    }

    public float n() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0.0f;
        }
        return this.c.l.getMaxVelocity();
    }

    public boolean o() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return false;
        }
        return this.c.l.e();
    }

    public float p(float dx, float dy) {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0.0f;
        }
        return this.c.l.f(dx, dy);
    }

    public int q() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0;
        }
        return this.c.l.getSpringBoundary();
    }

    public float r() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0.0f;
        }
        return this.c.l.getSpringDamping();
    }

    public void removeTransition(C0119b transition) {
        int index = getIndex(transition);
        if (index != -1) {
            this.e.remove(index);
        }
    }

    public float s() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0.0f;
        }
        return this.c.l.getSpringMass();
    }

    public void setConstraintSet(int id, androidx.constraintlayout.widget.d set) {
        this.h.put(id, set);
    }

    public void setDuration(int duration) {
        C0119b c0119b = this.c;
        if (c0119b != null) {
            c0119b.setDuration(duration);
        } else {
            this.l = duration;
        }
    }

    public void setKeyframe(View view, int position, String name, Object value) {
        C0119b c0119b = this.c;
        if (c0119b == null) {
            return;
        }
        Iterator it = c0119b.k.iterator();
        while (it.hasNext()) {
            Iterator<ld8> it2 = ((de8) it.next()).getKeyFramesForView(view.getId()).iterator();
            while (it2.hasNext()) {
                if (it2.next().a == position) {
                    if (value != null) {
                    }
                    name.equalsIgnoreCase("app:PerpendicularPath_percent");
                }
            }
        }
    }

    public void setRtl(boolean rtl) {
        this.r = rtl;
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return;
        }
        this.c.l.setRTL(this.r);
    }

    public void setTransition(C0119b transition) {
        this.c = transition;
        if (transition == null || transition.l == null) {
            return;
        }
        this.c.l.setRTL(this.r);
    }

    public float t() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0.0f;
        }
        return this.c.l.getSpringStiffness();
    }

    public float u() {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return 0.0f;
        }
        return this.c.l.getSpringStopThreshold();
    }

    public int v() {
        C0119b c0119b = this.c;
        if (c0119b == null) {
            return -1;
        }
        return c0119b.d;
    }

    public boolean validateLayout(MotionLayout layout) {
        return layout == this.a && layout.A1 == this;
    }

    public void viewTransition(int id, View... view) {
        this.s.k(id, view);
    }

    public int w(int stateId) {
        Iterator<C0119b> it = this.e.iterator();
        while (it.hasNext()) {
            if (it.next().d == stateId) {
                return 0;
            }
        }
        return 1;
    }

    public boolean x(View view, int position) {
        C0119b c0119b = this.c;
        if (c0119b == null) {
            return false;
        }
        Iterator it = c0119b.k.iterator();
        while (it.hasNext()) {
            Iterator<ld8> it2 = ((de8) it.next()).getKeyFramesForView(view.getId()).iterator();
            while (it2.hasNext()) {
                if (it2.next().a == position) {
                    return true;
                }
            }
        }
        return false;
    }

    public void y(boolean changed, int left, int top, int right, int bottom) {
    }

    public void z(float dx, float dy) {
        C0119b c0119b = this.c;
        if (c0119b == null || c0119b.l == null) {
            return;
        }
        this.c.l.l(dx, dy);
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.b$b, reason: collision with other inner class name */
    public static class C0119b {
        public static final int A = -2;
        public static final int B = -1;
        public static final int C = 0;
        public static final int D = 1;
        public static final int E = 2;
        public static final int F = 3;
        public static final int G = 4;
        public static final int H = 5;
        public static final int I = 6;
        public static final int s = 0;
        public static final int t = 1;
        public static final int u = 2;
        public static final int v = 3;
        public static final int w = 4;
        public static final int x = 1;
        public static final int y = 2;
        public static final int z = 4;
        public int a;
        public boolean b;
        public int c;
        public int d;
        public int e;
        public String f;
        public int g;
        public int h;
        public float i;
        public final b j;
        public ArrayList<de8> k;
        public c l;
        public ArrayList<a> m;
        public int n;
        public boolean o;
        public int p;
        public int q;
        public int r;

        public C0119b(b motionScene, C0119b global) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList<>();
            this.l = null;
            this.m = new ArrayList<>();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.j = motionScene;
            this.h = motionScene.l;
            if (global != null) {
                this.p = global.p;
                this.e = global.e;
                this.f = global.f;
                this.g = global.g;
                this.h = global.h;
                this.k = global.k;
                this.i = global.i;
                this.q = global.q;
            }
        }

        private void fill(b motionScene, Context context, TypedArray a2) {
            int indexCount = a2.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = a2.getIndex(i);
                if (index == R.styleable.Transition_constraintSetEnd) {
                    this.c = a2.getResourceId(index, -1);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.c);
                    if (itg.w.equals(resourceTypeName)) {
                        androidx.constraintlayout.widget.d dVar = new androidx.constraintlayout.widget.d();
                        dVar.load(context, this.c);
                        motionScene.h.append(this.c, dVar);
                    } else if ("xml".equals(resourceTypeName)) {
                        this.c = motionScene.parseInclude(context, this.c);
                    }
                } else if (index == R.styleable.Transition_constraintSetStart) {
                    this.d = a2.getResourceId(index, this.d);
                    String resourceTypeName2 = context.getResources().getResourceTypeName(this.d);
                    if (itg.w.equals(resourceTypeName2)) {
                        androidx.constraintlayout.widget.d dVar2 = new androidx.constraintlayout.widget.d();
                        dVar2.load(context, this.d);
                        motionScene.h.append(this.d, dVar2);
                    } else if ("xml".equals(resourceTypeName2)) {
                        this.d = motionScene.parseInclude(context, this.d);
                    }
                } else if (index == R.styleable.Transition_motionInterpolator) {
                    int i2 = a2.peekValue(index).type;
                    if (i2 == 1) {
                        int resourceId = a2.getResourceId(index, -1);
                        this.g = resourceId;
                        if (resourceId != -1) {
                            this.e = -2;
                        }
                    } else if (i2 == 3) {
                        String string = a2.getString(index);
                        this.f = string;
                        if (string != null) {
                            if (string.indexOf(rc4.b) > 0) {
                                this.g = a2.getResourceId(index, -1);
                                this.e = -2;
                            } else {
                                this.e = -1;
                            }
                        }
                    } else {
                        this.e = a2.getInteger(index, this.e);
                    }
                } else if (index == R.styleable.Transition_duration) {
                    int i3 = a2.getInt(index, this.h);
                    this.h = i3;
                    if (i3 < 8) {
                        this.h = 8;
                    }
                } else if (index == R.styleable.Transition_staggered) {
                    this.i = a2.getFloat(index, this.i);
                } else if (index == R.styleable.Transition_autoTransition) {
                    this.n = a2.getInteger(index, this.n);
                } else if (index == R.styleable.Transition_android_id) {
                    this.a = a2.getResourceId(index, this.a);
                } else if (index == R.styleable.Transition_transitionDisable) {
                    this.o = a2.getBoolean(index, this.o);
                } else if (index == R.styleable.Transition_pathMotionArc) {
                    this.p = a2.getInteger(index, -1);
                } else if (index == R.styleable.Transition_layoutDuringTransition) {
                    this.q = a2.getInteger(index, 0);
                } else if (index == R.styleable.Transition_transitionFlags) {
                    this.r = a2.getInteger(index, 0);
                }
            }
            if (this.d == -1) {
                this.b = true;
            }
        }

        private void fillFromAttributeList(b motionScene, Context context, AttributeSet attrs) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, R.styleable.Transition);
            fill(motionScene, context, typedArrayObtainStyledAttributes);
            typedArrayObtainStyledAttributes.recycle();
        }

        public void addKeyFrame(de8 keyFrames) {
            this.k.add(keyFrames);
        }

        public void addOnClick(int id, int action) {
            for (a aVar : this.m) {
                if (aVar.b == id) {
                    aVar.c = action;
                    return;
                }
            }
            this.m.add(new a(this, id, action));
        }

        public String debugString(Context context) {
            String resourceEntryName = this.d == -1 ? "null" : context.getResources().getResourceEntryName(this.d);
            if (this.c == -1) {
                return resourceEntryName + " -> null";
            }
            return resourceEntryName + " -> " + context.getResources().getResourceEntryName(this.c);
        }

        public int getAutoTransition() {
            return this.n;
        }

        public int getDuration() {
            return this.h;
        }

        public int getEndConstraintSetId() {
            return this.c;
        }

        public int getId() {
            return this.a;
        }

        public List<de8> getKeyFrameList() {
            return this.k;
        }

        public int getLayoutDuringTransition() {
            return this.q;
        }

        public List<a> getOnClickList() {
            return this.m;
        }

        public int getPathMotionArc() {
            return this.p;
        }

        public float getStagger() {
            return this.i;
        }

        public int getStartConstraintSetId() {
            return this.d;
        }

        public c getTouchResponse() {
            return this.l;
        }

        public boolean isEnabled() {
            return !this.o;
        }

        public boolean isTransitionFlag(int flag) {
            return (flag & this.r) != 0;
        }

        public void removeOnClick(int id) {
            a next;
            Iterator<a> it = this.m.iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (next.b != id);
            if (next != null) {
                this.m.remove(next);
            }
        }

        public void setAutoTransition(int type) {
            this.n = type;
        }

        public void setDuration(int duration) {
            this.h = Math.max(duration, 8);
        }

        public void setEnable(boolean enable) {
            setEnabled(enable);
        }

        public void setEnabled(boolean enable) {
            this.o = !enable;
        }

        public void setInterpolatorInfo(int interpolator, String interpolatorString, int interpolatorID) {
            this.e = interpolator;
            this.f = interpolatorString;
            this.g = interpolatorID;
        }

        public void setLayoutDuringTransition(int mode) {
            this.q = mode;
        }

        public void setOnSwipe(xnb onSwipe) {
            this.l = onSwipe == null ? null : new c(this.j.a, onSwipe);
        }

        public void setOnTouchUp(int touchUpMode) {
            c touchResponse = getTouchResponse();
            if (touchResponse != null) {
                touchResponse.setTouchUpMode(touchUpMode);
            }
        }

        public void setPathMotionArc(int arcMode) {
            this.p = arcMode;
        }

        public void setStagger(float stagger) {
            this.i = stagger;
        }

        public void setTransitionFlag(int flag) {
            this.r = flag;
        }

        public void addOnClick(Context context, XmlPullParser parser) {
            this.m.add(new a(context, this, parser));
        }

        /* JADX INFO: renamed from: androidx.constraintlayout.motion.widget.b$b$a */
        public static class a implements View.OnClickListener {
            public static final int C = 4096;
            public static final int d = 1;
            public static final int e = 17;
            public static final int f = 16;
            public static final int m = 256;
            public final C0119b a;
            public int b;
            public int c;

            public a(Context context, C0119b transition, XmlPullParser parser) {
                this.b = -1;
                this.c = 17;
                this.a = transition;
                TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.OnClick);
                int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
                for (int i = 0; i < indexCount; i++) {
                    int index = typedArrayObtainStyledAttributes.getIndex(i);
                    if (index == R.styleable.OnClick_targetId) {
                        this.b = typedArrayObtainStyledAttributes.getResourceId(index, this.b);
                    } else if (index == R.styleable.OnClick_clickAction) {
                        this.c = typedArrayObtainStyledAttributes.getInt(index, this.c);
                    }
                }
                typedArrayObtainStyledAttributes.recycle();
            }

            public boolean a(C0119b current, MotionLayout tl) {
                C0119b c0119b = this.a;
                if (c0119b == current) {
                    return true;
                }
                int i = c0119b.c;
                int i2 = this.a.d;
                if (i2 == -1) {
                    return tl.F1 != i;
                }
                int i3 = tl.F1;
                return i3 == i2 || i3 == i;
            }

            public void addOnClickListeners(MotionLayout motionLayout, int i, C0119b c0119b) {
                boolean z;
                View viewFindViewById;
                int i2 = this.b;
                View view = motionLayout;
                if (i2 != -1) {
                    viewFindViewById = motionLayout.findViewById(i2);
                }
                if (view == null) {
                    view = viewFindViewById;
                    Log.e("MotionScene", "OnClick could not find id " + this.b);
                    return;
                }
                int i3 = c0119b.d;
                int i4 = c0119b.c;
                if (i3 == -1) {
                    view = viewFindViewById;
                    view.setOnClickListener(this);
                    return;
                }
                int i5 = this.c;
                boolean z2 = false;
                if ((i5 & 1) == 0 || i != i3) {
                    view = viewFindViewById;
                    z = false;
                } else {
                    z = true;
                }
                boolean z3 = ((i5 & 1) != 0 && i == i3) | z | ((i5 & 256) != 0 && i == i3) | ((i5 & 16) != 0 && i == i4);
                if ((i5 & 4096) != 0 && i == i4) {
                    z2 = true;
                }
                if (z3 || z2) {
                    view.setOnClickListener(this);
                }
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                MotionLayout motionLayout = this.a.j.a;
                if (motionLayout.isInteractionEnabled()) {
                    if (this.a.d == -1) {
                        int currentState = motionLayout.getCurrentState();
                        if (currentState == -1) {
                            motionLayout.transitionToState(this.a.c);
                            return;
                        }
                        C0119b c0119b = new C0119b(this.a.j, this.a);
                        c0119b.d = currentState;
                        c0119b.c = this.a.c;
                        motionLayout.setTransition(c0119b);
                        motionLayout.transitionToEnd();
                        return;
                    }
                    C0119b c0119b2 = this.a.j.c;
                    int i = this.c;
                    boolean z = false;
                    boolean z2 = ((i & 1) == 0 && (i & 256) == 0) ? false : true;
                    boolean z3 = ((i & 16) == 0 && (i & 4096) == 0) ? false : true;
                    if (z2 && z3) {
                        C0119b c0119b3 = this.a.j.c;
                        C0119b c0119b4 = this.a;
                        if (c0119b3 != c0119b4) {
                            motionLayout.setTransition(c0119b4);
                        }
                        if (motionLayout.getCurrentState() != motionLayout.getEndState() && motionLayout.getProgress() <= 0.5f) {
                            z3 = false;
                            z = z2;
                        }
                    } else {
                        z = z2;
                    }
                    if (a(c0119b2, motionLayout)) {
                        if (z && (this.c & 1) != 0) {
                            motionLayout.setTransition(this.a);
                            motionLayout.transitionToEnd();
                            return;
                        }
                        if (z3 && (this.c & 16) != 0) {
                            motionLayout.setTransition(this.a);
                            motionLayout.transitionToStart();
                        } else if (z && (this.c & 256) != 0) {
                            motionLayout.setTransition(this.a);
                            motionLayout.setProgress(1.0f);
                        } else {
                            if (!z3 || (this.c & 4096) == 0) {
                                return;
                            }
                            motionLayout.setTransition(this.a);
                            motionLayout.setProgress(0.0f);
                        }
                    }
                }
            }

            public void removeOnClickListeners(MotionLayout motionLayout) {
                int i = this.b;
                if (i == -1) {
                    return;
                }
                View viewFindViewById = motionLayout.findViewById(i);
                if (viewFindViewById != null) {
                    viewFindViewById.setOnClickListener(null);
                    return;
                }
                Log.e("MotionScene", " (*)  could not find id " + this.b);
            }

            public a(C0119b transition, int id, int action) {
                this.a = transition;
                this.b = id;
                this.c = action;
            }
        }

        public C0119b(int id, b motionScene, int constraintSetStartId, int constraintSetEndId) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList<>();
            this.l = null;
            this.m = new ArrayList<>();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.a = id;
            this.j = motionScene;
            this.d = constraintSetStartId;
            this.c = constraintSetEndId;
            this.h = motionScene.l;
            this.q = motionScene.m;
        }

        public C0119b(b motionScene, Context context, XmlPullParser parser) {
            this.a = -1;
            this.b = false;
            this.c = -1;
            this.d = -1;
            this.e = 0;
            this.f = null;
            this.g = -1;
            this.h = 400;
            this.i = 0.0f;
            this.k = new ArrayList<>();
            this.l = null;
            this.m = new ArrayList<>();
            this.n = 0;
            this.o = false;
            this.p = -1;
            this.q = 0;
            this.r = 0;
            this.h = motionScene.l;
            this.q = motionScene.m;
            this.j = motionScene;
            fillFromAttributeList(motionScene, context, Xml.asAttributeSet(parser));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int parseInclude(Context context, int resourceId) {
        XmlResourceParser xml = context.getResources().getXml(resourceId);
        try {
            for (int eventType = xml.getEventType(); eventType != 1; eventType = xml.next()) {
                String name = xml.getName();
                if (2 == eventType && "ConstraintSet".equals(name)) {
                    return parseConstraintSet(context, xml);
                }
            }
            return -1;
        } catch (IOException e) {
            e.printStackTrace();
            return -1;
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
            return -1;
        }
    }

    public b(Context context, MotionLayout layout, int resourceID) {
        this.a = layout;
        this.s = new g(layout);
        load(context, resourceID);
        this.h.put(R.id.motion_base, new androidx.constraintlayout.widget.d());
        this.i.put("motion_base", Integer.valueOf(R.id.motion_base));
    }
}
