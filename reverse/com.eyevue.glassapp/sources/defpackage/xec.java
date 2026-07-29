package defpackage;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;

/* JADX INFO: loaded from: classes.dex */
public final class xec {

    public static final class a<T> implements dv5 {
        public final /* synthetic */ Activity a;

        public a(Activity activity) {
            this.a = activity;
        }

        @Override // defpackage.dv5
        public /* bridge */ /* synthetic */ Object emit(Object obj, uy2 uy2Var) {
            return emit((Rect) obj, (uy2<? super u1h>) uy2Var);
        }

        @k1b
        public final Object emit(@dza Rect rect, @dza uy2<? super u1h> uy2Var) {
            l00.a.setPipParamsSourceRectHint(this.a, rect);
            return u1h.a;
        }
    }

    @si3(c = "androidx.activity.PipHintTrackerKt$trackPipAnimationHintView$flow$1", f = "PipHintTracker.kt", i = {}, l = {85}, m = "invokeSuspend", n = {}, s = {})
    public static final class b extends yrf implements wm6<yvc<? super Rect>, uy2<? super u1h>, Object> {
        public int a;
        public /* synthetic */ Object b;
        public final /* synthetic */ View c;

        public static final class a extends ah8 implements dm6<u1h> {
            public final /* synthetic */ View a;
            public final /* synthetic */ ViewTreeObserver.OnScrollChangedListener b;
            public final /* synthetic */ View.OnLayoutChangeListener c;
            public final /* synthetic */ ViewOnAttachStateChangeListenerC0770b d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View.OnLayoutChangeListener onLayoutChangeListener, ViewOnAttachStateChangeListenerC0770b viewOnAttachStateChangeListenerC0770b) {
                super(0);
                this.a = view;
                this.b = onScrollChangedListener;
                this.c = onLayoutChangeListener;
                this.d = viewOnAttachStateChangeListenerC0770b;
            }

            @Override // defpackage.dm6
            public /* bridge */ /* synthetic */ u1h invoke() {
                invoke2();
                return u1h.a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.a.getViewTreeObserver().removeOnScrollChangedListener(this.b);
                this.a.removeOnLayoutChangeListener(this.c);
                this.a.removeOnAttachStateChangeListener(this.d);
            }
        }

        /* JADX INFO: renamed from: xec$b$b, reason: collision with other inner class name */
        public static final class ViewOnAttachStateChangeListenerC0770b implements View.OnAttachStateChangeListener {
            public final /* synthetic */ yvc<Rect> a;
            public final /* synthetic */ View b;
            public final /* synthetic */ ViewTreeObserver.OnScrollChangedListener c;
            public final /* synthetic */ View.OnLayoutChangeListener d;

            /* JADX WARN: Multi-variable type inference failed */
            public ViewOnAttachStateChangeListenerC0770b(yvc<? super Rect> yvcVar, View view, ViewTreeObserver.OnScrollChangedListener onScrollChangedListener, View.OnLayoutChangeListener onLayoutChangeListener) {
                this.a = yvcVar;
                this.b = view;
                this.c = onScrollChangedListener;
                this.d = onLayoutChangeListener;
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(@dza View view) {
                this.a.mo1088trySendJP2dKIU(xec.trackPipAnimationHintView$positionInWindow(this.b));
                this.b.getViewTreeObserver().addOnScrollChangedListener(this.c);
                this.b.addOnLayoutChangeListener(this.d);
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(@dza View view) {
                view.getViewTreeObserver().removeOnScrollChangedListener(this.c);
                view.removeOnLayoutChangeListener(this.d);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(View view, uy2<? super b> uy2Var) {
            super(2, uy2Var);
            this.c = view;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$0(yvc yvcVar, View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            if (i == i5 && i3 == i7 && i2 == i6 && i4 == i8) {
                return;
            }
            yvcVar.mo1088trySendJP2dKIU(xec.trackPipAnimationHintView$positionInWindow(view));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final void invokeSuspend$lambda$1(yvc yvcVar, View view) {
            yvcVar.mo1088trySendJP2dKIU(xec.trackPipAnimationHintView$positionInWindow(view));
        }

        @Override // defpackage.wo0
        @dza
        public final uy2<u1h> create(@k1b Object obj, @dza uy2<?> uy2Var) {
            b bVar = new b(this.c, uy2Var);
            bVar.b = obj;
            return bVar;
        }

        @Override // defpackage.wm6
        @k1b
        public final Object invoke(@dza yvc<? super Rect> yvcVar, @k1b uy2<? super u1h> uy2Var) {
            return ((b) create(yvcVar, uy2Var)).invokeSuspend(u1h.a);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
            int i = this.a;
            if (i == 0) {
                opd.throwOnFailure(obj);
                final yvc yvcVar = (yvc) this.b;
                View.OnLayoutChangeListener onLayoutChangeListener = new View.OnLayoutChangeListener() { // from class: yec
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
                        xec.b.invokeSuspend$lambda$0(yvcVar, view, i2, i3, i4, i5, i6, i7, i8, i9);
                    }
                };
                final View view = this.c;
                ViewTreeObserver.OnScrollChangedListener onScrollChangedListener = new ViewTreeObserver.OnScrollChangedListener() { // from class: zec
                    @Override // android.view.ViewTreeObserver.OnScrollChangedListener
                    public final void onScrollChanged() {
                        xec.b.invokeSuspend$lambda$1(yvcVar, view);
                    }
                };
                ViewOnAttachStateChangeListenerC0770b viewOnAttachStateChangeListenerC0770b = new ViewOnAttachStateChangeListenerC0770b(yvcVar, this.c, onScrollChangedListener, onLayoutChangeListener);
                if (e00.a.isAttachedToWindow(this.c)) {
                    yvcVar.mo1088trySendJP2dKIU(xec.trackPipAnimationHintView$positionInWindow(this.c));
                    this.c.getViewTreeObserver().addOnScrollChangedListener(onScrollChangedListener);
                    this.c.addOnLayoutChangeListener(onLayoutChangeListener);
                }
                this.c.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC0770b);
                a aVar = new a(this.c, onScrollChangedListener, onLayoutChangeListener, viewOnAttachStateChangeListenerC0770b);
                this.a = 1;
                if (uvc.awaitClose(yvcVar, aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
    }

    @smd(26)
    @k1b
    public static final Object trackPipAnimationHintView(@dza Activity activity, @dza View view, @dza uy2<? super u1h> uy2Var) {
        Object objCollect = mv5.callbackFlow(new b(view, null)).collect(new a(activity), uy2Var);
        return objCollect == w08.getCOROUTINE_SUSPENDED() ? objCollect : u1h.a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Rect trackPipAnimationHintView$positionInWindow(View view) {
        Rect rect = new Rect();
        view.getGlobalVisibleRect(rect);
        return rect;
    }
}
