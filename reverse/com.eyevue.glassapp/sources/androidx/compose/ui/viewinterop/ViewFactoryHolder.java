package androidx.compose.ui.viewinterop;

import android.content.Context;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.View;
import defpackage.ah8;
import defpackage.d3e;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.gm6;
import defpackage.gtb;
import defpackage.jn2;
import defpackage.k1b;
import defpackage.kw;
import defpackage.oo3;
import defpackage.p9f;
import defpackage.pta;
import defpackage.rih;
import defpackage.u1h;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nAndroidView.android.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AndroidView.android.kt\nandroidx/compose/ui/viewinterop/ViewFactoryHolder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,407:1\n1#2:408\n*E\n"})
public final class ViewFactoryHolder<T extends View> extends AndroidViewHolder implements rih {
    public static final int B1 = 8;

    @dza
    public gm6<? super T, u1h> A1;

    @dza
    public final T s1;

    @dza
    public final pta t1;

    @k1b
    public final d3e u1;
    public final int v1;

    @dza
    public final String w1;

    @k1b
    public d3e.a x1;

    @dza
    public gm6<? super T, u1h> y1;

    @dza
    public gm6<? super T, u1h> z1;

    public static final class a extends ah8 implements dm6<Object> {
        public final /* synthetic */ ViewFactoryHolder<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.a = viewFactoryHolder;
        }

        @Override // defpackage.dm6
        @k1b
        public final Object invoke() {
            SparseArray<Parcelable> sparseArray = new SparseArray<>();
            this.a.s1.saveHierarchyState(sparseArray);
            return sparseArray;
        }
    }

    public static final class b extends ah8 implements dm6<u1h> {
        public final /* synthetic */ ViewFactoryHolder<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.a = viewFactoryHolder;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.getReleaseBlock().invoke(this.a.s1);
            this.a.unregisterSaveStateProvider();
        }
    }

    public static final class c extends ah8 implements dm6<u1h> {
        public final /* synthetic */ ViewFactoryHolder<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.a = viewFactoryHolder;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.getResetBlock().invoke(this.a.s1);
        }
    }

    public static final class d extends ah8 implements dm6<u1h> {
        public final /* synthetic */ ViewFactoryHolder<T> a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(ViewFactoryHolder<T> viewFactoryHolder) {
            super(0);
            this.a = viewFactoryHolder;
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.a.getUpdateBlock().invoke(this.a.s1);
        }
    }

    public /* synthetic */ ViewFactoryHolder(Context context, jn2 jn2Var, View view, pta ptaVar, d3e d3eVar, int i, gtb gtbVar, int i2, oo3 oo3Var) {
        this(context, (i2 & 2) != 0 ? null : jn2Var, view, (i2 & 8) != 0 ? new pta() : ptaVar, d3eVar, i, gtbVar);
    }

    private final void registerSaveStateProvider() {
        d3e d3eVar = this.u1;
        if (d3eVar != null) {
            setSavableRegistryEntry(d3eVar.registerProvider(this.w1, new a(this)));
        }
    }

    private final void setSavableRegistryEntry(d3e.a aVar) {
        d3e.a aVar2 = this.x1;
        if (aVar2 != null) {
            aVar2.unregister();
        }
        this.x1 = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void unregisterSaveStateProvider() {
        setSavableRegistryEntry(null);
    }

    @dza
    public final pta getDispatcher() {
        return this.t1;
    }

    @dza
    public final gm6<T, u1h> getReleaseBlock() {
        return this.A1;
    }

    @dza
    public final gm6<T, u1h> getResetBlock() {
        return this.z1;
    }

    @dza
    public final gm6<T, u1h> getUpdateBlock() {
        return this.y1;
    }

    @Override // defpackage.rih
    @dza
    public View getViewRoot() {
        return this;
    }

    public final void setReleaseBlock(@dza gm6<? super T, u1h> gm6Var) {
        this.A1 = gm6Var;
        setRelease(new b(this));
    }

    public final void setResetBlock(@dza gm6<? super T, u1h> gm6Var) {
        this.z1 = gm6Var;
        setReset(new c(this));
    }

    public final void setUpdateBlock(@dza gm6<? super T, u1h> gm6Var) {
        this.y1 = gm6Var;
        setUpdate(new d(this));
    }

    private ViewFactoryHolder(Context context, jn2 jn2Var, T t, pta ptaVar, d3e d3eVar, int i, gtb gtbVar) {
        super(context, jn2Var, i, ptaVar, t, gtbVar);
        this.s1 = t;
        this.t1 = ptaVar;
        this.u1 = d3eVar;
        this.v1 = i;
        setClipChildren(false);
        String strValueOf = String.valueOf(i);
        this.w1 = strValueOf;
        Object objConsumeRestored = d3eVar != null ? d3eVar.consumeRestored(strValueOf) : null;
        SparseArray<Parcelable> sparseArray = objConsumeRestored instanceof SparseArray ? (SparseArray) objConsumeRestored : null;
        if (sparseArray != null) {
            t.restoreHierarchyState(sparseArray);
        }
        registerSaveStateProvider();
        this.y1 = kw.getNoOpUpdate();
        this.z1 = kw.getNoOpUpdate();
        this.A1 = kw.getNoOpUpdate();
    }

    public /* synthetic */ ViewFactoryHolder(Context context, gm6 gm6Var, jn2 jn2Var, d3e d3eVar, int i, gtb gtbVar, int i2, oo3 oo3Var) {
        this(context, gm6Var, (i2 & 4) != 0 ? null : jn2Var, d3eVar, i, gtbVar);
    }

    public ViewFactoryHolder(@dza Context context, @dza gm6<? super Context, ? extends T> gm6Var, @k1b jn2 jn2Var, @k1b d3e d3eVar, int i, @dza gtb gtbVar) {
        this(context, jn2Var, gm6Var.invoke(context), null, d3eVar, i, gtbVar, 8, null);
    }
}
