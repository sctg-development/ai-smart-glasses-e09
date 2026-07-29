package androidx.compose.animation;

import defpackage.ah8;
import defpackage.cz3;
import defpackage.ddf;
import defpackage.dm6;
import defpackage.dza;
import defpackage.edf;
import defpackage.jm2;
import defpackage.jqa;
import defpackage.k1b;
import defpackage.k65;
import defpackage.lpe;
import defpackage.o7f;
import defpackage.ocd;
import defpackage.om;
import defpackage.p9f;
import defpackage.qz3;
import defpackage.rk2;
import defpackage.rw2;
import defpackage.sqe;
import defpackage.ti8;
import defpackage.tw2;
import defpackage.tx;
import defpackage.ua1;
import defpackage.w1c;
import defpackage.wm6;

/* JADX INFO: loaded from: classes.dex */
@k65
@edf
public interface m extends androidx.compose.ui.layout.k {

    public interface a {
        @k1b
        w1c getClipPath(@dza d dVar, @dza ocd ocdVar, @dza ti8 ti8Var, @dza cz3 cz3Var);
    }

    public interface b {

        @dza
        public static final a a = a.a;

        public static final class a {
            public static final /* synthetic */ a a = new a();

            @dza
            public static final b b = C0034a.b;

            @dza
            public static final b c = C0035b.b;

            /* JADX INFO: renamed from: androidx.compose.animation.m$b$a$a, reason: collision with other inner class name */
            public static final class C0034a implements b {
                public static final C0034a b = new C0034a();

                @Override // androidx.compose.animation.m.b
                /* JADX INFO: renamed from: calculateSize-JyjRU_E */
                public final long mo239calculateSizeJyjRU_E(long j, long j2) {
                    return j2;
                }
            }

            /* JADX INFO: renamed from: androidx.compose.animation.m$b$a$b, reason: collision with other inner class name */
            public static final class C0035b implements b {
                public static final C0035b b = new C0035b();

                @Override // androidx.compose.animation.m.b
                /* JADX INFO: renamed from: calculateSize-JyjRU_E */
                public final long mo239calculateSizeJyjRU_E(long j, long j2) {
                    return j;
                }
            }

            private a() {
            }

            @dza
            public final b getAnimatedSize() {
                return b;
            }

            @dza
            public final b getContentSize() {
                return c;
            }
        }

        /* JADX INFO: renamed from: calculateSize-JyjRU_E, reason: not valid java name */
        long mo239calculateSizeJyjRU_E(long j, long j2);
    }

    public interface c {

        @dza
        public static final a a = a.a;

        public static final class a {
            public static final /* synthetic */ a a = new a();

            @dza
            public static final c b = i.b;

            private a() {
            }

            public static /* synthetic */ c ScaleToBounds$default(a aVar, rw2 rw2Var, om omVar, int i, Object obj) {
                if ((i & 1) != 0) {
                    rw2Var = rw2.a.getFillWidth();
                }
                if ((i & 2) != 0) {
                    omVar = om.a.getCenter();
                }
                return aVar.ScaleToBounds(rw2Var, omVar);
            }

            @dza
            public final c ScaleToBounds(@dza rw2 rw2Var, @dza om omVar) {
                return o.ScaleToBoundsCached(rw2Var, omVar);
            }

            @dza
            public final c getRemeasureToBounds() {
                return b;
            }
        }
    }

    @p9f({"SMAP\nSharedTransitionScope.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope$SharedContentState\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,1337:1\n81#2:1338\n107#2,2:1339\n*S KotlinDebug\n*F\n+ 1 SharedTransitionScope.kt\nandroidx/compose/animation/SharedTransitionScope$SharedContentState\n*L\n690#1:1338\n690#1:1339,2\n*E\n"})
    @ddf(parameters = 0)
    public static final class d {
        public static final int c = 8;

        @dza
        public final Object a;

        @dza
        public final jqa b = o7f.mutableStateOf$default(null, null, 2, null);

        public d(@dza Object obj) {
            this.a = obj;
        }

        private final l getNonNullInternalState() {
            l internalState$animation_release = getInternalState$animation_release();
            if (internalState$animation_release != null) {
                return internalState$animation_release;
            }
            throw new IllegalArgumentException("Error: SharedContentState has not been added to a sharedElement/sharedBoundsmodifier yet. Therefore the internal state has not bee initialized.");
        }

        @k1b
        public final w1c getClipPathInOverlay() {
            return getNonNullInternalState().getClipPathInOverlay$animation_release();
        }

        /* JADX WARN: Multi-variable type inference failed */
        @k1b
        public final l getInternalState$animation_release() {
            return (l) this.b.getValue();
        }

        @dza
        public final Object getKey() {
            return this.a;
        }

        @k1b
        public final d getParentSharedContentState() {
            l parentState = getNonNullInternalState().getParentState();
            if (parentState != null) {
                return parentState.getUserState();
            }
            return null;
        }

        public final boolean isMatchFound() {
            sqe sharedElement;
            l internalState$animation_release = getInternalState$animation_release();
            if (internalState$animation_release == null || (sharedElement = internalState$animation_release.getSharedElement()) == null) {
                return false;
            }
            return sharedElement.getFoundMatch();
        }

        public final void setInternalState$animation_release(@k1b l lVar) {
            this.b.setValue(lVar);
        }
    }

    public static final class e extends ah8 implements dm6<Boolean> {
        public e() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // defpackage.dm6
        @dza
        public final Boolean invoke() {
            return Boolean.valueOf(m.this.isTransitionActive());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ androidx.compose.ui.e renderInSharedTransitionScopeOverlay$default(m mVar, androidx.compose.ui.e eVar, dm6 dm6Var, float f, wm6 wm6Var, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: renderInSharedTransitionScopeOverlay");
        }
        if ((i & 1) != 0) {
            dm6Var = mVar.new e();
        }
        if ((i & 2) != 0) {
            f = 0.0f;
        }
        if ((i & 4) != 0) {
            wm6Var = o.d;
        }
        return mVar.renderInSharedTransitionScopeOverlay(eVar, dm6Var, f, wm6Var);
    }

    static /* synthetic */ g scaleInSharedContentToBounds$default(m mVar, rw2 rw2Var, om omVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scaleInSharedContentToBounds");
        }
        if ((i & 1) != 0) {
            rw2Var = rw2.a.getFit();
        }
        if ((i & 2) != 0) {
            omVar = om.a.getCenter();
        }
        return mVar.scaleInSharedContentToBounds(rw2Var, omVar);
    }

    static /* synthetic */ h scaleOutSharedContentToBounds$default(m mVar, rw2 rw2Var, om omVar, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: scaleOutSharedContentToBounds");
        }
        if ((i & 1) != 0) {
            rw2Var = rw2.a.getFit();
        }
        if ((i & 2) != 0) {
            omVar = om.a.getCenter();
        }
        return mVar.scaleOutSharedContentToBounds(rw2Var, omVar);
    }

    static /* synthetic */ androidx.compose.ui.e sharedBounds$default(m mVar, androidx.compose.ui.e eVar, d dVar, tx txVar, g gVar, h hVar, ua1 ua1Var, c cVar, b bVar, boolean z, float f, a aVar, int i, Object obj) {
        if (obj == null) {
            return mVar.sharedBounds(eVar, dVar, txVar, (i & 4) != 0 ? f.fadeIn$default(null, 0.0f, 3, null) : gVar, (i & 8) != 0 ? f.fadeOut$default(null, 0.0f, 3, null) : hVar, (i & 16) != 0 ? o.e : ua1Var, (i & 32) != 0 ? c.a.ScaleToBounds(rw2.a.getFillWidth(), om.a.getCenter()) : cVar, (i & 64) != 0 ? b.a.getContentSize() : bVar, (i & 128) != 0 ? true : z, (i & 256) != 0 ? 0.0f : f, (i & 512) != 0 ? o.c : aVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedBounds");
    }

    static /* synthetic */ androidx.compose.ui.e sharedElement$default(m mVar, androidx.compose.ui.e eVar, d dVar, tx txVar, ua1 ua1Var, b bVar, boolean z, float f, a aVar, int i, Object obj) {
        if (obj == null) {
            return mVar.sharedElement(eVar, dVar, txVar, (i & 4) != 0 ? o.e : ua1Var, (i & 8) != 0 ? b.a.getContentSize() : bVar, (i & 16) != 0 ? true : z, (i & 32) != 0 ? 0.0f : f, (i & 64) != 0 ? o.c : aVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedElement");
    }

    static /* synthetic */ androidx.compose.ui.e sharedElementWithCallerManagedVisibility$default(m mVar, androidx.compose.ui.e eVar, d dVar, boolean z, ua1 ua1Var, b bVar, boolean z2, float f, a aVar, int i, Object obj) {
        if (obj == null) {
            return mVar.sharedElementWithCallerManagedVisibility(eVar, dVar, z, (i & 4) != 0 ? o.e : ua1Var, (i & 8) != 0 ? b.a.getContentSize() : bVar, (i & 16) != 0 ? true : z2, (i & 32) != 0 ? 0.0f : f, (i & 64) != 0 ? o.c : aVar);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sharedElementWithCallerManagedVisibility");
    }

    @dza
    a OverlayClip(@dza lpe lpeVar);

    boolean isTransitionActive();

    @dza
    @rk2
    d rememberSharedContentState(@dza Object obj, @k1b jm2 jm2Var, int i);

    @dza
    androidx.compose.ui.e renderInSharedTransitionScopeOverlay(@dza androidx.compose.ui.e eVar, @dza dm6<Boolean> dm6Var, float f, @dza wm6<? super ti8, ? super cz3, ? extends w1c> wm6Var);

    @qz3(message = "This EnterTransition has been deprecated. Please replace the usage with resizeMode = ScaleToBounds(...) in sharedBounds to achieve the scale-to-bounds effect.")
    @dza
    default g scaleInSharedContentToBounds(@dza rw2 rw2Var, @dza om omVar) {
        return f.withEffect(g.a.getNone(), new tw2(rw2Var, omVar));
    }

    @qz3(message = "This ExitTransition has been deprecated.  Please replace the usage with resizeMode = ScaleToBounds(...) in sharedBounds to achieve the scale-to-bounds effect.")
    @dza
    default h scaleOutSharedContentToBounds(@dza rw2 rw2Var, @dza om omVar) {
        return f.withEffect(h.a.getNone(), new tw2(rw2Var, omVar));
    }

    @dza
    androidx.compose.ui.e sharedBounds(@dza androidx.compose.ui.e eVar, @dza d dVar, @dza tx txVar, @dza g gVar, @dza h hVar, @dza ua1 ua1Var, @dza c cVar, @dza b bVar, boolean z, float f, @dza a aVar);

    @dza
    androidx.compose.ui.e sharedElement(@dza androidx.compose.ui.e eVar, @dza d dVar, @dza tx txVar, @dza ua1 ua1Var, @dza b bVar, boolean z, float f, @dza a aVar);

    @dza
    androidx.compose.ui.e sharedElementWithCallerManagedVisibility(@dza androidx.compose.ui.e eVar, @dza d dVar, boolean z, @dza ua1 ua1Var, @dza b bVar, boolean z2, float f, @dza a aVar);

    @dza
    androidx.compose.ui.e skipToLookaheadSize(@dza androidx.compose.ui.e eVar);
}
