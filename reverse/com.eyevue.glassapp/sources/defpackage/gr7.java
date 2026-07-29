package defpackage;

import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes.dex */
@p9f({"SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVectorKt\n+ 3 JvmActuals.jvm.kt\nandroidx/compose/ui/platform/JvmActuals_jvmKt\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,184:1\n1208#2:185\n1187#2,2:186\n36#3:188\n36#3:190\n1#4:189\n460#5,11:191\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession\n*L\n124#1:185\n124#1:186,2\n137#1:188\n176#1:190\n179#1:191,11\n*E\n"})
public final class gr7 {

    @dza
    public final rgc a;

    @dza
    public final dm6<u1h> b;

    @dza
    public final Object c = new Object();

    @dza
    public pqa<WeakReference<m1b>> d = new pqa<>(new WeakReference[16], 0);
    public boolean e;

    @p9f({"SMAP\nAndroidPlatformTextInputSession.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n+ 2 MutableVector.kt\nandroidx/compose/runtime/collection/MutableVector\n*L\n1#1,184:1\n546#2,11:185\n*S KotlinDebug\n*F\n+ 1 AndroidPlatformTextInputSession.android.kt\nandroidx/compose/ui/platform/InputMethodSession$createInputConnection$1$1\n*L\n157#1:185,11\n*E\n"})
    public static final class a extends ah8 implements gm6<m1b, u1h> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(m1b m1bVar) {
            invoke2(m1bVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza m1b m1bVar) {
            int i;
            m1bVar.disposeDelegate();
            pqa pqaVar = gr7.this.d;
            int size = pqaVar.getSize();
            if (size <= 0) {
                i = -1;
                break;
            }
            Object[] content = pqaVar.getContent();
            i = 0;
            while (!t08.areEqual((WeakReference) content[i], m1bVar)) {
                i++;
                if (i >= size) {
                    i = -1;
                    break;
                }
            }
            if (i >= 0) {
                gr7.this.d.removeAt(i);
            }
            if (gr7.this.d.isEmpty()) {
                gr7.this.b.invoke();
            }
        }
    }

    public gr7(@dza rgc rgcVar, @dza dm6<u1h> dm6Var) {
        this.a = rgcVar;
        this.b = dm6Var;
    }

    @k1b
    public final InputConnection createInputConnection(@dza EditorInfo editorInfo) {
        synchronized (this.c) {
            if (this.e) {
                return null;
            }
            m1b m1bVarNullableInputConnectionWrapper = t1b.NullableInputConnectionWrapper(this.a.createInputConnection(editorInfo), new a());
            this.d.add(new WeakReference<>(m1bVarNullableInputConnectionWrapper));
            return m1bVarNullableInputConnectionWrapper;
        }
    }

    public final void dispose() {
        synchronized (this.c) {
            try {
                this.e = true;
                pqa<WeakReference<m1b>> pqaVar = this.d;
                int size = pqaVar.getSize();
                if (size > 0) {
                    WeakReference<m1b>[] content = pqaVar.getContent();
                    int i = 0;
                    do {
                        m1b m1bVar = content[i].get();
                        if (m1bVar != null) {
                            m1bVar.disposeDelegate();
                        }
                        i++;
                    } while (i < size);
                }
                this.d.clear();
                u1h u1hVar = u1h.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean isActive() {
        return !this.e;
    }
}
