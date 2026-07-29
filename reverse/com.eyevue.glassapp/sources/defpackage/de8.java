package defpackage;

import android.content.Context;
import android.util.Log;
import android.util.Xml;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.a;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;

/* JADX INFO: loaded from: classes.dex */
public class de8 {
    public static final int b = -1;
    public static final String c = "CustomMethod";
    public static final String d = "CustomAttribute";
    public static HashMap<String, Constructor<? extends ld8>> e = null;
    public static final String f = "KeyFrames";
    public HashMap<Integer, ArrayList<ld8>> a = new HashMap<>();

    static {
        HashMap<String, Constructor<? extends ld8>> map = new HashMap<>();
        e = map;
        try {
            map.put("KeyAttribute", nd8.class.getConstructor(null));
            e.put("KeyPosition", qe8.class.getConstructor(null));
            e.put("KeyCycle", qd8.class.getConstructor(null));
            e.put("KeyTimeCycle", se8.class.getConstructor(null));
            e.put("KeyTrigger", ue8.class.getConstructor(null));
        } catch (NoSuchMethodException e2) {
            Log.e(f, "unable to load", e2);
        }
    }

    public de8() {
    }

    public static String a(int viewId, Context context) {
        return context.getResources().getResourceEntryName(viewId);
    }

    public void addAllFrames(zia motionController) {
        ArrayList<ld8> arrayList = this.a.get(-1);
        if (arrayList != null) {
            motionController.a(arrayList);
        }
    }

    public void addFrames(zia motionController) {
        ArrayList<ld8> arrayList = this.a.get(Integer.valueOf(motionController.c));
        if (arrayList != null) {
            motionController.a(arrayList);
        }
        ArrayList<ld8> arrayList2 = this.a.get(-1);
        if (arrayList2 != null) {
            for (ld8 ld8Var : arrayList2) {
                if (ld8Var.a(((ConstraintLayout.b) motionController.b.getLayoutParams()).c0)) {
                    motionController.addKey(ld8Var);
                }
            }
        }
    }

    public void addKey(ld8 key) {
        if (!this.a.containsKey(Integer.valueOf(key.b))) {
            this.a.put(Integer.valueOf(key.b), new ArrayList<>());
        }
        ArrayList<ld8> arrayList = this.a.get(Integer.valueOf(key.b));
        if (arrayList != null) {
            arrayList.add(key);
        }
    }

    public ArrayList<ld8> getKeyFramesForView(int id) {
        return this.a.get(Integer.valueOf(id));
    }

    public Set<Integer> getKeys() {
        return this.a.keySet();
    }

    public de8(Context context, XmlPullParser parser) {
        Exception e2;
        ld8 ld8VarNewInstance;
        HashMap<String, a> map;
        HashMap<String, a> map2;
        try {
            int eventType = parser.getEventType();
            ld8 ld8Var = null;
            while (eventType != 1) {
                if (eventType != 2) {
                    if (eventType == 3 && "KeyFrameSet".equals(parser.getName())) {
                        return;
                    }
                } else {
                    String name = parser.getName();
                    if (e.containsKey(name)) {
                        try {
                            Constructor<? extends ld8> constructor = e.get(name);
                            if (constructor != null) {
                                ld8VarNewInstance = constructor.newInstance(null);
                                try {
                                    ld8VarNewInstance.load(context, Xml.asAttributeSet(parser));
                                    addKey(ld8VarNewInstance);
                                } catch (Exception e3) {
                                    e2 = e3;
                                    Log.e(f, "unable to create ", e2);
                                }
                                ld8Var = ld8VarNewInstance;
                            } else {
                                throw new NullPointerException("Keymaker for " + name + " not found");
                            }
                        } catch (Exception e4) {
                            ld8 ld8Var2 = ld8Var;
                            e2 = e4;
                            ld8VarNewInstance = ld8Var2;
                        }
                        Log.e(f, "unable to create ", e2);
                        ld8Var = ld8VarNewInstance;
                    } else if (name.equalsIgnoreCase("CustomAttribute")) {
                        if (ld8Var != null && (map2 = ld8Var.e) != null) {
                            a.parse(context, parser, map2);
                        }
                    } else if (name.equalsIgnoreCase("CustomMethod") && ld8Var != null && (map = ld8Var.e) != null) {
                        a.parse(context, parser, map);
                    }
                }
                eventType = parser.next();
            }
        } catch (IOException e5) {
            e5.printStackTrace();
        } catch (XmlPullParserException e6) {
            e6.printStackTrace();
        }
    }
}
