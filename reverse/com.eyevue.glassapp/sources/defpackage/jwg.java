package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache\n+ 2 Synchronization.jvm.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n*L\n1#1,256:1\n26#2:257\n26#2:258\n26#2:259\n26#2:260\n26#2:261\n26#2:262\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache\n*L\n172#1:257\n209#1:258\n226#1:259\n239#1:260\n246#1:261\n252#1:262\n*E\n"})
public final class jwg {
    public static final int c = 8;

    @dza
    public final gtf a = atf.createSynchronizedObject();

    @dza
    public final ec9<iwg, kwg> b = new ec9<>(16);

    @p9f({"SMAP\nFontFamilyResolver.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache$runCached$currentTypefaceResult$1\n+ 2 Synchronization.jvm.kt\nandroidx/compose/ui/text/platform/Synchronization_jvmKt\n*L\n1#1,256:1\n26#2:257\n*S KotlinDebug\n*F\n+ 1 FontFamilyResolver.kt\nandroidx/compose/ui/text/font/TypefaceRequestCache$runCached$currentTypefaceResult$1\n*L\n198#1:257\n*E\n"})
    public static final class a extends ah8 implements gm6<kwg, u1h> {
        public final /* synthetic */ iwg b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(iwg iwgVar) {
            super(1);
            this.b = iwgVar;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(kwg kwgVar) {
            invoke2(kwgVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza kwg kwgVar) {
            gtf lock$ui_text_release = jwg.this.getLock$ui_text_release();
            jwg jwgVar = jwg.this;
            iwg iwgVar = this.b;
            synchronized (lock$ui_text_release) {
                try {
                    if (kwgVar.getCacheable()) {
                        jwgVar.b.put(iwgVar, kwgVar);
                    } else {
                        jwgVar.b.remove(iwgVar);
                    }
                    u1h u1hVar = u1h.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    @k1b
    public final kwg get$ui_text_release(@dza iwg iwgVar) {
        kwg kwgVar;
        synchronized (this.a) {
            kwgVar = this.b.get(iwgVar);
        }
        return kwgVar;
    }

    @dza
    public final gtf getLock$ui_text_release() {
        return this.a;
    }

    public final int getSize$ui_text_release() {
        int size;
        synchronized (this.a) {
            size = this.b.size();
        }
        return size;
    }

    public final void preWarmCache(@dza List<iwg> list, @dza gm6<? super iwg, ? extends kwg> gm6Var) {
        kwg kwgVar;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            iwg iwgVar = list.get(i);
            synchronized (this.a) {
                kwgVar = this.b.get(iwgVar);
            }
            if (kwgVar == null) {
                try {
                    kwg kwgVarInvoke = gm6Var.invoke(iwgVar);
                    if (kwgVarInvoke instanceof kwg.a) {
                        continue;
                    } else {
                        synchronized (this.a) {
                            this.b.put(iwgVar, kwgVarInvoke);
                        }
                    }
                } catch (Exception e) {
                    throw new IllegalStateException("Could not load font", e);
                }
            }
        }
    }

    @dza
    public final bff<Object> runCached(@dza iwg iwgVar, @dza gm6<? super gm6<? super kwg, u1h>, ? extends kwg> gm6Var) {
        synchronized (this.a) {
            kwg kwgVar = this.b.get(iwgVar);
            if (kwgVar != null) {
                if (kwgVar.getCacheable()) {
                    return kwgVar;
                }
                this.b.remove(iwgVar);
            }
            try {
                kwg kwgVarInvoke = gm6Var.invoke(new a(iwgVar));
                synchronized (this.a) {
                    try {
                        if (this.b.get(iwgVar) == null && kwgVarInvoke.getCacheable()) {
                            this.b.put(iwgVar, kwgVarInvoke);
                        }
                        u1h u1hVar = u1h.a;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
                return kwgVarInvoke;
            } catch (Exception e) {
                throw new IllegalStateException("Could not load font", e);
            }
        }
    }
}
