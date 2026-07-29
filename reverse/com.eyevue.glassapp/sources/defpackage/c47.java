package defpackage;

import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import okhttp3.Dns;

/* JADX INFO: loaded from: classes5.dex */
public class c47 implements Dns {
    public static final int b = 300;
    public Dns a = Dns.SYSTEM;

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$lookup$0(List list, String str, CountDownLatch countDownLatch) {
        try {
            list.addAll(this.a.lookup(str));
        } catch (UnknownHostException unused) {
        } finally {
            countDownLatch.countDown();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$lookup$1(List list, String str, CountDownLatch countDownLatch) {
        try {
            list.addAll(this.a.lookup(str));
        } catch (UnknownHostException unused) {
        } finally {
            countDownLatch.countDown();
        }
    }

    @Override // okhttp3.Dns
    public List<InetAddress> lookup(final String str) throws UnknownHostException {
        final ArrayList arrayList = new ArrayList();
        final ArrayList arrayList2 = new ArrayList();
        final CountDownLatch countDownLatch = new CountDownLatch(2);
        new Thread(new Runnable() { // from class: a47
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$lookup$0(arrayList, str, countDownLatch);
            }
        }).start();
        new Thread(new Runnable() { // from class: b47
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$lookup$1(arrayList2, str, countDownLatch);
            }
        }).start();
        try {
            countDownLatch.await(300L, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
        if (!arrayList2.isEmpty()) {
            return arrayList2;
        }
        if (arrayList.isEmpty()) {
            throw new UnknownHostException(str);
        }
        return arrayList;
    }
}
