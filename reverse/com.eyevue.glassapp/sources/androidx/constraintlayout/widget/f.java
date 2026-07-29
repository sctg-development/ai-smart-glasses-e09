package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.SparseArray;
import android.util.Xml;
import defpackage.itg;
import defpackage.mu2;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class f {
    public static final String h = "ConstraintLayoutStates";
    public static final boolean i = false;
    public d b;
    public int a = -1;
    public int c = -1;
    public int d = -1;
    public SparseArray<a> e = new SparseArray<>();
    public SparseArray<d> f = new SparseArray<>();
    public mu2 g = null;

    public static class a {
        public int a;
        public ArrayList<b> b = new ArrayList<>();
        public int c;
        public boolean d;

        public a(Context context, XmlPullParser parser) {
            this.c = -1;
            this.d = false;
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
                        this.d = true;
                    }
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }

        public void a(b size) {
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

    public static class b {
        public int a;
        public float b;
        public float c;
        public float d;
        public float e;
        public int f;
        public boolean g;

        public b(Context context, XmlPullParser parser) {
            this.b = Float.NaN;
            this.c = Float.NaN;
            this.d = Float.NaN;
            this.e = Float.NaN;
            this.f = -1;
            this.g = false;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.Variant);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i = 0; i < indexCount; i++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i);
                if (index == R.styleable.Variant_constraints) {
                    this.f = typedArrayObtainStyledAttributes.getResourceId(index, this.f);
                    String resourceTypeName = context.getResources().getResourceTypeName(this.f);
                    context.getResources().getResourceName(this.f);
                    if (itg.w.equals(resourceTypeName)) {
                        this.g = true;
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

    public f(Context context, XmlPullParser parser) {
        load(context, parser);
    }

    /* JADX WARN: Code duplicated, block: B:40:0x007c  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void load(Context context, XmlPullParser parser) {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(Xml.asAttributeSet(parser), R.styleable.StateSet);
        int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
        for (int i2 = 0; i2 < indexCount; i2++) {
            int index = typedArrayObtainStyledAttributes.getIndex(i2);
            if (index == R.styleable.StateSet_defaultState) {
                this.a = typedArrayObtainStyledAttributes.getResourceId(index, this.a);
            }
        }
        typedArrayObtainStyledAttributes.recycle();
        try {
            int eventType = parser.getEventType();
            a aVar = null;
            while (true) {
                byte b2 = 1;
                if (eventType == 1) {
                    return;
                }
                if (eventType == 0) {
                    parser.getName();
                } else if (eventType == 2) {
                    String name = parser.getName();
                    switch (name.hashCode()) {
                        case 80204913:
                            if (name.equals("State")) {
                                b2 = 2;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1301459538:
                            if (name.equals("LayoutDescription")) {
                                b2 = 0;
                            } else {
                                b2 = -1;
                            }
                            break;
                        case 1382829617:
                            if (!name.equals(androidx.constraintlayout.motion.widget.b.K)) {
                                b2 = -1;
                            }
                            break;
                        case 1901439077:
                            if (name.equals("Variant")) {
                                b2 = 3;
                            } else {
                                b2 = -1;
                            }
                            break;
                        default:
                            b2 = -1;
                            break;
                    }
                    if (b2 == 2) {
                        aVar = new a(context, parser);
                        this.e.put(aVar.a, aVar);
                    } else if (b2 == 3) {
                        b bVar = new b(context, parser);
                        if (aVar != null) {
                            aVar.a(bVar);
                        }
                    }
                } else if (eventType == 3 && androidx.constraintlayout.motion.widget.b.K.equals(parser.getName())) {
                    return;
                }
                eventType = parser.next();
            }
        } catch (IOException e) {
            e.printStackTrace();
        } catch (XmlPullParserException e2) {
            e2.printStackTrace();
        }
    }

    public int convertToConstraintSet(int currentConstrainSettId, int stateId, float width, float height) {
        a aVar = this.e.get(stateId);
        if (aVar == null) {
            return stateId;
        }
        if (width == -1.0f || height == -1.0f) {
            if (aVar.c == currentConstrainSettId) {
                return currentConstrainSettId;
            }
            Iterator<b> it = aVar.b.iterator();
            while (it.hasNext()) {
                if (currentConstrainSettId == it.next().f) {
                    return currentConstrainSettId;
                }
            }
            return aVar.c;
        }
        b bVar = null;
        for (b bVar2 : aVar.b) {
            if (bVar2.a(width, height)) {
                if (currentConstrainSettId == bVar2.f) {
                    return currentConstrainSettId;
                }
                bVar = bVar2;
            }
        }
        return bVar != null ? bVar.f : aVar.c;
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

    public int stateGetConstraintID(int id, int width, int height) {
        return updateConstraints(-1, id, width, height);
    }

    public int updateConstraints(int currentId, int id, float width, float height) {
        int iFindMatch;
        if (currentId != id) {
            a aVar = this.e.get(id);
            if (aVar == null) {
                return -1;
            }
            int iFindMatch2 = aVar.findMatch(width, height);
            return iFindMatch2 == -1 ? aVar.c : aVar.b.get(iFindMatch2).f;
        }
        a aVarValueAt = id == -1 ? this.e.valueAt(0) : this.e.get(this.c);
        if (aVarValueAt == null) {
            return -1;
        }
        if ((this.d == -1 || !aVarValueAt.b.get(currentId).a(width, height)) && currentId != (iFindMatch = aVarValueAt.findMatch(width, height))) {
            return iFindMatch == -1 ? aVarValueAt.c : aVarValueAt.b.get(iFindMatch).f;
        }
        return currentId;
    }
}
