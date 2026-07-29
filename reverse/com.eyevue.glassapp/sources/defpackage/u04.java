package defpackage;

import android.util.Pair;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.motion.widget.b;
import androidx.constraintlayout.widget.d;
import java.util.HashMap;

/* JADX INFO: loaded from: classes.dex */
public class u04 implements o0d {
    public static final boolean g = false;
    public static final String h = "DesignTool";
    public static final HashMap<Pair<Integer, Integer>, String> i;
    public static final HashMap<String, String> j;
    public final MotionLayout a;
    public b b;
    public String c = null;
    public String d = null;
    public int e = -1;
    public int f = -1;

    static {
        HashMap<Pair<Integer, Integer>, String> map = new HashMap<>();
        i = map;
        HashMap<String, String> map2 = new HashMap<>();
        j = map2;
        map.put(Pair.create(4, 4), "layout_constraintBottom_toBottomOf");
        map.put(Pair.create(4, 3), "layout_constraintBottom_toTopOf");
        map.put(Pair.create(3, 4), "layout_constraintTop_toBottomOf");
        map.put(Pair.create(3, 3), "layout_constraintTop_toTopOf");
        map.put(Pair.create(6, 6), "layout_constraintStart_toStartOf");
        map.put(Pair.create(6, 7), "layout_constraintStart_toEndOf");
        map.put(Pair.create(7, 6), "layout_constraintEnd_toStartOf");
        map.put(Pair.create(7, 7), "layout_constraintEnd_toEndOf");
        map.put(Pair.create(1, 1), "layout_constraintLeft_toLeftOf");
        map.put(Pair.create(1, 2), "layout_constraintLeft_toRightOf");
        map.put(Pair.create(2, 2), "layout_constraintRight_toRightOf");
        map.put(Pair.create(2, 1), "layout_constraintRight_toLeftOf");
        map.put(Pair.create(5, 5), "layout_constraintBaseline_toBaselineOf");
        map2.put("layout_constraintBottom_toBottomOf", "layout_marginBottom");
        map2.put("layout_constraintBottom_toTopOf", "layout_marginBottom");
        map2.put("layout_constraintTop_toBottomOf", "layout_marginTop");
        map2.put("layout_constraintTop_toTopOf", "layout_marginTop");
        map2.put("layout_constraintStart_toStartOf", "layout_marginStart");
        map2.put("layout_constraintStart_toEndOf", "layout_marginStart");
        map2.put("layout_constraintEnd_toStartOf", "layout_marginEnd");
        map2.put("layout_constraintEnd_toEndOf", "layout_marginEnd");
        map2.put("layout_constraintLeft_toLeftOf", "layout_marginLeft");
        map2.put("layout_constraintLeft_toRightOf", "layout_marginLeft");
        map2.put("layout_constraintRight_toRightOf", "layout_marginRight");
        map2.put("layout_constraintRight_toLeftOf", "layout_marginRight");
    }

    public u04(MotionLayout motionLayout) {
        this.a = motionLayout;
    }

    private static void Connect(int dpi, d set, View view, HashMap<String, String> attributes, int from, int to) {
        String str = i.get(Pair.create(Integer.valueOf(from), Integer.valueOf(to)));
        String str2 = attributes.get(str);
        if (str2 != null) {
            String str3 = j.get(str);
            set.connect(view.getId(), from, Integer.parseInt(str2), to, str3 != null ? GetPxFromDp(dpi, attributes.get(str3)) : 0);
        }
    }

    private static int GetPxFromDp(int dpi, String value) {
        int iIndexOf;
        if (value == null || (iIndexOf = value.indexOf(100)) == -1) {
            return 0;
        }
        return (int) ((Integer.valueOf(value.substring(0, iIndexOf)).intValue() * dpi) / 160.0f);
    }

    private static void SetAbsolutePositions(int dpi, d set, View view, HashMap<String, String> attributes) {
        String str = attributes.get("layout_editor_absoluteX");
        if (str != null) {
            set.setEditorAbsoluteX(view.getId(), GetPxFromDp(dpi, str));
        }
        String str2 = attributes.get("layout_editor_absoluteY");
        if (str2 != null) {
            set.setEditorAbsoluteY(view.getId(), GetPxFromDp(dpi, str2));
        }
    }

    private static void SetBias(d set, View view, HashMap<String, String> attributes, int type) {
        String str = attributes.get(type == 1 ? "layout_constraintVertical_bias" : "layout_constraintHorizontal_bias");
        if (str != null) {
            if (type == 0) {
                set.setHorizontalBias(view.getId(), Float.parseFloat(str));
            } else if (type == 1) {
                set.setVerticalBias(view.getId(), Float.parseFloat(str));
            }
        }
    }

    private static void SetDimensions(int dpi, d set, View view, HashMap<String, String> attributes, int type) {
        String str = attributes.get(type == 1 ? "layout_height" : "layout_width");
        if (str != null) {
            int iGetPxFromDp = !str.equalsIgnoreCase("wrap_content") ? GetPxFromDp(dpi, str) : -2;
            if (type == 0) {
                set.constrainWidth(view.getId(), iGetPxFromDp);
            } else {
                set.constrainHeight(view.getId(), iGetPxFromDp);
            }
        }
    }

    @Override // defpackage.o0d
    public int designAccess(int cmd, String type, Object viewObject, float[] in, int inLength, float[] out, int outLength) {
        zia ziaVar;
        View view = (View) viewObject;
        if (cmd != 0) {
            MotionLayout motionLayout = this.a;
            if (motionLayout.A1 == null || view == null || (ziaVar = motionLayout.K1.get(view)) == null) {
                return -1;
            }
        } else {
            ziaVar = null;
        }
        if (cmd == 0) {
            return 1;
        }
        if (cmd == 1) {
            int duration = this.a.A1.getDuration() / 16;
            ziaVar.e(out, duration);
            return duration;
        }
        if (cmd == 2) {
            int duration2 = this.a.A1.getDuration() / 16;
            ziaVar.d(out, null);
            return duration2;
        }
        if (cmd != 3) {
            return -1;
        }
        this.a.A1.getDuration();
        return ziaVar.i(type, out, outLength);
    }

    public void disableAutoTransition(boolean disable) {
        this.a.I(disable);
    }

    public void dumpConstraintSet(String set) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A1 == null) {
            motionLayout.A1 = this.b;
        }
        int iP = motionLayout.P(set);
        System.out.println(" dumping  " + set + " (" + iP + wja.d);
        try {
            this.a.A1.h(iP).dump(this.a.A1, new int[0]);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public int getAnimationKeyFrames(Object view, float[] key) {
        b bVar = this.a.A1;
        if (bVar == null) {
            return -1;
        }
        int duration = bVar.getDuration() / 16;
        zia ziaVar = this.a.K1.get(view);
        if (ziaVar == null) {
            return 0;
        }
        ziaVar.d(key, null);
        return duration;
    }

    public int getAnimationPath(Object view, float[] path, int len) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A1 == null) {
            return -1;
        }
        zia ziaVar = motionLayout.K1.get(view);
        if (ziaVar == null) {
            return 0;
        }
        ziaVar.e(path, len);
        return len;
    }

    public void getAnimationRectangles(Object view, float[] path) {
        b bVar = this.a.A1;
        if (bVar == null) {
            return;
        }
        int duration = bVar.getDuration() / 16;
        zia ziaVar = this.a.K1.get(view);
        if (ziaVar == null) {
            return;
        }
        ziaVar.g(path, duration);
    }

    public String getEndState() {
        int endState = this.a.getEndState();
        if (this.f == endState) {
            return this.d;
        }
        String strN = this.a.N(endState);
        if (strN != null) {
            this.d = strN;
            this.f = endState;
        }
        return strN;
    }

    public int getKeyFrameInfo(Object view, int type, int[] info) {
        zia ziaVar = this.a.K1.get((View) view);
        if (ziaVar == null) {
            return 0;
        }
        return ziaVar.getKeyFrameInfo(type, info);
    }

    @Override // defpackage.o0d
    public float getKeyFramePosition(Object view, int type, float x, float y) {
        zia ziaVar;
        if ((view instanceof View) && (ziaVar = this.a.K1.get((View) view)) != null) {
            return ziaVar.l(type, x, y);
        }
        return 0.0f;
    }

    public int getKeyFramePositions(Object view, int[] type, float[] pos) {
        zia ziaVar = this.a.K1.get((View) view);
        if (ziaVar == null) {
            return 0;
        }
        return ziaVar.getKeyFramePositions(type, pos);
    }

    public Object getKeyframe(int type, int target, int position) {
        MotionLayout motionLayout = this.a;
        b bVar = motionLayout.A1;
        if (bVar == null) {
            return null;
        }
        return bVar.k(motionLayout.getContext(), type, target, position);
    }

    @Override // defpackage.o0d
    public Object getKeyframeAtLocation(Object viewObject, float x, float y) {
        zia ziaVar;
        View view = (View) viewObject;
        MotionLayout motionLayout = this.a;
        if (motionLayout.A1 == null) {
            return -1;
        }
        if (view == null || (ziaVar = motionLayout.K1.get(view)) == null) {
            return null;
        }
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        return ziaVar.n(viewGroup.getWidth(), viewGroup.getHeight(), x, y);
    }

    @Override // defpackage.o0d
    public Boolean getPositionKeyframe(Object keyFrame, Object view, float x, float y, String[] attribute, float[] value) {
        if (!(keyFrame instanceof re8)) {
            return Boolean.FALSE;
        }
        View view2 = (View) view;
        this.a.K1.get(view2).r(view2, (re8) keyFrame, x, y, attribute, value);
        this.a.rebuildScene();
        this.a.S1 = true;
        return Boolean.TRUE;
    }

    public float getProgress() {
        return this.a.getProgress();
    }

    public String getStartState() {
        int startState = this.a.getStartState();
        if (this.e == startState) {
            return this.c;
        }
        String strN = this.a.N(startState);
        if (strN != null) {
            this.c = strN;
            this.e = startState;
        }
        return this.a.N(startState);
    }

    public String getState() {
        if (this.c != null && this.d != null) {
            float progress = getProgress();
            if (progress <= 0.01f) {
                return this.c;
            }
            if (progress >= 0.99f) {
                return this.d;
            }
        }
        return this.c;
    }

    @Override // defpackage.o0d
    public long getTransitionTimeMs() {
        return this.a.getTransitionTimeMs();
    }

    public boolean isInTransition() {
        return (this.c == null || this.d == null) ? false : true;
    }

    @Override // defpackage.o0d
    public void setAttributes(int dpi, String constraintSetId, Object opaqueView, Object opaqueAttributes) {
        View view = (View) opaqueView;
        HashMap map = (HashMap) opaqueAttributes;
        int iP = this.a.P(constraintSetId);
        d dVarH = this.a.A1.h(iP);
        if (dVarH == null) {
            return;
        }
        dVarH.clear(view.getId());
        SetDimensions(dpi, dVarH, view, map, 0);
        SetDimensions(dpi, dVarH, view, map, 1);
        Connect(dpi, dVarH, view, map, 6, 6);
        Connect(dpi, dVarH, view, map, 6, 7);
        Connect(dpi, dVarH, view, map, 7, 7);
        Connect(dpi, dVarH, view, map, 7, 6);
        Connect(dpi, dVarH, view, map, 1, 1);
        Connect(dpi, dVarH, view, map, 1, 2);
        Connect(dpi, dVarH, view, map, 2, 2);
        Connect(dpi, dVarH, view, map, 2, 1);
        Connect(dpi, dVarH, view, map, 3, 3);
        Connect(dpi, dVarH, view, map, 3, 4);
        Connect(dpi, dVarH, view, map, 4, 3);
        Connect(dpi, dVarH, view, map, 4, 4);
        Connect(dpi, dVarH, view, map, 5, 5);
        SetBias(dVarH, view, map, 0);
        SetBias(dVarH, view, map, 1);
        SetAbsolutePositions(dpi, dVarH, view, map);
        this.a.updateState(iP, dVarH);
        this.a.requestLayout();
    }

    @Override // defpackage.o0d
    public void setKeyFrame(Object view, int position, String name, Object value) {
        b bVar = this.a.A1;
        if (bVar != null) {
            bVar.setKeyframe((View) view, position, name, value);
            MotionLayout motionLayout = this.a;
            motionLayout.Q1 = position / 100.0f;
            motionLayout.O1 = 0.0f;
            motionLayout.rebuildScene();
            this.a.K(true);
        }
    }

    @Override // defpackage.o0d
    public boolean setKeyFramePosition(Object view, int position, int type, float x, float y) {
        if (!(view instanceof View)) {
            return false;
        }
        MotionLayout motionLayout = this.a;
        if (motionLayout.A1 != null) {
            zia ziaVar = motionLayout.K1.get(view);
            MotionLayout motionLayout2 = this.a;
            int i2 = (int) (motionLayout2.N1 * 100.0f);
            if (ziaVar != null) {
                View view2 = (View) view;
                if (motionLayout2.A1.x(view2, i2)) {
                    float fL = ziaVar.l(2, x, y);
                    float fL2 = ziaVar.l(5, x, y);
                    this.a.A1.setKeyframe(view2, i2, "motion:percentX", Float.valueOf(fL));
                    this.a.A1.setKeyframe(view2, i2, "motion:percentY", Float.valueOf(fL2));
                    this.a.rebuildScene();
                    this.a.K(true);
                    this.a.invalidate();
                    return true;
                }
            }
        }
        return false;
    }

    public void setKeyframe(Object keyFrame, String tag, Object value) {
        if (keyFrame instanceof ld8) {
            ((ld8) keyFrame).setValue(tag, value);
            this.a.rebuildScene();
            this.a.S1 = true;
        }
    }

    public void setState(String id) {
        if (id == null) {
            id = "motion_base";
        }
        if (this.c == id) {
            return;
        }
        this.c = id;
        this.d = null;
        MotionLayout motionLayout = this.a;
        if (motionLayout.A1 == null) {
            motionLayout.A1 = this.b;
        }
        int iP = motionLayout.P(id);
        this.e = iP;
        if (iP != 0) {
            if (iP == this.a.getStartState()) {
                this.a.setProgress(0.0f);
            } else if (iP == this.a.getEndState()) {
                this.a.setProgress(1.0f);
            } else {
                this.a.transitionToState(iP);
                this.a.setProgress(1.0f);
            }
        }
        this.a.requestLayout();
    }

    @Override // defpackage.o0d
    public void setToolPosition(float position) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A1 == null) {
            motionLayout.A1 = this.b;
        }
        motionLayout.setProgress(position);
        this.a.K(true);
        this.a.requestLayout();
        this.a.invalidate();
    }

    public void setTransition(String start, String end) {
        MotionLayout motionLayout = this.a;
        if (motionLayout.A1 == null) {
            motionLayout.A1 = this.b;
        }
        int iP = motionLayout.P(start);
        int iP2 = this.a.P(end);
        this.a.setTransition(iP, iP2);
        this.e = iP;
        this.f = iP2;
        this.c = start;
        this.d = end;
    }

    public void setViewDebug(Object view, int debugMode) {
        zia ziaVar;
        if ((view instanceof View) && (ziaVar = this.a.K1.get(view)) != null) {
            ziaVar.setDrawPath(debugMode);
            this.a.invalidate();
        }
    }

    public Object getKeyframe(Object view, int type, int position) {
        if (this.a.A1 == null) {
            return null;
        }
        int id = ((View) view).getId();
        MotionLayout motionLayout = this.a;
        return motionLayout.A1.k(motionLayout.getContext(), type, id, position);
    }
}
