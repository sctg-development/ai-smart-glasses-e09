package defpackage;

import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public interface jm2 {

    @dza
    public static final a a = a.a;

    public static final class a {
        public static final /* synthetic */ a a = new a();

        @dza
        public static final Object b = new C0451a();

        /* JADX INFO: renamed from: jm2$a$a, reason: collision with other inner class name */
        public static final class C0451a {
            @dza
            public String toString() {
                return "Empty";
            }
        }

        private a() {
        }

        @dza
        public final Object getEmpty() {
            return b;
        }

        @ox7
        public final void setTracer(@dza go2 go2Var) {
            qm2.a = go2Var;
        }
    }

    @pl2
    static /* synthetic */ void getApplier$annotations() {
    }

    @nx7
    static /* synthetic */ void getApplyCoroutineContext$annotations() {
    }

    @nx7
    static /* synthetic */ void getCompoundKeyHash$annotations() {
    }

    @pl2
    static /* synthetic */ void getCurrentMarker$annotations() {
    }

    @pl2
    static /* synthetic */ void getDefaultsInvalid$annotations() {
    }

    @pl2
    static /* synthetic */ void getInserting$annotations() {
    }

    @nx7
    static /* synthetic */ void getRecomposeScope$annotations() {
    }

    @pl2
    static /* synthetic */ void getRecomposeScopeIdentity$annotations() {
    }

    @pl2
    static /* synthetic */ void getSkipping$annotations() {
    }

    @pl2
    <V, T> void apply(V v, @dza wm6<? super T, ? super V, u1h> wm6Var);

    @nx7
    @dza
    jn2 buildContext();

    @pl2
    boolean changed(@k1b Object obj);

    @pl2
    default boolean changed(boolean z) {
        return changed(z);
    }

    @pl2
    default boolean changedInstance(@k1b Object obj) {
        return changed(obj);
    }

    void collectParameterInformation();

    @nx7
    <T> T consume(@dza qn2<T> qn2Var);

    @pl2
    <T> void createNode(@dza dm6<? extends T> dm6Var);

    @pl2
    void deactivateToEndGroup(boolean z);

    @pl2
    void disableReusing();

    @c0g
    void disableSourceInformation();

    @pl2
    void enableReusing();

    @pl2
    void endDefaults();

    @pl2
    void endMovableGroup();

    @pl2
    void endNode();

    @nx7
    void endProvider();

    @nx7
    void endProviders();

    @pl2
    void endReplaceGroup();

    @pl2
    void endReplaceableGroup();

    @pl2
    @k1b
    i8e endRestartGroup();

    @pl2
    void endReusableGroup();

    @pl2
    void endToMarker(int i);

    @dza
    l40<?> getApplier();

    @c0g
    @dza
    y03 getApplyCoroutineContext();

    @c0g
    @dza
    nz2 getComposition();

    @dza
    ln2 getCompositionData();

    int getCompoundKeyHash();

    @dza
    wn2 getCurrentCompositionLocalMap();

    int getCurrentMarker();

    boolean getDefaultsInvalid();

    boolean getInserting();

    @k1b
    mad getRecomposeScope();

    @k1b
    Object getRecomposeScopeIdentity();

    boolean getSkipping();

    @nx7
    void insertMovableContent(@dza zja<?> zjaVar, @k1b Object obj);

    @nx7
    void insertMovableContentReferences(@dza List<zvb<cka, cka>> list);

    @dza
    @pl2
    Object joinKey(@k1b Object obj, @k1b Object obj2);

    @nx7
    void recordSideEffect(@dza dm6<u1h> dm6Var);

    @nx7
    void recordUsed(@dza mad madVar);

    @pl2
    @k1b
    Object rememberedValue();

    @pl2
    void skipCurrentGroup();

    @pl2
    void skipToGroupEnd();

    void sourceInformation(@dza String str);

    void sourceInformationMarkerEnd();

    void sourceInformationMarkerStart(int i, @dza String str);

    @pl2
    void startDefaults();

    @pl2
    void startMovableGroup(int i, @k1b Object obj);

    @pl2
    void startNode();

    @nx7
    void startProvider(@dza yzc<?> yzcVar);

    @nx7
    void startProviders(@dza yzc<?>[] yzcVarArr);

    @pl2
    void startReplaceGroup(int i);

    @pl2
    void startReplaceableGroup(int i);

    @dza
    @pl2
    jm2 startRestartGroup(int i);

    @pl2
    void startReusableGroup(int i, @k1b Object obj);

    @pl2
    void startReusableNode();

    @pl2
    void updateRememberedValue(@k1b Object obj);

    @pl2
    void useNode();

    @pl2
    default boolean changed(char c) {
        return changed(c);
    }

    @pl2
    default boolean changed(byte b) {
        return changed(b);
    }

    @pl2
    default boolean changed(short s) {
        return changed(s);
    }

    @pl2
    default boolean changed(int i) {
        return changed(i);
    }

    @pl2
    default boolean changed(float f) {
        return changed(f);
    }

    @pl2
    default boolean changed(long j) {
        return changed(j);
    }

    @pl2
    default boolean changed(double d) {
        return changed(d);
    }
}
