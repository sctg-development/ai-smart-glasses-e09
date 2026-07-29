package defpackage;

import java.util.Locale;

/* JADX INFO: loaded from: classes5.dex */
public class lob {
    public static final int g = 1;
    public static final int h = 10000;
    public static final String i = "OnlineStateTracker";
    public int b;
    public ba0.b c;
    public final ba0 e;
    public final a f;
    public job a = job.UNKNOWN;
    public boolean d = true;

    public interface a {
        void handleOnlineStateChange(job jobVar);
    }

    public lob(ba0 ba0Var, a aVar) {
        this.e = ba0Var;
        this.f = aVar;
    }

    private void clearOnlineStateTimer() {
        ba0.b bVar = this.c;
        if (bVar != null) {
            bVar.cancel();
            this.c = null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleWatchStreamStart$0() {
        this.c = null;
        n80.hardAssert(this.a == job.UNKNOWN, "Timer should be canceled if we transitioned to a different state.", new Object[0]);
        logClientOfflineWarningIfNecessary(String.format(Locale.ENGLISH, "Backend didn't respond within %d seconds\n", 10));
        setAndBroadcastState(job.OFFLINE);
    }

    private void logClientOfflineWarningIfNecessary(String str) {
        String str2 = String.format("Could not reach Cloud Firestore backend. %s\nThis typically indicates that your device does not have a healthy Internet connection at the moment. The client will operate in offline mode until it is able to successfully connect to the backend.", str);
        if (!this.d) {
            x59.debug(i, "%s", str2);
        } else {
            x59.warn(i, "%s", str2);
            this.d = false;
        }
    }

    private void setAndBroadcastState(job jobVar) {
        if (jobVar != this.a) {
            this.a = jobVar;
            this.f.handleOnlineStateChange(jobVar);
        }
    }

    public job b() {
        return this.a;
    }

    public void c(fhf fhfVar) {
        if (this.a == job.ONLINE) {
            setAndBroadcastState(job.UNKNOWN);
            n80.hardAssert(this.b == 0, "watchStreamFailures must be 0", new Object[0]);
            n80.hardAssert(this.c == null, "onlineStateTimer must be null", new Object[0]);
            return;
        }
        int i2 = this.b + 1;
        this.b = i2;
        if (i2 >= 1) {
            clearOnlineStateTimer();
            logClientOfflineWarningIfNecessary(String.format(Locale.ENGLISH, "Connection failed %d times. Most recent error: %s", 1, fhfVar));
            setAndBroadcastState(job.OFFLINE);
        }
    }

    public void d() {
        if (this.b == 0) {
            setAndBroadcastState(job.UNKNOWN);
            n80.hardAssert(this.c == null, "onlineStateTimer shouldn't be started yet", new Object[0]);
            this.c = this.e.enqueueAfterDelay(ba0.d.ONLINE_STATE_TIMEOUT, 10000L, new Runnable() { // from class: kob
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.lambda$handleWatchStreamStart$0();
                }
            });
        }
    }

    public void e(job jobVar) {
        clearOnlineStateTimer();
        this.b = 0;
        if (jobVar == job.ONLINE) {
            this.d = false;
        }
        setAndBroadcastState(jobVar);
    }
}
