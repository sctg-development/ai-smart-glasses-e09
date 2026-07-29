package defpackage;

import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes5.dex */
public interface ye4 {
    void connectEnd(@kya rf4 rf4Var, @nu7(from = 0) int i, int i2, @kya Map<String, List<String>> map);

    void connectStart(@kya rf4 rf4Var, @nu7(from = 0) int i, @kya Map<String, List<String>> map);

    void connectTrialEnd(@kya rf4 rf4Var, int i, @kya Map<String, List<String>> map);

    void connectTrialStart(@kya rf4 rf4Var, @kya Map<String, List<String>> map);

    void downloadFromBeginning(@kya rf4 rf4Var, @kya kb1 kb1Var, @kya spd spdVar);

    void downloadFromBreakpoint(@kya rf4 rf4Var, @kya kb1 kb1Var);

    void fetchEnd(@kya rf4 rf4Var, @nu7(from = 0) int i, @nu7(from = 0) long j);

    void fetchProgress(@kya rf4 rf4Var, @nu7(from = 0) int i, @nu7(from = 0) long j);

    void fetchStart(@kya rf4 rf4Var, @nu7(from = 0) int i, @nu7(from = 0) long j);

    void taskEnd(@kya rf4 rf4Var, @kya pt4 pt4Var, @l1b Exception exc);

    void taskStart(@kya rf4 rf4Var);
}
