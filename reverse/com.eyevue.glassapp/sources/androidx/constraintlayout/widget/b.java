package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.Log;
import android.util.SparseArray;
import android.util.Xml;
import defpackage.itg;
import defpackage.mu2;
import defpackage.rc4;
import java.io.IOException;
import java.util.ArrayList;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class b {
    public static final String h = "ConstraintLayoutStates";
    public static final boolean i = false;
    public final ConstraintLayout a;
    public d b;
    public int c = -1;
    public int d = -1;
    public SparseArray<a> e = new SparseArray<>();
    public SparseArray<d> f = new SparseArray<>();
    public mu2 g = null;

    public static class a {
        public int a;
        public ArrayList<C0121b> b = new ArrayList<>();
        public int c;
        public d d;

        public a(Context context, XmlPullParser parser) {
            this.c = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.State);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.State_android_id) {
                    this.a = typedArrayObtainStyledAttributes.getResourceId(index, this.a);
                } else if (index == R.styleable.State_constraints) {
                    this.c = typedArrayObtainStyledAttributes.getResourceId(index, this.c);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.c);
                    context.getResources().getResourceName(this.c);
                    if (itg.w.equals(resourceTypeName)) {
                        d dVar = new d();
                        this.d = dVar;
                        dVar.clone(context, this.c);
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void a(C0121b size) {
            this.b.add(size);
        }

        public int findMatch(float width, float height) {
            for (int i = 0; i < this.b.size(); i++) {
                if (this.b.get(i).a(width, height)) {
                    return i;
                }
            }
            return -1;
        }
    }

    /* JADX INFO: renamed from: androidx.constraintlayout.widget.b$b, reason: collision with other inner class name */
    public static class C0121b {
        public int a;
        public float b;
        public float c;
        public float d;
        public float e;
        public int f;
        public d g;

        public C0121b(Context context, XmlPullParser parser) {
            this.b = Float.NaN;
            this.c = Float.NaN;
            this.d = Float.NaN;
            this.e = Float.NaN;
            this.f = -1;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.f = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f);
                    context.getResources().getResourceName(this.f);
                    if (itg.w.equals(resourceTypeName)) {
                        d dVar = new d();
                        this.g = dVar;
                        dVar.clone(context, this.f);
                    }
                } else if (index == R.styleable.Variant_region_heightLessThan) {
                    this.e = typedArrayObtainStyledAttributes.getDimension(index, this.e);
                } else if (index == R.styleable.Variant_region_heightMoreThan) {
                    this.c = typedArrayObtainStyledAttributes.getDimension(index, this.c);
                } else if (index == R.styleable.Variant_region_widthLessThan) {
                    this.d = typedArrayObtainStyledAttributes.getDimension(index, this.d);
                } else if (index == R.styleable.Variant_region_widthMoreThan) {
                    this.b = typedArrayObtainStyledAttributes.getDimension(index, this.b);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public boolean a(float widthDp, float heightDp) {
            if (!Float.isNaN(this.b) && widthDp < this.b) {
                return false;
            }
            if (!Float.isNaN(this.c) && heightDp < this.c) {
                return false;
            }
            if (Float.isNaN(this.d) || widthDp <= this.d) {
                return Float.isNaN(this.e) || heightDp <= this.e;
            }
            return false;
        }
    }

    public b(Context context, ConstraintLayout layout, int resourceID) {
        this.a = layout;
        load(context, resourceID);
    }

    /* JADX WARN: Code duplicated, block: B:32:0x005a  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void load(Context context, int resourceId) {
        XmlResourceParser xml = context.getResources().getXml(resourceId);
        try {
            int eventType = xml.getEventType();
            a aVar = null;
            while (true) {
                byte b = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    xml.getName();
                } else if (eventType == 2) {
                    String name = xml.getName();
                    switch (name.hashCode()) {
                        case -1349929691:
                            if (!name.equals("ConstraintSet")) {
                                b = -1;
                            } else {
                                b = 4;
                            }
                            break;
                        case 80204913:
                            if (!name.equals("State")) {
                                b = -1;
                            } else {
                                b = 2;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals(androidx.constraintlayout.motion.widget.b.K)) {
                                b = -1;
                            }
                            break;
                        case 1657696882:
                            if (!name.equals("layoutDescription")) {
                                b = -1;
                            } else {
                                b = 0;
                            }
                            break;
                        case 1901439077:
                            if (!name.equals("Variant")) {
                                b = -1;
                            } else {
                                b = 3;
                            }
                            break;
                        default:
                            b = -1;
                            break;
                    }
                    if (b == 2) {
                        aVar = new a(context, xml);
                        this.e.put(aVar.a, aVar);
                    } else if (b == 3) {
                        C0121b c0121b = new C0121b(context, xml);
                        if (aVar != null) {
                            aVar.a(c0121b);
                        }
                    } else if (b == 4) {
                        parseConstraintSet(context, xml);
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

    private void parseConstraintSet(Context context, XmlPullParser parser) {
        d dVar = new d();
        int attributeCount = parser.getAttributeCount();
        for (int i2 = 0; i2 < attributeCount; i2++) {
            String attributeName = parser.getAttributeName(i2);
            String attributeValue = parser.getAttributeValue(i2);
            if (attributeName != null && attributeValue != null && "id".equals(attributeName)) {
                int identifier = attributeValue.contains(rc4.b) ? context.getResources().getIdentifier(attributeValue.substring(attributeValue.indexOf(47) + 1), "id", context.getPackageName()) : -1;
                if (identifier == -1) {
                    if (attributeValue.length() > 1) {
                        identifier = Integer.parseInt(attributeValue.substring(1));
                    } else {
                        Log.e("ConstraintLayoutStates", "error in parsing id");
                    }
                }
                dVar.load(context, parser);
                this.f.put(identifier, dVar);
                return;
            }
        }
    }

    public boolean needsToChange(int id, float width, float height) {
        int i2 = this.c;
        if (i2 != id) {
            return true;
        }
        a aVarValueAt = id == -1 ? this.e.valueAt(0) : this.e.get(i2);
        int i3 = this.d;
        return (i3 == -1 || !aVarValueAt.b.get(i3).a(width, height)) && this.d != aVarValueAt.findMatch(width, height);
    }

    public void setOnConstraintsChanged(mu2 constraintsChangedListener) {
        this.g = constraintsChangedListener;
    }

    public void updateConstraints(int id, float width, float height) {
        int iFindMatch;
        int i2 = this.c;
        if (i2 == id) {
            a aVarValueAt = id == -1 ? this.e.valueAt(0) : this.e.get(i2);
            int i3 = this.d;
            if ((i3 == -1 || !aVarValueAt.b.get(i3).a(width, height)) && this.d != (iFindMatch = aVarValueAt.findMatch(width, height))) {
                d dVar = iFindMatch == -1 ? this.b : aVarValueAt.b.get(iFindMatch).g;
                int i4 = iFindMatch == -1 ? aVarValueAt.c : aVarValueAt.b.get(iFindMatch).f;
                if (dVar == null) {
                    return;
                }
                this.d = iFindMatch;
                mu2 mu2Var = this.g;
                if (mu2Var != null) {
                    mu2Var.preLayoutChange(-1, i4);
                }
                dVar.applyTo(this.a);
                mu2 mu2Var2 = this.g;
                if (mu2Var2 != null) {
                    mu2Var2.postLayoutChange(-1, i4);
                    return;
                }
                return;
            }
            return;
        }
        this.c = id;
        a aVar = this.e.get(id);
        int iFindMatch2 = aVar.findMatch(width, height);
        d dVar2 = iFindMatch2 == -1 ? aVar.d : aVar.b.get(iFindMatch2).g;
        int i5 = iFindMatch2 == -1 ? aVar.c : aVar.b.get(iFindMatch2).f;
        if (dVar2 == null) {
            StringBuilder sb = new StringBuilder();
            sb.append("NO Constraint set found ! id=");
            sb.append(id);
            sb.append(", dim =");
            sb.append(width);
            sb.append(", ");
            sb.append(height);
            return;
        }
        this.d = iFindMatch2;
        mu2 mu2Var3 = this.g;
        if (mu2Var3 != null) {
            mu2Var3.preLayoutChange(id, i5);
        }
        dVar2.applyTo(this.a);
        mu2 mu2Var4 = this.g;
        if (mu2Var4 != null) {
            mu2Var4.postLayoutChange(id, i5);
        }
    }
}
