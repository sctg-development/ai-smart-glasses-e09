package defpackage;

/* JADX INFO: loaded from: classes.dex */
public class xnb {
    public static final int A = 1;
    public static final int B = 2;
    public static final int C = 3;
    public static final int D = 4;
    public static final int E = 5;
    public static final int F = 6;
    public static final int G = 7;
    public static final int H = 1;
    public static final int I = 2;
    public static final int J = 0;
    public static final int K = 1;
    public static final int L = 2;
    public static final int M = 3;
    public static final int N = 4;
    public static final int O = 5;
    public static final int P = 6;
    public static final int Q = 0;
    public static final int R = 1;
    public static final int S = 2;
    public static final int T = 3;
    public static final int U = 4;
    public static final int V = 5;
    public static final int W = 6;
    public static final int X = 7;
    public static final int t = 0;
    public static final int u = 1;
    public static final int v = 0;
    public static final int w = 1;
    public static final int x = 2;
    public static final int y = 3;
    public static final int z = 0;
    public int a = 0;
    public int b = 0;
    public int c = -1;
    public int d = -1;
    public int e = -1;
    public int f = 0;
    public int g = -1;
    public float h = 4.0f;
    public float i = 1.2f;
    public boolean j = true;
    public float k = 1.0f;
    public int l = 0;
    public float m = 10.0f;
    public float n = Float.NaN;
    public float o = 1.0f;
    public float p = Float.NaN;
    public float q = Float.NaN;
    public int r = 0;
    public int s = 0;

    public int getAutoCompleteMode() {
        return this.s;
    }

    public int getDragDirection() {
        return this.a;
    }

    public float getDragScale() {
        return this.k;
    }

    public float getDragThreshold() {
        return this.m;
    }

    public int getLimitBoundsTo() {
        return this.e;
    }

    public float getMaxAcceleration() {
        return this.i;
    }

    public float getMaxVelocity() {
        return this.h;
    }

    public boolean getMoveWhenScrollAtTop() {
        return this.j;
    }

    public int getNestedScrollFlags() {
        return this.l;
    }

    public int getOnTouchUp() {
        return this.f;
    }

    public int getRotationCenterId() {
        return this.g;
    }

    public int getSpringBoundary() {
        return this.r;
    }

    public float getSpringDamping() {
        return this.n;
    }

    public float getSpringMass() {
        return this.o;
    }

    public float getSpringStiffness() {
        return this.p;
    }

    public float getSpringStopThreshold() {
        return this.q;
    }

    public int getTouchAnchorId() {
        return this.c;
    }

    public int getTouchAnchorSide() {
        return this.b;
    }

    public int getTouchRegionId() {
        return this.d;
    }

    public void setAutoCompleteMode(int autoCompleteMode) {
        this.s = autoCompleteMode;
    }

    public xnb setDragDirection(int dragDirection) {
        this.a = dragDirection;
        return this;
    }

    public xnb setDragScale(int dragScale) {
        this.k = dragScale;
        return this;
    }

    public xnb setDragThreshold(int dragThreshold) {
        this.m = dragThreshold;
        return this;
    }

    public xnb setLimitBoundsTo(int id) {
        this.e = id;
        return this;
    }

    public xnb setMaxAcceleration(int maxAcceleration) {
        this.i = maxAcceleration;
        return this;
    }

    public xnb setMaxVelocity(int maxVelocity) {
        this.h = maxVelocity;
        return this;
    }

    public xnb setMoveWhenScrollAtTop(boolean moveWhenScrollAtTop) {
        this.j = moveWhenScrollAtTop;
        return this;
    }

    public xnb setNestedScrollFlags(int flags) {
        this.l = flags;
        return this;
    }

    public xnb setOnTouchUp(int mode) {
        this.f = mode;
        return this;
    }

    public xnb setRotateCenter(int rotationCenterId) {
        this.g = rotationCenterId;
        return this;
    }

    public xnb setSpringBoundary(int springBoundary) {
        this.r = springBoundary;
        return this;
    }

    public xnb setSpringDamping(float springDamping) {
        this.n = springDamping;
        return this;
    }

    public xnb setSpringMass(float springMass) {
        this.o = springMass;
        return this;
    }

    public xnb setSpringStiffness(float springStiffness) {
        this.p = springStiffness;
        return this;
    }

    public xnb setSpringStopThreshold(float springStopThreshold) {
        this.q = springStopThreshold;
        return this;
    }

    public xnb setTouchAnchorId(int side) {
        this.c = side;
        return this;
    }

    public xnb setTouchAnchorSide(int side) {
        this.b = side;
        return this;
    }

    public xnb setTouchRegionId(int side) {
        this.d = side;
        return this;
    }
}
