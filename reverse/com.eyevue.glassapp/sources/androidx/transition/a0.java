package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import defpackage.bpg;
import defpackage.fpd;
import defpackage.kjh;
import defpackage.kya;
import defpackage.l1b;
import defpackage.nrf;
import defpackage.pvg;
import defpackage.tgh;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 extends q {
    public static final String O1 = "android:visibility:screenLocation";
    public static final int P1 = 1;
    public static final int Q1 = 2;
    public int L1;
    public static final String M1 = "android:visibility:visibility";
    public static final String N1 = "android:visibility:parent";
    public static final String[] R1 = {M1, N1};

    public class a extends t {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ View b;
        public final /* synthetic */ View c;

        public a(ViewGroup viewGroup, View view, View view2) {
            this.a = viewGroup;
            this.b = view;
            this.c = view2;
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            this.c.setTag(R.id.save_overlay_view, null);
            tgh.b(this.a).remove(this.b);
            qVar.removeListener(this);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionPause(@kya q qVar) {
            tgh.b(this.a).remove(this.b);
        }

        @Override // androidx.transition.t, androidx.transition.q.h
        public void onTransitionResume(@kya q qVar) {
            if (this.b.getParent() == null) {
                tgh.b(this.a).add(this.b);
            } else {
                a0.this.cancel();
            }
        }
    }

    public static class b extends AnimatorListenerAdapter implements q.h, androidx.transition.a.InterfaceC0183a {
        public final View a;
        public final int b;
        public final ViewGroup c;
        public final boolean d;
        public boolean e;
        public boolean f = false;

        public b(View view, int i, boolean z) {
            this.a = view;
            this.b = i;
            this.c = (ViewGroup) view.getParent();
            this.d = z;
            suppressLayout(true);
        }

        private void hideViewWhenNotCanceled() {
            if (!this.f) {
                kjh.i(this.a, this.b);
                ViewGroup viewGroup = this.c;
                if (viewGroup != null) {
                    viewGroup.invalidate();
                }
            }
            suppressLayout(false);
        }

        private void suppressLayout(boolean z) {
            ViewGroup viewGroup;
            if (!this.d || this.e == z || (viewGroup = this.c) == null) {
                return;
            }
            this.e = z;
            tgh.c(viewGroup, z);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            this.f = true;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            hideViewWhenNotCanceled();
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0183a
        public void onAnimationPause(Animator animator) {
            if (this.f) {
                return;
            }
            kjh.i(this.a, this.b);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationRepeat(Animator animator) {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorPauseListener, androidx.transition.a.InterfaceC0183a
        public void onAnimationResume(Animator animator) {
            if (this.f) {
                return;
            }
            kjh.i(this.a, 0);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionCancel(@kya q qVar) {
        }

        @Override // androidx.transition.q.h
        public void onTransitionEnd(@kya q qVar) {
            hideViewWhenNotCanceled();
            qVar.removeListener(this);
        }

        @Override // androidx.transition.q.h
        public void onTransitionPause(@kya q qVar) {
            suppressLayout(false);
        }

        @Override // androidx.transition.q.h
        public void onTransitionResume(@kya q qVar) {
            suppressLayout(true);
        }

        @Override // androidx.transition.q.h
        public void onTransitionStart(@kya q qVar) {
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP_PREFIX})
    @Retention(RetentionPolicy.SOURCE)
    @nrf({"UniqueConstants"})
    public @interface c {
    }

    public static class d {
        public boolean a;
        public boolean b;
        public int c;
        public int d;
        public ViewGroup e;
        public ViewGroup f;
    }

    public a0() {
        this.L1 = 3;
    }

    private void captureValues(bpg bpgVar) {
        bpgVar.a.put(M1, Integer.valueOf(bpgVar.b.getVisibility()));
        bpgVar.a.put(N1, bpgVar.b.getParent());
        int[] iArr = new int[2];
        bpgVar.b.getLocationOnScreen(iArr);
        bpgVar.a.put(O1, iArr);
    }

    private d getVisibilityChangeInfo(bpg bpgVar, bpg bpgVar2) {
        d dVar = new d();
        dVar.a = false;
        dVar.b = false;
        if (bpgVar == null || !bpgVar.a.containsKey(M1)) {
            dVar.c = -1;
            dVar.e = null;
        } else {
            dVar.c = ((Integer) bpgVar.a.get(M1)).intValue();
            dVar.e = (ViewGroup) bpgVar.a.get(N1);
        }
        if (bpgVar2 == null || !bpgVar2.a.containsKey(M1)) {
            dVar.d = -1;
            dVar.f = null;
        } else {
            dVar.d = ((Integer) bpgVar2.a.get(M1)).intValue();
            dVar.f = (ViewGroup) bpgVar2.a.get(N1);
        }
        if (bpgVar != null && bpgVar2 != null) {
            int i = dVar.c;
            int i2 = dVar.d;
            if (i == i2 && dVar.e == dVar.f) {
                return dVar;
            }
            if (i != i2) {
                if (i == 0) {
                    dVar.b = false;
                    dVar.a = true;
                } else if (i2 == 0) {
                    dVar.b = true;
                    dVar.a = true;
                }
            } else if (dVar.f == null) {
                dVar.b = false;
                dVar.a = true;
            } else if (dVar.e == null) {
                dVar.b = true;
                dVar.a = true;
            }
        } else if (bpgVar == null && dVar.d == 0) {
            dVar.b = true;
            dVar.a = true;
        } else if (bpgVar2 == null && dVar.c == 0) {
            dVar.b = false;
            dVar.a = true;
        }
        return dVar;
    }

    @Override // androidx.transition.q
    public void captureEndValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    public void captureStartValues(@kya bpg bpgVar) {
        captureValues(bpgVar);
    }

    @Override // androidx.transition.q
    @l1b
    public Animator createAnimator(@kya ViewGroup viewGroup, @l1b bpg bpgVar, @l1b bpg bpgVar2) {
        d visibilityChangeInfo = getVisibilityChangeInfo(bpgVar, bpgVar2);
        if (!visibilityChangeInfo.a) {
            return null;
        }
        if (visibilityChangeInfo.e == null && visibilityChangeInfo.f == null) {
            return null;
        }
        return visibilityChangeInfo.b ? onAppear(viewGroup, bpgVar, visibilityChangeInfo.c, bpgVar2, visibilityChangeInfo.d) : onDisappear(viewGroup, bpgVar, visibilityChangeInfo.c, bpgVar2, visibilityChangeInfo.d);
    }

    public int getMode() {
        return this.L1;
    }

    @Override // androidx.transition.q
    @l1b
    public String[] getTransitionProperties() {
        return R1;
    }

    @Override // androidx.transition.q
    public boolean isTransitionRequired(bpg bpgVar, bpg bpgVar2) {
        if (bpgVar == null && bpgVar2 == null) {
            return false;
        }
        if (bpgVar != null && bpgVar2 != null && bpgVar2.a.containsKey(M1) != bpgVar.a.containsKey(M1)) {
            return false;
        }
        d visibilityChangeInfo = getVisibilityChangeInfo(bpgVar, bpgVar2);
        if (visibilityChangeInfo.a) {
            return visibilityChangeInfo.c == 0 || visibilityChangeInfo.d == 0;
        }
        return false;
    }

    public boolean isVisible(bpg bpgVar) {
        if (bpgVar == null) {
            return false;
        }
        return ((Integer) bpgVar.a.get(M1)).intValue() == 0 && ((View) bpgVar.a.get(N1)) != null;
    }

    public Animator onAppear(ViewGroup viewGroup, bpg bpgVar, int i, bpg bpgVar2, int i2) {
        if ((this.L1 & 1) != 1 || bpgVar2 == null) {
            return null;
        }
        if (bpgVar == null) {
            View view = (View) bpgVar2.b.getParent();
            if (getVisibilityChangeInfo(h(view, false), getTransitionValues(view, false)).a) {
                return null;
            }
        }
        return onAppear(viewGroup, bpgVar2.b, bpgVar, bpgVar2);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0036  */
    public Animator onDisappear(ViewGroup viewGroup, bpg bpgVar, int i, bpg bpgVar2, int i2) {
        View view;
        boolean z;
        boolean z2;
        View view2;
        if ((this.L1 & 2) != 2 || bpgVar == null) {
            return null;
        }
        View view3 = bpgVar.b;
        View viewA = bpgVar2 != null ? bpgVar2.b : null;
        View view4 = (View) view3.getTag(R.id.save_overlay_view);
        if (view4 != null) {
            view2 = null;
            z2 = true;
        } else {
            if (viewA == null || viewA.getParent() == null) {
                if (viewA != null) {
                    view = null;
                    z = false;
                } else {
                    viewA = null;
                    view = null;
                    z = true;
                }
            } else if (i2 == 4 || view3 == viewA) {
                view = viewA;
                z = false;
                viewA = null;
            } else {
                viewA = null;
                view = null;
                z = true;
            }
            if (z) {
                if (view3.getParent() != null) {
                    if (view3.getParent() instanceof View) {
                        View view5 = (View) view3.getParent();
                        if (getVisibilityChangeInfo(getTransitionValues(view5, true), h(view5, true)).a) {
                            int id = view5.getId();
                            if (view5.getParent() != null || id == -1 || viewGroup.findViewById(id) == null || !this.l1) {
                            }
                        } else {
                            viewA = w.a(viewGroup, view3, view5);
                        }
                    }
                    z2 = false;
                    View view6 = view;
                    view4 = viewA;
                    view2 = view6;
                }
                view2 = view;
                z2 = false;
                view4 = view3;
            } else {
                z2 = false;
                View view7 = view;
                view4 = viewA;
                view2 = view7;
            }
        }
        if (view4 == null) {
            if (view2 == null) {
                return null;
            }
            int visibility = view2.getVisibility();
            kjh.i(view2, 0);
            Animator animatorOnDisappear = onDisappear(viewGroup, view2, bpgVar, bpgVar2);
            if (animatorOnDisappear != null) {
                b bVar = new b(view2, i2, true);
                animatorOnDisappear.addListener(bVar);
                androidx.transition.a.a(animatorOnDisappear, bVar);
                addListener(bVar);
            } else {
                kjh.i(view2, visibility);
            }
            return animatorOnDisappear;
        }
        if (!z2) {
            int[] iArr = (int[]) bpgVar.a.get(O1);
            int i3 = iArr[0];
            int i4 = iArr[1];
            int[] iArr2 = new int[2];
            viewGroup.getLocationOnScreen(iArr2);
            view4.offsetLeftAndRight((i3 - iArr2[0]) - view4.getLeft());
            view4.offsetTopAndBottom((i4 - iArr2[1]) - view4.getTop());
            tgh.b(viewGroup).add(view4);
        }
        Animator animatorOnDisappear2 = onDisappear(viewGroup, view4, bpgVar, bpgVar2);
        if (!z2) {
            if (animatorOnDisappear2 == null) {
                tgh.b(viewGroup).remove(view4);
            } else {
                view3.setTag(R.id.save_overlay_view, view4);
                addListener(new a(viewGroup, view4, view3));
            }
        }
        return animatorOnDisappear2;
    }

    public void setMode(int i) {
        if ((i & (-4)) != 0) {
            throw new IllegalArgumentException("Only MODE_IN and MODE_OUT flags are allowed");
        }
        this.L1 = i;
    }

    @nrf({"RestrictedApi"})
    public a0(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.L1 = 3;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, p.e);
        int namedInt = pvg.getNamedInt(typedArrayObtainStyledAttributes, (XmlResourceParser) attributeSet, "transitionVisibilityMode", 0, 0);
        typedArrayObtainStyledAttributes.recycle();
        if (namedInt != 0) {
            setMode(namedInt);
        }
    }

    public Animator onAppear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        return null;
    }

    public Animator onDisappear(ViewGroup viewGroup, View view, bpg bpgVar, bpg bpgVar2) {
        return null;
    }
}
