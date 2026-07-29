package defpackage;

import androidx.compose.animation.m;

/* JADX INFO: loaded from: classes.dex */
@ddf(parameters = 0)
@p9f({"SMAP\nBoundsAnimation.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n+ 2 SnapshotState.kt\nandroidx/compose/runtime/SnapshotStateKt__SnapshotStateKt\n*L\n1#1,102:1\n81#2:103\n107#2,2:104\n81#2:106\n107#2,2:107\n81#2:109\n107#2,2:110\n*S KotlinDebug\n*F\n+ 1 BoundsAnimation.kt\nandroidx/compose/animation/BoundsAnimation\n*L\n39#1:103\n39#1:104,2\n54#1:106\n54#1:107,2\n69#1:109\n69#1:110,2\n*E\n"})
@k65
public final class sa1 {
    public static final int g = 8;

    @dza
    public final m a;

    @dza
    public final hog<Boolean> b;

    @dza
    public final jqa c;

    @dza
    public final jqa d;

    @dza
    public dl5<ocd> e = ta1.a;

    @dza
    public final jqa f = o7f.mutableStateOf$default(null, null, 2, null);

    public static final class a extends ah8 implements gm6<hog.b<Boolean>, dl5<ocd>> {
        public a() {
            super(1);
        }

        @Override // defpackage.gm6
        @dza
        public final dl5<ocd> invoke(@dza hog.b<Boolean> bVar) {
            return sa1.this.getAnimationSpec();
        }
    }

    public static final class b extends ah8 implements gm6<Boolean, ocd> {
        public final /* synthetic */ ocd b;
        public final /* synthetic */ ocd c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(ocd ocdVar, ocd ocdVar2) {
            super(1);
            this.b = ocdVar;
            this.c = ocdVar2;
        }

        @Override // defpackage.gm6
        public /* bridge */ /* synthetic */ ocd invoke(Boolean bool) {
            return invoke(bool.booleanValue());
        }

        @dza
        public final ocd invoke(boolean z) {
            return z == sa1.this.getTransition().getTargetState().booleanValue() ? this.b : this.c;
        }
    }

    public sa1(@dza m mVar, @dza hog<Boolean> hogVar, @dza hog<Boolean>.a<ocd, vy> aVar, @dza ua1 ua1Var) {
        this.a = mVar;
        this.b = hogVar;
        this.c = o7f.mutableStateOf$default(aVar, null, 2, null);
        this.d = o7f.mutableStateOf$default(ua1Var, null, 2, null);
    }

    private final ua1 getBoundsTransform() {
        return (ua1) this.d.getValue();
    }

    private final void setAnimation(hog<Boolean>.a<ocd, vy> aVar) {
        this.c.setValue(aVar);
    }

    private final void setBoundsTransform(ua1 ua1Var) {
        this.d.setValue(ua1Var);
    }

    public final void animate(@dza ocd ocdVar, @dza ocd ocdVar2) {
        if (this.a.isTransitionActive()) {
            if (getAnimationState() == null) {
                this.e = getBoundsTransform().transform(ocdVar, ocdVar2);
            }
            setAnimationState(getAnimation().animate(new a(), new b(ocdVar2, ocdVar)));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @dza
    public final hog<Boolean>.a<ocd, vy> getAnimation() {
        return (hog.a) this.c.getValue();
    }

    @dza
    public final dl5<ocd> getAnimationSpec() {
        return this.e;
    }

    @k1b
    public final bff<ocd> getAnimationState() {
        return (bff) this.f.getValue();
    }

    public final boolean getTarget() {
        return this.b.getTargetState().booleanValue();
    }

    @dza
    public final hog<Boolean> getTransition() {
        return this.b;
    }

    @dza
    public final m getTransitionScope() {
        return this.a;
    }

    @k1b
    public final ocd getValue() {
        bff<ocd> animationState;
        if (!this.a.isTransitionActive() || (animationState = getAnimationState()) == null) {
            return null;
        }
        return animationState.getValue();
    }

    public final boolean isRunning() {
        hog parentTransition = this.b;
        while (parentTransition.getParentTransition() != null) {
            parentTransition = parentTransition.getParentTransition();
            t08.checkNotNull(parentTransition);
        }
        return !t08.areEqual(parentTransition.getCurrentState(), parentTransition.getTargetState());
    }

    public final void setAnimationSpec(@dza dl5<ocd> dl5Var) {
        this.e = dl5Var;
    }

    public final void setAnimationState(@k1b bff<ocd> bffVar) {
        this.f.setValue(bffVar);
    }

    public final void updateAnimation(@dza hog<Boolean>.a<ocd, vy> aVar, @dza ua1 ua1Var) {
        if (!t08.areEqual(getAnimation(), aVar)) {
            setAnimation(aVar);
            setAnimationState(null);
            this.e = ta1.a;
        }
        setBoundsTransform(ua1Var);
    }
}
