package defpackage;

import com.iflytek.aikit.core.a;

/* JADX INFO: loaded from: classes5.dex */
public interface dj {
    int end(mk mkVar);

    int engineInit(String str);

    int engineInit(String str, a aVar);

    int engineUnInit(String str);

    int loadData(String str, a aVar);

    int loadData(String str, a aVar, Object obj);

    int oneShot(String str, a aVar, a aVar2, Object obj);

    int oneShot(String str, a aVar, Object obj);

    int oneShotAsync(String str, a aVar);

    xk oneShotSync(String str, a aVar, Object obj);

    int preProcess(String str, a aVar);

    int read(String str, mk mkVar);

    xk readSync(String str, mk mkVar);

    mk record(String str, mk mkVar, i5c.d dVar, String str2, Object obj);

    int specifyDataSet(String str, String str2, int[] iArr);

    mk start(String str, a aVar, Object obj);

    mk start(String str, Object obj);

    int unLoadData(String str, String str2, int i);

    int write(a aVar, mk mkVar);
}
