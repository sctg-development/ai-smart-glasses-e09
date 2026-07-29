package defpackage;

/* JADX INFO: loaded from: classes5.dex */
@p3f
public final class ene {

    @dza
    public static final a c = new a(null);

    @dza
    public final ooe a;

    @dza
    public final ooe b;

    public static final class a {
        public /* synthetic */ a(oo3 oo3Var) {
            this();
        }

        @dza
        public final ene getInstance() {
            return ((com.google.firebase.sessions.b) vn5.getApp(fl5.a).get(com.google.firebase.sessions.b.class)).getSessionsSettings();
        }

        private a() {
        }
    }

    @si3(c = "com.google.firebase.sessions.settings.SessionsSettings", f = "SessionsSettings.kt", i = {0}, l = {98, 99}, m = "updateSettings", n = {"this"}, s = {"L$0"})
    public static final class b extends xy2 {
        public Object a;
        public /* synthetic */ Object b;
        public int d;

        public b(uy2<? super b> uy2Var) {
            super(uy2Var);
        }

        @Override // defpackage.wo0
        @k1b
        public final Object invokeSuspend(@dza Object obj) {
            this.b = obj;
            this.d |= Integer.MIN_VALUE;
            return ene.this.updateSettings(this);
        }
    }

    @ip7
    public ene(@dza @k09 ooe ooeVar, @pgd @dza ooe ooeVar2) {
        t08.checkNotNullParameter(ooeVar, "localOverrideSettings");
        t08.checkNotNullParameter(ooeVar2, "remoteSettings");
        this.a = ooeVar;
        this.b = ooeVar2;
    }

    private final boolean isValidSamplingRate(double d) {
        return 0.0d <= d && d <= 1.0d;
    }

    /* JADX INFO: renamed from: isValidSessionRestartTimeout-LRDsOJo, reason: not valid java name */
    private final boolean m1717isValidSessionRestartTimeoutLRDsOJo(long j) {
        return dl4.m1386isPositiveimpl(j) && dl4.m1381isFiniteimpl(j);
    }

    public final double getSamplingRate() {
        Double samplingRate = this.a.getSamplingRate();
        if (samplingRate != null) {
            double dDoubleValue = samplingRate.doubleValue();
            if (isValidSamplingRate(dDoubleValue)) {
                return dDoubleValue;
            }
        }
        Double samplingRate2 = this.b.getSamplingRate();
        if (samplingRate2 == null) {
            return 1.0d;
        }
        double dDoubleValue2 = samplingRate2.doubleValue();
        if (isValidSamplingRate(dDoubleValue2)) {
            return dDoubleValue2;
        }
        return 1.0d;
    }

    /* JADX INFO: renamed from: getSessionRestartTimeout-UwyO8pc, reason: not valid java name */
    public final long m1718getSessionRestartTimeoutUwyO8pc() {
        dl4 dl4VarMo2407getSessionRestartTimeoutFghU774 = this.a.mo2407getSessionRestartTimeoutFghU774();
        if (dl4VarMo2407getSessionRestartTimeoutFghU774 != null) {
            long jM1405unboximpl = dl4VarMo2407getSessionRestartTimeoutFghU774.m1405unboximpl();
            if (m1717isValidSessionRestartTimeoutLRDsOJo(jM1405unboximpl)) {
                return jM1405unboximpl;
            }
        }
        dl4 dl4VarMo2407getSessionRestartTimeoutFghU775 = this.b.mo2407getSessionRestartTimeoutFghU774();
        if (dl4VarMo2407getSessionRestartTimeoutFghU775 != null) {
            long jM1405unboximpl2 = dl4VarMo2407getSessionRestartTimeoutFghU775.m1405unboximpl();
            if (m1717isValidSessionRestartTimeoutLRDsOJo(jM1405unboximpl2)) {
                return jM1405unboximpl2;
            }
        }
        dl4.a aVar = dl4.b;
        return hl4.toDuration(30, nl4.MINUTES);
    }

    public final boolean getSessionsEnabled() {
        Boolean sessionEnabled = this.a.getSessionEnabled();
        if (sessionEnabled != null) {
            return sessionEnabled.booleanValue();
        }
        Boolean sessionEnabled2 = this.b.getSessionEnabled();
        if (sessionEnabled2 != null) {
            return sessionEnabled2.booleanValue();
        }
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @k1b
    public final Object updateSettings(@dza uy2<? super u1h> uy2Var) {
        b bVar;
        ene eneVar;
        if (uy2Var instanceof b) {
            bVar = (b) uy2Var;
            int i = bVar.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                bVar.d = i - Integer.MIN_VALUE;
            } else {
                bVar = new b(uy2Var);
            }
        } else {
            bVar = new b(uy2Var);
        }
        Object obj = bVar.b;
        Object coroutine_suspended = w08.getCOROUTINE_SUSPENDED();
        int i2 = bVar.d;
        if (i2 != 0) {
            if (i2 == 1) {
                eneVar = (ene) bVar.a;
                opd.throwOnFailure(obj);
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                opd.throwOnFailure(obj);
            }
            return u1h.a;
        }
        opd.throwOnFailure(obj);
        ooe ooeVar = this.a;
        bVar.a = this;
        bVar.d = 1;
        if (ooeVar.updateSettings(bVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        eneVar = this;
        ooe ooeVar2 = eneVar.b;
        bVar.a = null;
        bVar.d = 2;
        if (ooeVar2.updateSettings(bVar) == coroutine_suspended) {
            return coroutine_suspended;
        }
        return u1h.a;
    }
}
