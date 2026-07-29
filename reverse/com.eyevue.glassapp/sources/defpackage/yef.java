package defpackage;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class yef {
    public static final int f = -1;
    public static final int g = 0;
    public static final int h = 1;
    public static final int i = 2;
    public static final Integer j = 0;
    public HashMap<Object, idd> a = new HashMap<>();
    public HashMap<Object, e77> b = new HashMap<>();
    public HashMap<String, ArrayList<String>> c = new HashMap<>();
    public final gu2 d;
    public int e;

    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[e.values().length];
            a = iArr;
            try {
                iArr[e.HORIZONTAL_CHAIN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[e.VERTICAL_CHAIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[e.ALIGN_HORIZONTALLY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[e.ALIGN_VERTICALLY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[e.BARRIER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public enum b {
        SPREAD,
        SPREAD_INSIDE,
        PACKED
    }

    public enum c {
        LEFT_TO_LEFT,
        LEFT_TO_RIGHT,
        RIGHT_TO_LEFT,
        RIGHT_TO_RIGHT,
        START_TO_START,
        START_TO_END,
        END_TO_START,
        END_TO_END,
        TOP_TO_TOP,
        TOP_TO_BOTTOM,
        BOTTOM_TO_TOP,
        BOTTOM_TO_BOTTOM,
        BASELINE_TO_BASELINE,
        BASELINE_TO_TOP,
        BASELINE_TO_BOTTOM,
        CENTER_HORIZONTALLY,
        CENTER_VERTICALLY,
        CIRCULAR_CONSTRAINT
    }

    public enum d {
        LEFT,
        RIGHT,
        START,
        END,
        TOP,
        BOTTOM
    }

    public enum e {
        HORIZONTAL_CHAIN,
        VERTICAL_CHAIN,
        ALIGN_HORIZONTALLY,
        ALIGN_VERTICALLY,
        BARRIER,
        LAYER,
        FLOW
    }

    public yef() {
        gu2 gu2Var = new gu2(this);
        this.d = gu2Var;
        this.e = 0;
        this.a.put(j, gu2Var);
    }

    private String createHelperKey() {
        StringBuilder sb = new StringBuilder();
        sb.append("__HELPER_KEY_");
        int i2 = this.e;
        this.e = i2 + 1;
        sb.append(i2);
        sb.append(e7h.c.d);
        return sb.toString();
    }

    public idd a(Object obj) {
        return this.a.get(obj);
    }

    public void apply(ju2 ju2Var) {
        e77 e77Var;
        g77 helperWidget;
        g77 helperWidget2;
        ju2Var.removeAllChildren();
        this.d.getWidth().apply(this, ju2Var, 0);
        this.d.getHeight().apply(this, ju2Var, 1);
        for (Object obj : this.b.keySet()) {
            g77 helperWidget3 = this.b.get(obj).getHelperWidget();
            if (helperWidget3 != null) {
                idd iddVarConstraints = this.a.get(obj);
                if (iddVarConstraints == null) {
                    iddVarConstraints = constraints(obj);
                }
                iddVarConstraints.setConstraintWidget(helperWidget3);
            }
        }
        for (Object obj2 : this.a.keySet()) {
            idd iddVar = this.a.get(obj2);
            if (iddVar != this.d && (iddVar.getFacade() instanceof e77) && (helperWidget2 = ((e77) iddVar.getFacade()).getHelperWidget()) != null) {
                idd iddVarConstraints2 = this.a.get(obj2);
                if (iddVarConstraints2 == null) {
                    iddVarConstraints2 = constraints(obj2);
                }
                iddVarConstraints2.setConstraintWidget(helperWidget2);
            }
        }
        Iterator<Object> it = this.a.keySet().iterator();
        while (it.hasNext()) {
            idd iddVar2 = this.a.get(it.next());
            if (iddVar2 != this.d) {
                iu2 constraintWidget = iddVar2.getConstraintWidget();
                constraintWidget.setDebugName(iddVar2.getKey().toString());
                constraintWidget.setParent(null);
                if (iddVar2.getFacade() instanceof c17) {
                    iddVar2.apply();
                }
                ju2Var.add(constraintWidget);
            } else {
                iddVar2.setConstraintWidget(ju2Var);
            }
        }
        Iterator<Object> it2 = this.b.keySet().iterator();
        while (it2.hasNext()) {
            e77 e77Var2 = this.b.get(it2.next());
            if (e77Var2.getHelperWidget() != null) {
                Iterator<Object> it3 = e77Var2.l0.iterator();
                while (it3.hasNext()) {
                    e77Var2.getHelperWidget().add(this.a.get(it3.next()).getConstraintWidget());
                }
                e77Var2.apply();
            } else {
                e77Var2.apply();
            }
        }
        Iterator<Object> it4 = this.a.keySet().iterator();
        while (it4.hasNext()) {
            idd iddVar3 = this.a.get(it4.next());
            if (iddVar3 != this.d && (iddVar3.getFacade() instanceof e77) && (helperWidget = (e77Var = (e77) iddVar3.getFacade()).getHelperWidget()) != null) {
                for (Object obj3 : e77Var.l0) {
                    idd iddVar4 = this.a.get(obj3);
                    if (iddVar4 != null) {
                        helperWidget.add(iddVar4.getConstraintWidget());
                    } else if (obj3 instanceof idd) {
                        helperWidget.add(((idd) obj3).getConstraintWidget());
                    } else {
                        System.out.println("couldn't find reference for " + obj3);
                    }
                }
                iddVar3.apply();
            }
        }
        for (Object obj4 : this.a.keySet()) {
            idd iddVar5 = this.a.get(obj4);
            iddVar5.apply();
            iu2 constraintWidget2 = iddVar5.getConstraintWidget();
            if (constraintWidget2 != null && obj4 != null) {
                constraintWidget2.o = obj4.toString();
            }
        }
    }

    public bo0 barrier(Object obj, d dVar) {
        gu2 gu2VarConstraints = constraints(obj);
        if (gu2VarConstraints.getFacade() == null || !(gu2VarConstraints.getFacade() instanceof bo0)) {
            bo0 bo0Var = new bo0(this);
            bo0Var.setBarrierDirection(dVar);
            gu2VarConstraints.setFacade(bo0Var);
        }
        return (bo0) gu2VarConstraints.getFacade();
    }

    public mm centerHorizontally(Object... objArr) {
        mm mmVar = (mm) helper(null, e.ALIGN_HORIZONTALLY);
        mmVar.add(objArr);
        return mmVar;
    }

    public nm centerVertically(Object... objArr) {
        nm nmVar = (nm) helper(null, e.ALIGN_VERTICALLY);
        nmVar.add(objArr);
        return nmVar;
    }

    public gu2 constraints(Object obj) {
        idd iddVarCreateConstraintReference = this.a.get(obj);
        if (iddVarCreateConstraintReference == null) {
            iddVarCreateConstraintReference = createConstraintReference(obj);
            this.a.put(obj, iddVarCreateConstraintReference);
            iddVarCreateConstraintReference.setKey(obj);
        }
        if (iddVarCreateConstraintReference instanceof gu2) {
            return (gu2) iddVarCreateConstraintReference;
        }
        return null;
    }

    public int convertDimension(Object obj) {
        if (obj instanceof Float) {
            return ((Float) obj).intValue();
        }
        if (obj instanceof Integer) {
            return ((Integer) obj).intValue();
        }
        return 0;
    }

    public gu2 createConstraintReference(Object obj) {
        return new gu2(this);
    }

    public void directMapping() {
        for (Object obj : this.a.keySet()) {
            gu2 gu2VarConstraints = constraints(obj);
            if (gu2VarConstraints != null) {
                gu2VarConstraints.setView(obj);
            }
        }
    }

    public ArrayList<String> getIdsForTag(String str) {
        if (this.c.containsKey(str)) {
            return this.c.get(str);
        }
        return null;
    }

    public c17 guideline(Object obj, int i2) {
        gu2 gu2VarConstraints = constraints(obj);
        if (gu2VarConstraints.getFacade() == null || !(gu2VarConstraints.getFacade() instanceof c17)) {
            c17 c17Var = new c17(this);
            c17Var.setOrientation(i2);
            c17Var.setKey(obj);
            gu2VarConstraints.setFacade(c17Var);
        }
        return (c17) gu2VarConstraints.getFacade();
    }

    public yef height(b64 b64Var) {
        return setHeight(b64Var);
    }

    public e77 helper(Object obj, e eVar) {
        e77 v87Var;
        if (obj == null) {
            obj = createHelperKey();
        }
        e77 e77Var = this.b.get(obj);
        if (e77Var == null) {
            int i2 = a.a[eVar.ordinal()];
            if (i2 == 1) {
                v87Var = new v87(this);
            } else if (i2 == 2) {
                v87Var = new idh(this);
            } else if (i2 == 3) {
                v87Var = new mm(this);
            } else if (i2 != 4) {
                if (i2 != 5) {
                    e77Var = new e77(this, eVar);
                } else {
                    v87Var = new bo0(this);
                }
                e77Var.setKey(obj);
                this.b.put(obj, e77Var);
            } else {
                v87Var = new nm(this);
            }
            e77Var = v87Var;
            e77Var.setKey(obj);
            this.b.put(obj, e77Var);
        }
        return e77Var;
    }

    public v87 horizontalChain() {
        return (v87) helper(null, e.HORIZONTAL_CHAIN);
    }

    public c17 horizontalGuideline(Object obj) {
        return guideline(obj, 0);
    }

    public void map(Object obj, Object obj2) {
        gu2 gu2VarConstraints = constraints(obj);
        if (gu2VarConstraints != null) {
            gu2VarConstraints.setView(obj2);
        }
    }

    public void reset() {
        this.b.clear();
        this.c.clear();
    }

    public boolean sameFixedHeight(int i2) {
        return this.d.getHeight().equalsFixedValue(i2);
    }

    public boolean sameFixedWidth(int i2) {
        return this.d.getWidth().equalsFixedValue(i2);
    }

    public yef setHeight(b64 b64Var) {
        this.d.setHeight(b64Var);
        return this;
    }

    public void setTag(String str, String str2) {
        ArrayList<String> arrayList;
        gu2 gu2VarConstraints = constraints(str);
        if (gu2VarConstraints != null) {
            gu2VarConstraints.setTag(str2);
            if (this.c.containsKey(str2)) {
                arrayList = this.c.get(str2);
            } else {
                arrayList = new ArrayList<>();
                this.c.put(str2, arrayList);
            }
            arrayList.add(str);
        }
    }

    public yef setWidth(b64 b64Var) {
        this.d.setWidth(b64Var);
        return this;
    }

    public idh verticalChain() {
        return (idh) helper(null, e.VERTICAL_CHAIN);
    }

    public c17 verticalGuideline(Object obj) {
        return guideline(obj, 1);
    }

    public yef width(b64 b64Var) {
        return setWidth(b64Var);
    }

    public v87 horizontalChain(Object... objArr) {
        v87 v87Var = (v87) helper(null, e.HORIZONTAL_CHAIN);
        v87Var.add(objArr);
        return v87Var;
    }

    public idh verticalChain(Object... objArr) {
        idh idhVar = (idh) helper(null, e.VERTICAL_CHAIN);
        idhVar.add(objArr);
        return idhVar;
    }
}
