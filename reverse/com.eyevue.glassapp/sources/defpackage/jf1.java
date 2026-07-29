package defpackage;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.cardview.widget.CardView;
import com.mylhyl.circledialog.CircleParams;
import com.mylhyl.circledialog.params.DialogParams;
import com.mylhyl.circledialog.params.PopupParams;
import java.util.LinkedList;
import java.util.Queue;

/* JADX INFO: loaded from: classes5.dex */
public final class jf1 extends af1 {
    public static final int p = 49;
    public static final int q = 81;
    public static final int r = 51;
    public static final int s = 83;
    public static final int t = 19;
    public static final int u = 53;
    public static final int v = 85;
    public static final int w = 21;
    public static final float x = 0.1f;
    public LinearLayout g;
    public View h;
    public b48 i;
    public int j;
    public int k;
    public int[] l;
    public int m;
    public com.mylhyl.circledialog.a.k n;
    public Queue<Integer> o;

    public class a implements View.OnLayoutChangeListener {
        public final /* synthetic */ DialogParams a;
        public final /* synthetic */ PopupParams b;

        public a(DialogParams dialogParams, PopupParams popupParams) {
            this.a = dialogParams;
            this.b = popupParams;
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            DialogParams dialogParams = this.a;
            float f = dialogParams.e;
            if (f == -2.0f || f != -1.0f) {
                dialogParams.e = jf1.this.c.getWidth();
            }
            jf1.this.handleAtLocation(this.a, this.b, i4, i8, this);
        }
    }

    public jf1(Context context, com.mylhyl.circledialog.a.k kVar, CircleParams circleParams, int[] iArr, int i) {
        super(context, circleParams);
        this.o = new LinkedList();
        this.n = kVar;
        this.l = iArr;
        this.m = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleAtLocation(DialogParams dialogParams, PopupParams popupParams, int i, int i2, View.OnLayoutChangeListener onLayoutChangeListener) {
        View view;
        if (!popupParams.i1 || this.g == null || (view = this.h) == null) {
            this.c.removeOnLayoutChangeListener(onLayoutChangeListener);
            resizeDialogSize(this.b.H, popupParams.j1, this.j, this.k, popupParams.g1, 0);
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) view.getLayoutParams();
        int[] iArr = popupParams.h1;
        if (iArr == null) {
            int i3 = (int) (dialogParams.e * 0.1f);
            layoutParams.width = i3;
            layoutParams.height = i3;
        } else {
            layoutParams.width = com.mylhyl.circledialog.a.dp2px(this.a, iArr[0]);
            layoutParams.height = com.mylhyl.circledialog.a.dp2px(this.a, iArr[1]);
        }
        if (i != 0 && i2 != 0 && i == i2) {
            int i4 = layoutParams.width;
            popupParams.g1 = i4;
            int i5 = this.k;
            if (i5 == 3) {
                layoutParams.leftMargin = i4;
            } else if (i5 == 48) {
                layoutParams.topMargin = i4;
            } else if (i5 == 5) {
                layoutParams.rightMargin = i4;
            } else if (i5 == 80) {
                layoutParams.bottomMargin = i4;
            }
            this.o.add(Integer.valueOf(i2));
            if (this.o.size() == 3) {
                int iIntValue = this.o.poll().intValue();
                while (true) {
                    if (!this.o.isEmpty()) {
                        Integer numPoll = this.o.poll();
                        if (numPoll != null && iIntValue != numPoll.intValue()) {
                            break;
                        }
                    } else {
                        this.c.removeOnLayoutChangeListener(onLayoutChangeListener);
                        break;
                    }
                }
            }
            resizeDialogSize(dialogParams, popupParams.j1, this.j, this.k, popupParams.g1, layoutParams.width);
        }
        this.h.setLayoutParams(layoutParams);
    }

    private void resizeDialogSize(DialogParams dialogParams, View view, int i, int i2, int i3, int i4) {
        int height;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = this.l;
        int i5 = iArr2[0];
        int i6 = iArr2[1];
        this.c.getHeight();
        int width = (i == 48 || i == 80) ? view.getWidth() / 2 : view.getWidth();
        if (i2 == 3) {
            width += (iArr[0] - (i4 / 2)) - i3;
        } else if (i2 == 5) {
            width = (((i5 - iArr[0]) - width) - (i4 / 2)) - i3;
        } else if (i2 == 1) {
            width += ((i5 / 2) - iArr[0]) * (-1);
        }
        dialogParams.M = width;
        if (i2 == 48) {
            height = (((iArr[1] - this.m) + (view.getHeight() / 2)) - (i4 / 2)) - i3;
        } else if (i2 == 80) {
            height = (((i6 - iArr[1]) - (view.getHeight() / 2)) - (i4 / 2)) - i3;
        } else if (i2 == 16) {
            height = (view.getHeight() / 2) + ((((i6 / 2) - iArr[1]) * (-1)) - (this.m / 2));
        } else {
            height = (i == 48 && (i2 == 3 || i2 == 5 || i2 == 1)) ? (iArr[1] - this.m) + view.getHeight() : i6 - iArr[1];
        }
        dialogParams.N = height;
        com.mylhyl.circledialog.a.k kVar = this.n;
        if (kVar != null) {
            kVar.dialogAtLocation(dialogParams.M, height);
        }
    }

    /* JADX WARN: Code duplicated, block: B:53:0x011f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:54:0x0121  */
    /* JADX WARN: Code duplicated, block: B:57:0x012a  */
    /* JADX WARN: Code duplicated, block: B:59:0x013c  */
    /* JADX WARN: Code duplicated, block: B:63:0x014c  */
    /* JADX WARN: Code duplicated, block: B:67:0x0169  */
    /* JADX WARN: Code duplicated, block: B:71:0x0199 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:76:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:78:0x01b1  */
    @Override // defpackage.ze1
    public void buildBodyView() {
        int height;
        int i;
        int height2;
        int height3;
        LinearLayout linearLayoutC;
        int i2;
        CardView cardViewB;
        int i3;
        int i4;
        int i5;
        CircleParams circleParams = this.b;
        DialogParams dialogParams = circleParams.H;
        if (dialogParams.e != 1.0f) {
            dialogParams.e = -2.0f;
        }
        PopupParams popupParams = circleParams.t1;
        switch (popupParams.Z) {
            case 119:
                this.j = 3;
                this.k = 16;
                dialogParams.a = 19;
                break;
            case 151:
                this.j = 3;
                this.k = 48;
                dialogParams.a = 51;
                break;
            case 183:
                this.j = 3;
                this.k = 80;
                dialogParams.a = 83;
                break;
            case 349:
                this.j = 48;
                this.k = 1;
                dialogParams.a = 49;
                break;
            case 351:
                this.j = 48;
                this.k = 3;
                dialogParams.a = 51;
                break;
            case 353:
                this.j = 48;
                this.k = 5;
                dialogParams.a = 53;
                break;
            case PopupParams.s1 /* 521 */:
                this.j = 5;
                this.k = 16;
                dialogParams.a = 21;
                break;
            case PopupParams.q1 /* 553 */:
                this.j = 5;
                this.k = 48;
                dialogParams.a = 53;
                break;
            case PopupParams.r1 /* 585 */:
                this.j = 5;
                this.k = 80;
                dialogParams.a = 85;
                break;
            case 781:
                this.j = 80;
                this.k = 1;
                dialogParams.a = 81;
                break;
            case 783:
                this.j = 80;
                this.k = 3;
                dialogParams.a = 83;
                break;
            case 785:
                this.j = 80;
                this.k = 5;
                dialogParams.a = 85;
                break;
        }
        View view = popupParams.j1;
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int[] iArr2 = this.l;
        int i6 = iArr2[0];
        int i7 = iArr2[1];
        int i8 = this.j;
        int width = (i8 == 48 || i8 == 80) ? view.getWidth() / 2 : view.getWidth();
        int i9 = this.k;
        if (i9 == 3) {
            width += iArr[0];
        } else if (i9 == 5) {
            width = (i6 - iArr[0]) - width;
        } else if (i9 == 1) {
            width += ((i6 / 2) - iArr[0]) * (-1);
        }
        dialogParams.M = width;
        if (i9 != 48) {
            if (i9 != 80) {
                if (i9 == 16) {
                    height3 = ((((i7 / 2) - iArr[1]) * (-1)) - (this.m / 2)) + (view.getHeight() / 2);
                } else if (this.j == 48 && (i9 == 3 || i9 == 5 || i9 == 1)) {
                    i = iArr[1] - this.m;
                    height2 = view.getHeight();
                } else {
                    height = iArr[1];
                }
                dialogParams.N = height3;
                linearLayoutC = c();
                linearLayoutC.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                i2 = this.j;
                if (i2 != 3 || i2 == 5) {
                    linearLayoutC.setOrientation(0);
                }
                this.c = linearLayoutC;
                if (popupParams.i1) {
                    LinearLayout linearLayout = new LinearLayout(this.a);
                    this.g = linearLayout;
                    linearLayout.setGravity(this.k);
                    i4 = this.j;
                    if (i4 != 48 || i4 == 80) {
                        this.g.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                    } else {
                        this.g.setLayoutParams(new LinearLayout.LayoutParams(-2, -1));
                    }
                    View view2 = new View(this.a);
                    this.h = view2;
                    this.g.addView(view2);
                    i5 = popupParams.e;
                    if (i5 == 0) {
                        i5 = dialogParams.H;
                    }
                    this.h.setBackground(new urg(this.j, i5));
                }
                cardViewB = b();
                cardViewB.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
                p81 p81Var = new p81(this.a, popupParams, dialogParams);
                this.i = p81Var;
                cardViewB.addView(p81Var.getView());
                i3 = this.j;
                if (i3 != 3 || i3 == 48) {
                    if (popupParams.i1) {
                        this.c.addView(this.g);
                    }
                    this.c.addView(cardViewB);
                } else {
                    this.c.addView(cardViewB);
                    if (popupParams.i1) {
                        this.c.addView(this.g);
                    }
                }
                this.c.addOnLayoutChangeListener(new a(dialogParams, popupParams));
            }
            i7 -= iArr[1];
            height = view.getHeight() / 2;
            height3 = i7 - height;
            dialogParams.N = height3;
            linearLayoutC = c();
            linearLayoutC.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            i2 = this.j;
            if (i2 != 3) {
                linearLayoutC.setOrientation(0);
            } else {
                linearLayoutC.setOrientation(0);
            }
            this.c = linearLayoutC;
            if (popupParams.i1) {
                LinearLayout linearLayout2 = new LinearLayout(this.a);
                this.g = linearLayout2;
                linearLayout2.setGravity(this.k);
                i4 = this.j;
                if (i4 != 48) {
                    this.g.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                } else {
                    this.g.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
                }
                View view3 = new View(this.a);
                this.h = view3;
                this.g.addView(view3);
                i5 = popupParams.e;
                if (i5 == 0) {
                    i5 = dialogParams.H;
                }
                this.h.setBackground(new urg(this.j, i5));
            }
            cardViewB = b();
            cardViewB.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
            p81 p81Var2 = new p81(this.a, popupParams, dialogParams);
            this.i = p81Var2;
            cardViewB.addView(p81Var2.getView());
            i3 = this.j;
            if (i3 != 3) {
                if (popupParams.i1) {
                    this.c.addView(this.g);
                }
                this.c.addView(cardViewB);
            } else {
                if (popupParams.i1) {
                    this.c.addView(this.g);
                }
                this.c.addView(cardViewB);
            }
            this.c.addOnLayoutChangeListener(new a(dialogParams, popupParams));
        }
        i = iArr[1] - this.m;
        height2 = view.getHeight() / 2;
        height3 = i + height2;
        dialogParams.N = height3;
        linearLayoutC = c();
        linearLayoutC.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
        i2 = this.j;
        if (i2 != 3) {
            linearLayoutC.setOrientation(0);
        } else {
            linearLayoutC.setOrientation(0);
        }
        this.c = linearLayoutC;
        if (popupParams.i1) {
            LinearLayout linearLayout3 = new LinearLayout(this.a);
            this.g = linearLayout3;
            linearLayout3.setGravity(this.k);
            i4 = this.j;
            if (i4 != 48) {
                this.g.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            } else {
                this.g.setLayoutParams(new LinearLayout.LayoutParams(-1, -2));
            }
            View view4 = new View(this.a);
            this.h = view4;
            this.g.addView(view4);
            i5 = popupParams.e;
            if (i5 == 0) {
                i5 = dialogParams.H;
            }
            this.h.setBackground(new urg(this.j, i5));
        }
        cardViewB = b();
        cardViewB.setLayoutParams(new LinearLayout.LayoutParams(-1, -2, 1.0f));
        p81 p81Var3 = new p81(this.a, popupParams, dialogParams);
        this.i = p81Var3;
        cardViewB.addView(p81Var3.getView());
        i3 = this.j;
        if (i3 != 3) {
            if (popupParams.i1) {
                this.c.addView(this.g);
            }
            this.c.addView(cardViewB);
        } else {
            if (popupParams.i1) {
                this.c.addView(this.g);
            }
            this.c.addView(cardViewB);
        }
        this.c.addOnLayoutChangeListener(new a(dialogParams, popupParams));
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ xg1 buildButton() {
        return super.buildButton();
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ a32 buildCloseImgView() {
        return super.buildCloseImgView();
    }

    @Override // defpackage.ze1
    public void refreshContent() {
        b48 b48Var = this.i;
        if (b48Var != null) {
            b48Var.refreshItems();
        }
    }

    @Override // defpackage.af1, defpackage.ze1
    public /* bridge */ /* synthetic */ void refreshTitle() {
        super.refreshTitle();
    }

    @Override // defpackage.ze1
    public b48 getBodyView() {
        return this.i;
    }
}
