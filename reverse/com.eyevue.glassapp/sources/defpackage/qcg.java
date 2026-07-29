package defpackage;

import java.util.Date;
import java.util.Timer;
import java.util.TimerTask;

/* JADX INFO: loaded from: classes7.dex */
@fb8(name = "TimersKt")
public final class qcg {

    public static final class a extends TimerTask {
        public final /* synthetic */ gm6<TimerTask, u1h> a;

        /* JADX WARN: Multi-variable type inference failed */
        public a(gm6<? super TimerTask, u1h> gm6Var) {
            this.a = gm6Var;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            this.a.invoke(this);
        }
    }

    public static /* synthetic */ Timer a(String str, boolean z, long j, long j2, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.scheduleAtFixedRate(new a(gm6Var), j, j2);
        return timer;
    }

    public static /* synthetic */ Timer b(String str, boolean z, Date date, long j, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        t08.checkNotNullParameter(date, "startAt");
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.scheduleAtFixedRate(new a(gm6Var), date, j);
        return timer;
    }

    public static /* synthetic */ Timer c(String str, boolean z, long j, long j2, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            j = 0;
        }
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.schedule(new a(gm6Var), j, j2);
        return timer;
    }

    public static /* synthetic */ Timer d(String str, boolean z, Date date, long j, gm6 gm6Var, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            z = false;
        }
        t08.checkNotNullParameter(date, "startAt");
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.schedule(new a(gm6Var), date, j);
        return timer;
    }

    @bq7
    private static final Timer fixedRateTimer(String str, boolean z, long j, long j2, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.scheduleAtFixedRate(new a(gm6Var), j, j2);
        return timer;
    }

    @bq7
    private static final TimerTask schedule(Timer timer, long j, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(timer, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        a aVar = new a(gm6Var);
        timer.schedule(aVar, j);
        return aVar;
    }

    @bq7
    private static final TimerTask scheduleAtFixedRate(Timer timer, long j, long j2, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(timer, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        a aVar = new a(gm6Var);
        timer.scheduleAtFixedRate(aVar, j, j2);
        return aVar;
    }

    @dza
    @o1d
    public static final Timer timer(@k1b String str, boolean z) {
        return str == null ? new Timer(z) : new Timer(str, z);
    }

    @bq7
    private static final TimerTask timerTask(gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "action");
        return new a(gm6Var);
    }

    @bq7
    private static final Timer timer(String str, boolean z, long j, long j2, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.schedule(new a(gm6Var), j, j2);
        return timer;
    }

    @bq7
    private static final Timer fixedRateTimer(String str, boolean z, Date date, long j, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(date, "startAt");
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.scheduleAtFixedRate(new a(gm6Var), date, j);
        return timer;
    }

    @bq7
    private static final TimerTask schedule(Timer timer, Date date, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(timer, "<this>");
        t08.checkNotNullParameter(date, androidx.appcompat.widget.a.s);
        t08.checkNotNullParameter(gm6Var, "action");
        a aVar = new a(gm6Var);
        timer.schedule(aVar, date);
        return aVar;
    }

    @bq7
    private static final TimerTask scheduleAtFixedRate(Timer timer, Date date, long j, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(timer, "<this>");
        t08.checkNotNullParameter(date, androidx.appcompat.widget.a.s);
        t08.checkNotNullParameter(gm6Var, "action");
        a aVar = new a(gm6Var);
        timer.scheduleAtFixedRate(aVar, date, j);
        return aVar;
    }

    @bq7
    private static final Timer timer(String str, boolean z, Date date, long j, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(date, "startAt");
        t08.checkNotNullParameter(gm6Var, "action");
        Timer timer = timer(str, z);
        timer.schedule(new a(gm6Var), date, j);
        return timer;
    }

    @bq7
    private static final TimerTask schedule(Timer timer, long j, long j2, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(timer, "<this>");
        t08.checkNotNullParameter(gm6Var, "action");
        a aVar = new a(gm6Var);
        timer.schedule(aVar, j, j2);
        return aVar;
    }

    @bq7
    private static final TimerTask schedule(Timer timer, Date date, long j, gm6<? super TimerTask, u1h> gm6Var) {
        t08.checkNotNullParameter(timer, "<this>");
        t08.checkNotNullParameter(date, androidx.appcompat.widget.a.s);
        t08.checkNotNullParameter(gm6Var, "action");
        a aVar = new a(gm6Var);
        timer.schedule(aVar, date, j);
        return aVar;
    }
}
