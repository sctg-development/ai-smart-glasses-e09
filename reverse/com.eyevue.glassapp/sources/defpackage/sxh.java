package defpackage;

import androidx.lifecycle.q;
import androidx.work.b;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
@ge3
@nrf({"UnknownNullness"})
public interface sxh {
    @e3d("DELETE FROM workspec WHERE id=:id")
    void delete(String id);

    @e3d("SELECT * FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT :maxLimit")
    List<rxh> getAllEligibleWorkSpecsForScheduling(int maxLimit);

    @e3d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5)")
    List<String> getAllUnfinishedWork();

    @e3d("SELECT id FROM workspec")
    List<String> getAllWorkSpecIds();

    @e3d("SELECT id FROM workspec")
    @nmg
    q<List<String>> getAllWorkSpecIdsLiveData();

    @e3d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(:schedulerLimit-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))")
    List<rxh> getEligibleWorkForScheduling(int schedulerLimit);

    @e3d("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=:id)")
    List<b> getInputsFromPrerequisites(String id);

    @e3d("SELECT * FROM workspec WHERE period_start_time >= :startingAt AND state IN (2, 3, 5) ORDER BY period_start_time DESC")
    List<rxh> getRecentlyCompletedWork(long startingAt);

    @e3d("SELECT * FROM workspec WHERE state=1")
    List<rxh> getRunningWork();

    @e3d("SELECT schedule_requested_at FROM workspec WHERE id=:id")
    q<Long> getScheduleRequestedAtLiveData(@kya String id);

    @e3d("SELECT * FROM workspec WHERE state=0 AND schedule_requested_at<>-1")
    List<rxh> getScheduledWork();

    @e3d("SELECT state FROM workspec WHERE id=:id")
    wwh.a getState(String id);

    @e3d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    List<String> getUnfinishedWorkWithName(@kya String name);

    @e3d("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    List<String> getUnfinishedWorkWithTag(@kya String tag);

    @e3d("SELECT * FROM workspec WHERE id=:id")
    rxh getWorkSpec(String id);

    @e3d("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    List<rxh.b> getWorkSpecIdAndStatesForName(String name);

    @e3d("SELECT * FROM workspec WHERE id IN (:ids)")
    rxh[] getWorkSpecs(List<String> ids);

    @e3d("SELECT id, state, output, run_attempt_count FROM workspec WHERE id=:id")
    @nmg
    rxh.c getWorkStatusPojoForId(String id);

    @e3d("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (:ids)")
    @nmg
    List<rxh.c> getWorkStatusPojoForIds(List<String> ids);

    @e3d("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    @nmg
    List<rxh.c> getWorkStatusPojoForName(String name);

    @e3d("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    @nmg
    List<rxh.c> getWorkStatusPojoForTag(String tag);

    @e3d("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (:ids)")
    @nmg
    q<List<rxh.c>> getWorkStatusPojoLiveDataForIds(List<String> ids);

    @e3d("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=:name)")
    @nmg
    q<List<rxh.c>> getWorkStatusPojoLiveDataForName(String name);

    @e3d("SELECT id, state, output, run_attempt_count FROM workspec WHERE id IN (SELECT work_spec_id FROM worktag WHERE tag=:tag)")
    @nmg
    q<List<rxh.c>> getWorkStatusPojoLiveDataForTag(String tag);

    @e3d("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1")
    boolean hasUnfinishedWork();

    @e3d("UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=:id")
    int incrementWorkSpecRunAttemptCount(String id);

    @wr7(onConflict = 5)
    void insertWorkSpec(rxh workSpec);

    @e3d("UPDATE workspec SET schedule_requested_at=:startTime WHERE id=:id")
    int markWorkSpecScheduled(@kya String id, long startTime);

    @e3d("DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))")
    void pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();

    @e3d("UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)")
    int resetScheduledState();

    @e3d("UPDATE workspec SET run_attempt_count=0 WHERE id=:id")
    int resetWorkSpecRunAttemptCount(String id);

    @e3d("UPDATE workspec SET output=:output WHERE id=:id")
    void setOutput(String id, b output);

    @e3d("UPDATE workspec SET period_start_time=:periodStartTime WHERE id=:id")
    void setPeriodStartTime(String id, long periodStartTime);

    @e3d("UPDATE workspec SET state=:state WHERE id IN (:ids)")
    int setState(wwh.a state, String... ids);
}
