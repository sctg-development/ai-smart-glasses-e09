package defpackage;

import androidx.compose.ui.e;
import androidx.compose.ui.input.pointer.SuspendPointerInputElement;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nSuspendingPointerInputFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputFilterKt\n+ 2 ArrayIntrinsics.kt\nkotlin/ArrayIntrinsicsKt\n*L\n1#1,831:1\n26#2:832\n*S KotlinDebug\n*F\n+ 1 SuspendingPointerInputFilter.kt\nandroidx/compose/ui/input/pointer/SuspendingPointerInputFilterKt\n*L\n790#1:832\n*E\n"})
public final class zrf {

    @dza
    public static final String a = "Modifier.pointerInput must provide one or more 'key' parameters that define the identity of the modifier and determine when its previous input processing coroutine should be cancelled and a new effect launched for the new key.";

    @dza
    public static final akc b = new akc(t82.emptyList());

    @dza
    public static final StackTraceElement[] c = new StackTraceElement[0];

    @dza
    public static final asf SuspendingPointerInputModifierNode(@dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return new bsf(null, null, null, wm6Var);
    }

    private static /* synthetic */ void getPointerInputModifierNoParamError$annotations() {
    }

    @qz3(level = uz3.ERROR, message = a)
    @dza
    public static final e pointerInput(@dza e eVar, @dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        throw new IllegalStateException(a);
    }

    @dza
    public static final e pointerInput(@dza e eVar, @k1b Object obj, @dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return eVar.then(new SuspendPointerInputElement(obj, null, null, wm6Var, 6, null));
    }

    @dza
    public static final e pointerInput(@dza e eVar, @k1b Object obj, @k1b Object obj2, @dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return eVar.then(new SuspendPointerInputElement(obj, obj2, null, wm6Var, 4, null));
    }

    @dza
    public static final e pointerInput(@dza e eVar, @dza Object[] objArr, @dza wm6<? super zkc, ? super uy2<? super u1h>, ? extends Object> wm6Var) {
        return eVar.then(new SuspendPointerInputElement(null, null, objArr, wm6Var, 3, null));
    }
}
