package defpackage;

/* JADX INFO: loaded from: classes7.dex */
public class p58 {
    public final rud a = new rud();

    public static bp2 a() {
        return new bp2();
    }

    public static void main(String... strArr) {
        System.exit(!new p58().b(new m9d(), strArr).wasSuccessful() ? 1 : 0);
    }

    public static mpd runClasses(Class<?>... clsArr) {
        return runClasses(a(), clsArr);
    }

    public void addListener(qud qudVar) {
        this.a.addListener(qudVar);
    }

    public mpd b(r58 r58Var, String... strArr) {
        r58Var.out().println("JUnit version " + xch.id());
        o58 o58Var = o58.parse(strArr);
        addListener(new o5g(r58Var));
        return run(o58Var.createRequest(a()));
    }

    public String getVersion() {
        return xch.id();
    }

    public void removeListener(qud qudVar) {
        this.a.removeListener(qudVar);
    }

    public mpd run(Class<?>... clsArr) {
        return run(a(), clsArr);
    }

    public static mpd runClasses(bp2 bp2Var, Class<?>... clsArr) {
        return new p58().run(bp2Var, clsArr);
    }

    public mpd run(bp2 bp2Var, Class<?>... clsArr) {
        return run(hld.classes(bp2Var, clsArr));
    }

    public mpd run(hld hldVar) {
        return run(hldVar.getRunner());
    }

    public mpd run(ozf ozfVar) {
        return run(new g58(ozfVar));
    }

    public mpd run(ivd ivdVar) {
        mpd mpdVar = new mpd();
        qud qudVarCreateListener = mpdVar.createListener();
        this.a.addFirstListener(qudVarCreateListener);
        try {
            this.a.fireTestRunStarted(ivdVar.getDescription());
            ivdVar.run(this.a);
            this.a.fireTestRunFinished(mpdVar);
            return mpdVar;
        } finally {
            removeListener(qudVarCreateListener);
        }
    }
}
