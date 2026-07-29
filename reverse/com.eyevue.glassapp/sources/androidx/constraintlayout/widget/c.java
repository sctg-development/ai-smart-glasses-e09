package androidx.constraintlayout.widget;

import android.view.View;
import android.view.ViewGroup;
import defpackage.itg;

/* JADX INFO: loaded from: classes.dex */
public class c {
    public static final int c = 1;
    public static final int d = 2;
    public static final int e = 3;
    public static final int f = 4;
    public static final int g = 5;
    public static final int h = 6;
    public static final int i = 7;
    public static final int j = -1;
    public static final int k = 0;
    public static final int l = 0;
    public static final int m = -2;
    public static final int n = 1;
    public static final int o = 0;
    public ConstraintLayout.b a;
    public View b;

    public c(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof ConstraintLayout.b)) {
            throw new RuntimeException("Only children of ConstraintLayout.LayoutParams supported");
        }
        this.a = (ConstraintLayout.b) layoutParams;
        this.b = view;
    }

    private String sideToString(int side) {
        switch (side) {
            case 1:
                return itg.m0;
            case 2:
                return itg.o0;
            case 3:
                return "top";
            case 4:
                return "bottom";
            case 5:
                return "baseline";
            case 6:
                return "start";
            case 7:
                return "end";
            default:
                return "undefined";
        }
    }

    public c addToHorizontalChain(int leftId, int rightId) {
        connect(1, leftId, leftId == 0 ? 1 : 2, 0);
        connect(2, rightId, rightId == 0 ? 2 : 1, 0);
        if (leftId != 0) {
            new c(((ViewGroup) this.b.getParent()).findViewById(leftId)).connect(2, this.b.getId(), 1, 0);
        }
        if (rightId != 0) {
            new c(((ViewGroup) this.b.getParent()).findViewById(rightId)).connect(1, this.b.getId(), 2, 0);
        }
        return this;
    }

    public c addToHorizontalChainRTL(int leftId, int rightId) {
        connect(6, leftId, leftId == 0 ? 6 : 7, 0);
        connect(7, rightId, rightId == 0 ? 7 : 6, 0);
        if (leftId != 0) {
            new c(((ViewGroup) this.b.getParent()).findViewById(leftId)).connect(7, this.b.getId(), 6, 0);
        }
        if (rightId != 0) {
            new c(((ViewGroup) this.b.getParent()).findViewById(rightId)).connect(6, this.b.getId(), 7, 0);
        }
        return this;
    }

    public c addToVerticalChain(int topId, int bottomId) {
        connect(3, topId, topId == 0 ? 3 : 4, 0);
        connect(4, bottomId, bottomId == 0 ? 4 : 3, 0);
        if (topId != 0) {
            new c(((ViewGroup) this.b.getParent()).findViewById(topId)).connect(4, this.b.getId(), 3, 0);
        }
        if (bottomId != 0) {
            new c(((ViewGroup) this.b.getParent()).findViewById(bottomId)).connect(3, this.b.getId(), 4, 0);
        }
        return this;
    }

    public c alpha(float alpha) {
        this.b.setAlpha(alpha);
        return this;
    }

    public void apply() {
    }

    public c center(int firstID, int firstSide, int firstMargin, int secondId, int secondSide, int secondMargin, float bias) {
        if (firstMargin < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (secondMargin < 0) {
            throw new IllegalArgumentException("margin must be > 0");
        }
        if (bias <= 0.0f || bias > 1.0f) {
            throw new IllegalArgumentException("bias must be between 0 and 1 inclusive");
        }
        if (firstSide == 1 || firstSide == 2) {
            connect(1, firstID, firstSide, firstMargin);
            connect(2, secondId, secondSide, secondMargin);
            this.a.G = bias;
        } else if (firstSide == 6 || firstSide == 7) {
            connect(6, firstID, firstSide, firstMargin);
            connect(7, secondId, secondSide, secondMargin);
            this.a.G = bias;
        } else {
            connect(3, firstID, firstSide, firstMargin);
            connect(4, secondId, secondSide, secondMargin);
            this.a.H = bias;
        }
        return this;
    }

    public c centerHorizontally(int leftId, int leftSide, int leftMargin, int rightId, int rightSide, int rightMargin, float bias) {
        connect(1, leftId, leftSide, leftMargin);
        connect(2, rightId, rightSide, rightMargin);
        this.a.G = bias;
        return this;
    }

    public c centerHorizontallyRtl(int startId, int startSide, int startMargin, int endId, int endSide, int endMargin, float bias) {
        connect(6, startId, startSide, startMargin);
        connect(7, endId, endSide, endMargin);
        this.a.G = bias;
        return this;
    }

    public c centerVertically(int topId, int topSide, int topMargin, int bottomId, int bottomSide, int bottomMargin, float bias) {
        connect(3, topId, topSide, topMargin);
        connect(4, bottomId, bottomSide, bottomMargin);
        this.a.H = bias;
        return this;
    }

    public c connect(int startSide, int endID, int endSide, int margin) {
        switch (startSide) {
            case 1:
                if (endSide == 1) {
                    ConstraintLayout.b bVar = this.a;
                    bVar.e = endID;
                    bVar.f = -1;
                } else {
                    if (endSide != 2) {
                        throw new IllegalArgumentException("Left to " + sideToString(endSide) + " undefined");
                    }
                    ConstraintLayout.b bVar2 = this.a;
                    bVar2.f = endID;
                    bVar2.e = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).leftMargin = margin;
                return this;
            case 2:
                if (endSide == 1) {
                    ConstraintLayout.b bVar3 = this.a;
                    bVar3.g = endID;
                    bVar3.h = -1;
                } else {
                    if (endSide != 2) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    ConstraintLayout.b bVar4 = this.a;
                    bVar4.h = endID;
                    bVar4.g = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).rightMargin = margin;
                return this;
            case 3:
                if (endSide == 3) {
                    ConstraintLayout.b bVar5 = this.a;
                    bVar5.i = endID;
                    bVar5.j = -1;
                    bVar5.m = -1;
                    bVar5.n = -1;
                    bVar5.o = -1;
                } else {
                    if (endSide != 4) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    ConstraintLayout.b bVar6 = this.a;
                    bVar6.j = endID;
                    bVar6.i = -1;
                    bVar6.m = -1;
                    bVar6.n = -1;
                    bVar6.o = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).topMargin = margin;
                return this;
            case 4:
                if (endSide == 4) {
                    ConstraintLayout.b bVar7 = this.a;
                    bVar7.l = endID;
                    bVar7.k = -1;
                    bVar7.m = -1;
                    bVar7.n = -1;
                    bVar7.o = -1;
                } else {
                    if (endSide != 3) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    ConstraintLayout.b bVar8 = this.a;
                    bVar8.k = endID;
                    bVar8.l = -1;
                    bVar8.m = -1;
                    bVar8.n = -1;
                    bVar8.o = -1;
                }
                ((ViewGroup.MarginLayoutParams) this.a).bottomMargin = margin;
                return this;
            case 5:
                if (endSide == 5) {
                    ConstraintLayout.b bVar9 = this.a;
                    bVar9.m = endID;
                    bVar9.l = -1;
                    bVar9.k = -1;
                    bVar9.i = -1;
                    bVar9.j = -1;
                }
                if (endSide == 3) {
                    ConstraintLayout.b bVar10 = this.a;
                    bVar10.n = endID;
                    bVar10.l = -1;
                    bVar10.k = -1;
                    bVar10.i = -1;
                    bVar10.j = -1;
                } else {
                    if (endSide != 4) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    ConstraintLayout.b bVar11 = this.a;
                    bVar11.o = endID;
                    bVar11.l = -1;
                    bVar11.k = -1;
                    bVar11.i = -1;
                    bVar11.j = -1;
                }
                this.a.D = margin;
                return this;
            case 6:
                if (endSide == 6) {
                    ConstraintLayout.b bVar12 = this.a;
                    bVar12.t = endID;
                    bVar12.s = -1;
                } else {
                    if (endSide != 7) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    ConstraintLayout.b bVar13 = this.a;
                    bVar13.s = endID;
                    bVar13.t = -1;
                }
                this.a.setMarginStart(margin);
                return this;
            case 7:
                if (endSide == 7) {
                    ConstraintLayout.b bVar14 = this.a;
                    bVar14.v = endID;
                    bVar14.u = -1;
                } else {
                    if (endSide != 6) {
                        throw new IllegalArgumentException("right to " + sideToString(endSide) + " undefined");
                    }
                    ConstraintLayout.b bVar15 = this.a;
                    bVar15.u = endID;
                    bVar15.v = -1;
                }
                this.a.setMarginEnd(margin);
                return this;
            default:
                throw new IllegalArgumentException(sideToString(startSide) + " to " + sideToString(endSide) + " unknown");
        }
    }

    public c constrainDefaultHeight(int height) {
        this.a.Q = height;
        return this;
    }

    public c constrainDefaultWidth(int width) {
        this.a.P = width;
        return this;
    }

    public c constrainHeight(int height) {
        ((ViewGroup.MarginLayoutParams) this.a).height = height;
        return this;
    }

    public c constrainMaxHeight(int height) {
        this.a.U = height;
        return this;
    }

    public c constrainMaxWidth(int width) {
        this.a.T = width;
        return this;
    }

    public c constrainMinHeight(int height) {
        this.a.S = height;
        return this;
    }

    public c constrainMinWidth(int width) {
        this.a.R = width;
        return this;
    }

    public c constrainWidth(int width) {
        ((ViewGroup.MarginLayoutParams) this.a).width = width;
        return this;
    }

    public c dimensionRatio(String ratio) {
        this.a.I = ratio;
        return this;
    }

    public c elevation(float elevation) {
        this.b.setElevation(elevation);
        return this;
    }

    public c goneMargin(int anchor, int value) {
        switch (anchor) {
            case 1:
                this.a.w = value;
                return this;
            case 2:
                this.a.y = value;
                return this;
            case 3:
                this.a.x = value;
                return this;
            case 4:
                this.a.z = value;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.a.A = value;
                return this;
            case 7:
                this.a.B = value;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public c horizontalBias(float bias) {
        this.a.G = bias;
        return this;
    }

    public c horizontalChainStyle(int chainStyle) {
        this.a.N = chainStyle;
        return this;
    }

    public c horizontalWeight(float weight) {
        this.a.L = weight;
        return this;
    }

    public c margin(int anchor, int value) {
        switch (anchor) {
            case 1:
                ((ViewGroup.MarginLayoutParams) this.a).leftMargin = value;
                return this;
            case 2:
                ((ViewGroup.MarginLayoutParams) this.a).rightMargin = value;
                return this;
            case 3:
                ((ViewGroup.MarginLayoutParams) this.a).topMargin = value;
                return this;
            case 4:
                ((ViewGroup.MarginLayoutParams) this.a).bottomMargin = value;
                return this;
            case 5:
                throw new IllegalArgumentException("baseline does not support margins");
            case 6:
                this.a.setMarginStart(value);
                return this;
            case 7:
                this.a.setMarginEnd(value);
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public c removeConstraints(int anchor) {
        switch (anchor) {
            case 1:
                ConstraintLayout.b bVar = this.a;
                bVar.f = -1;
                bVar.e = -1;
                ((ViewGroup.MarginLayoutParams) bVar).leftMargin = -1;
                bVar.w = Integer.MIN_VALUE;
                return this;
            case 2:
                ConstraintLayout.b bVar2 = this.a;
                bVar2.h = -1;
                bVar2.g = -1;
                ((ViewGroup.MarginLayoutParams) bVar2).rightMargin = -1;
                bVar2.y = Integer.MIN_VALUE;
                return this;
            case 3:
                ConstraintLayout.b bVar3 = this.a;
                bVar3.j = -1;
                bVar3.i = -1;
                ((ViewGroup.MarginLayoutParams) bVar3).topMargin = -1;
                bVar3.x = Integer.MIN_VALUE;
                return this;
            case 4:
                ConstraintLayout.b bVar4 = this.a;
                bVar4.k = -1;
                bVar4.l = -1;
                ((ViewGroup.MarginLayoutParams) bVar4).bottomMargin = -1;
                bVar4.z = Integer.MIN_VALUE;
                return this;
            case 5:
                this.a.m = -1;
                return this;
            case 6:
                ConstraintLayout.b bVar5 = this.a;
                bVar5.s = -1;
                bVar5.t = -1;
                bVar5.setMarginStart(-1);
                this.a.A = Integer.MIN_VALUE;
                return this;
            case 7:
                ConstraintLayout.b bVar6 = this.a;
                bVar6.u = -1;
                bVar6.v = -1;
                bVar6.setMarginEnd(-1);
                this.a.B = Integer.MIN_VALUE;
                return this;
            default:
                throw new IllegalArgumentException("unknown constraint");
        }
    }

    public c removeFromHorizontalChain() {
        ConstraintLayout.b bVar = this.a;
        int i2 = bVar.f;
        int i3 = bVar.g;
        if (i2 == -1 && i3 == -1) {
            int i4 = bVar.s;
            int i5 = bVar.u;
            if (i4 != -1 || i5 != -1) {
                c cVar = new c(((ViewGroup) this.b.getParent()).findViewById(i4));
                c cVar2 = new c(((ViewGroup) this.b.getParent()).findViewById(i5));
                ConstraintLayout.b bVar2 = this.a;
                if (i4 != -1 && i5 != -1) {
                    cVar.connect(7, i5, 6, 0);
                    cVar2.connect(6, i2, 7, 0);
                } else if (i2 != -1 || i5 != -1) {
                    int i6 = bVar2.h;
                    if (i6 != -1) {
                        cVar.connect(7, i6, 7, 0);
                    } else {
                        int i7 = bVar2.e;
                        if (i7 != -1) {
                            cVar2.connect(6, i7, 6, 0);
                        }
                    }
                }
            }
            removeConstraints(6);
            removeConstraints(7);
        } else {
            c cVar3 = new c(((ViewGroup) this.b.getParent()).findViewById(i2));
            c cVar4 = new c(((ViewGroup) this.b.getParent()).findViewById(i3));
            ConstraintLayout.b bVar3 = this.a;
            if (i2 != -1 && i3 != -1) {
                cVar3.connect(2, i3, 1, 0);
                cVar4.connect(1, i2, 2, 0);
            } else if (i2 != -1 || i3 != -1) {
                int i8 = bVar3.h;
                if (i8 != -1) {
                    cVar3.connect(2, i8, 2, 0);
                } else {
                    int i9 = bVar3.e;
                    if (i9 != -1) {
                        cVar4.connect(1, i9, 1, 0);
                    }
                }
            }
            removeConstraints(1);
            removeConstraints(2);
        }
        return this;
    }

    public c removeFromVerticalChain() {
        ConstraintLayout.b bVar = this.a;
        int i2 = bVar.j;
        int i3 = bVar.k;
        if (i2 != -1 || i3 != -1) {
            c cVar = new c(((ViewGroup) this.b.getParent()).findViewById(i2));
            c cVar2 = new c(((ViewGroup) this.b.getParent()).findViewById(i3));
            ConstraintLayout.b bVar2 = this.a;
            if (i2 != -1 && i3 != -1) {
                cVar.connect(4, i3, 3, 0);
                cVar2.connect(3, i2, 4, 0);
            } else if (i2 != -1 || i3 != -1) {
                int i4 = bVar2.l;
                if (i4 != -1) {
                    cVar.connect(4, i4, 4, 0);
                } else {
                    int i5 = bVar2.i;
                    if (i5 != -1) {
                        cVar2.connect(3, i5, 3, 0);
                    }
                }
            }
        }
        removeConstraints(3);
        removeConstraints(4);
        return this;
    }

    public c rotation(float rotation) {
        this.b.setRotation(rotation);
        return this;
    }

    public c rotationX(float rotationX) {
        this.b.setRotationX(rotationX);
        return this;
    }

    public c rotationY(float rotationY) {
        this.b.setRotationY(rotationY);
        return this;
    }

    public c scaleX(float scaleX) {
        this.b.setScaleY(scaleX);
        return this;
    }

    public c scaleY(float scaleY) {
        return this;
    }

    public c transformPivot(float transformPivotX, float transformPivotY) {
        this.b.setPivotX(transformPivotX);
        this.b.setPivotY(transformPivotY);
        return this;
    }

    public c transformPivotX(float transformPivotX) {
        this.b.setPivotX(transformPivotX);
        return this;
    }

    public c transformPivotY(float transformPivotY) {
        this.b.setPivotY(transformPivotY);
        return this;
    }

    public c translation(float translationX, float translationY) {
        this.b.setTranslationX(translationX);
        this.b.setTranslationY(translationY);
        return this;
    }

    public c translationX(float translationX) {
        this.b.setTranslationX(translationX);
        return this;
    }

    public c translationY(float translationY) {
        this.b.setTranslationY(translationY);
        return this;
    }

    public c translationZ(float translationZ) {
        this.b.setTranslationZ(translationZ);
        return this;
    }

    public c verticalBias(float bias) {
        this.a.H = bias;
        return this;
    }

    public c verticalChainStyle(int chainStyle) {
        this.a.O = chainStyle;
        return this;
    }

    public c verticalWeight(float weight) {
        this.a.M = weight;
        return this;
    }

    public c visibility(int visibility) {
        this.b.setVisibility(visibility);
        return this;
    }

    public c centerHorizontally(int toView) {
        if (toView == 0) {
            center(0, 1, 0, 0, 2, 0, 0.5f);
        } else {
            center(toView, 2, 0, toView, 1, 0, 0.5f);
        }
        return this;
    }

    public c centerHorizontallyRtl(int toView) {
        if (toView == 0) {
            center(0, 6, 0, 0, 7, 0, 0.5f);
        } else {
            center(toView, 7, 0, toView, 6, 0, 0.5f);
        }
        return this;
    }

    public c centerVertically(int toView) {
        if (toView == 0) {
            center(0, 3, 0, 0, 4, 0, 0.5f);
        } else {
            center(toView, 4, 0, toView, 3, 0, 0.5f);
        }
        return this;
    }
}
