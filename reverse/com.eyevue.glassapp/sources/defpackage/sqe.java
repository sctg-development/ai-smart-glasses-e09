package defpackage;

import androidx.compose.animation.l;
import androidx.compose.animation.n;
import androidx.compose.animation.o;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nSharedElement.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n+ 2 ListUtils.kt\nandroidx/compose/ui/util/ListUtilsKt\n+ 3 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,254:1\n101#2,2:255\n33#2,6:257\n103#2:263\n33#2,6:273\n101#2,2:279\n33#2,6:281\n103#2:287\n51#2,6:288\n81#3:264\n107#3,2:265\n81#3:267\n107#3,2:268\n81#3:270\n107#3,2:271\n*S KotlinDebug\n*F\n+ 1 SharedElement.kt\nandroidx/compose/animation/SharedElement\n*L\n43#1:255,2\n43#1:257,6\n43#1:263\n97#1:273,6\n115#1:279,2\n115#1:281,6\n115#1:287\n127#1:288,6\n45#1:264\n45#1:265,2\n79#1:267\n79#1:268,2\n83#1:270\n83#1:271,2\n*E\n"})
public final class sqe {
    public static final int j = 8;

    @dza
    public final Object a;

    @dza
    public final n b;

    @k1b
    public l f;

    @dza
    public final jqa c = o7f.mutableStateOf$default(null, null, 2, null);

    @dza
    public final jqa d = o7f.mutableStateOf$default(Boolean.FALSE, null, 2, null);

    @dza
    public final jqa e = o7f.mutableStateOf$default(null, null, 2, null);

    @dza
    public final p7f<l> g = j7f.mutableStateListOf();

    @dza
    public final gm6<sqe, u1h> h = new b();

    @dza
    public final dm6<u1h> i = new a();

    public static final class a extends ah8 implements dm6<u1h> {
        public a() {
            super(0);
        }

        @Override // defpackage.dm6
        public /* bridge */ /* synthetic */ u1h invoke() {
            invoke2();
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            sqe.this.hasVisibleContent();
        }
    }

    public static final class b extends ah8 implements gm6<sqe, u1h> {
        public b() {
            super(1);
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ u1h invoke(sqe sqeVar) {
            invoke2(sqeVar);
            return u1h.a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@dza sqe sqeVar) {
            sqe.this.updateMatch();
        }
    }

    public sqe(@dza Object obj, @dza n nVar) {
        this.a = obj;
        this.b = nVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final ocd get_targetBounds() {
        return (ocd) this.c.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean hasVisibleContent() {
        p7f<l> p7fVar = this.g;
        int size = p7fVar.size();
        for (int i = 0; i < size; i++) {
            if (p7fVar.get(i).getBoundsAnimation().getTarget()) {
                return true;
            }
        }
        return false;
    }

    private final void setFoundMatch(boolean z) {
        this.d.setValue(Boolean.valueOf(z));
    }

    private final void set_targetBounds(ocd ocdVar) {
        this.c.setValue(ocdVar);
    }

    public final void addState(@dza l lVar) {
        this.g.add(lVar);
        o.getSharedTransitionObserver().observeReads(this, this.h, this.i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @k1b
    public final ocd getCurrentBounds() {
        return (ocd) this.e.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean getFoundMatch() {
        return ((Boolean) this.d.getValue()).booleanValue();
    }

    @dza
    public final Object getKey() {
        return this.a;
    }

    @dza
    public final n getScope() {
        return this.b;
    }

    @dza
    public final p7f<l> getStates() {
        return this.g;
    }

    @k1b
    public final ocd getTargetBounds() {
        l lVar = this.f;
        set_targetBounds(lVar != null ? ucd.m4651Recttz77jQw(lVar.m237calculateLookaheadOffsetF1C5BW0(), lVar.m238getNonNullLookaheadSizeNHjbRc()) : null);
        return get_targetBounds();
    }

    @k1b
    public final l getTargetBoundsProvider$animation_release() {
        return this.f;
    }

    public final boolean isAnimating() {
        p7f<l> p7fVar = this.g;
        int size = p7fVar.size();
        for (int i = 0; i < size; i++) {
            if (p7fVar.get(i).getBoundsAnimation().isRunning()) {
                return getFoundMatch();
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: onLookaheadResult-v_w8tDc, reason: not valid java name */
    public final void m4425onLookaheadResultv_w8tDc(@dza l lVar, long j2, long j3) {
        if (lVar.getBoundsAnimation().getTarget()) {
            this.f = lVar;
            ocd ocdVar = get_targetBounds();
            kib kibVarM2888boximpl = ocdVar != null ? kib.m2888boximpl(ocdVar.m3562getTopLeftF1C5BW0()) : null;
            if (kibVarM2888boximpl == null ? false : kib.m2896equalsimpl0(kibVarM2888boximpl.m2909unboximpl(), j3)) {
                ocd ocdVar2 = get_targetBounds();
                v3f v3fVarM4806boximpl = ocdVar2 != null ? v3f.m4806boximpl(ocdVar2.m3560getSizeNHjbRc()) : null;
                if (v3fVarM4806boximpl == null ? false : v3f.m4814equalsimpl0(v3fVarM4806boximpl.m4823unboximpl(), j2)) {
                    return;
                }
            }
            ocd ocdVarM4651Recttz77jQw = ucd.m4651Recttz77jQw(j3, j2);
            set_targetBounds(ocdVarM4651Recttz77jQw);
            p7f<l> p7fVar = this.g;
            int size = p7fVar.size();
            for (int i = 0; i < size; i++) {
                sa1 boundsAnimation = p7fVar.get(i).getBoundsAnimation();
                ocd currentBounds = getCurrentBounds();
                t08.checkNotNull(currentBounds);
                boundsAnimation.animate(currentBounds, ocdVarM4651Recttz77jQw);
            }
        }
    }

    public final void onSharedTransitionFinished() {
        setFoundMatch(this.g.size() > 1 && hasVisibleContent());
        set_targetBounds(null);
    }

    public final void removeState(@dza l lVar) {
        this.g.remove(lVar);
        if (!this.g.isEmpty()) {
            o.getSharedTransitionObserver().observeReads(this, this.h, this.i);
        } else {
            updateMatch();
            o.getSharedTransitionObserver().clear(this);
        }
    }

    public final void setCurrentBounds(@k1b ocd ocdVar) {
        this.e.setValue(ocdVar);
    }

    public final void updateMatch() {
        boolean zHasVisibleContent = hasVisibleContent();
        if (this.g.size() > 1 && zHasVisibleContent) {
            setFoundMatch(true);
        } else if (!this.b.isTransitionActive() || !zHasVisibleContent) {
            setFoundMatch(false);
        }
        if (this.g.isEmpty()) {
            return;
        }
        o.getSharedTransitionObserver().observeReads(this, this.h, this.i);
    }

    public final void updateTargetBoundsProvider() {
        p7f<l> p7fVar = this.g;
        int size = p7fVar.size() - 1;
        l lVar = null;
        if (size >= 0) {
            while (true) {
                int i = size - 1;
                l lVar2 = p7fVar.get(size);
                if (lVar2.getBoundsAnimation().getTarget()) {
                    lVar = lVar2;
                }
                if (i < 0) {
                    break;
                } else {
                    size = i;
                }
            }
        }
        if (t08.areEqual(lVar, this.f)) {
            return;
        }
        this.f = lVar;
        set_targetBounds(null);
    }
}
