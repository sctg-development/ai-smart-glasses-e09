package defpackage;

import androidx.work.b;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes3.dex */
public final class wwh {

    @kya
    public UUID a;

    @kya
    public a b;

    @kya
    public b c;

    @kya
    public Set<String> d;

    @kya
    public b e;
    public int f;

    public enum a {
        ENQUEUED,
        RUNNING,
        SUCCEEDED,
        FAILED,
        BLOCKED,
        CANCELLED;

        public boolean isFinished() {
            return this == SUCCEEDED || this == FAILED || this == CANCELLED;
        }
    }

    @fpd({fpd.a.LIBRARY_GROUP})
    public wwh(@kya UUID id, @kya a state, @kya b outputData, @kya List<String> tags, @kya b progress, int runAttemptCount) {
        this.a = id;
        this.b = state;
        this.c = outputData;
        this.d = new HashSet(tags);
        this.e = progress;
        this.f = runAttemptCount;
    }

    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o == null || wwh.class != o.getClass()) {
            return false;
        }
        wwh wwhVar = (wwh) o;
        if (this.f == wwhVar.f && this.a.equals(wwhVar.a) && this.b == wwhVar.b && this.c.equals(wwhVar.c) && this.d.equals(wwhVar.d)) {
            return this.e.equals(wwhVar.e);
        }
        return false;
    }

    @kya
    public UUID getId() {
        return this.a;
    }

    @kya
    public b getOutputData() {
        return this.c;
    }

    @kya
    public b getProgress() {
        return this.e;
    }

    @nu7(from = 0)
    public int getRunAttemptCount() {
        return this.f;
    }

    @kya
    public a getState() {
        return this.b;
    }

    @kya
    public Set<String> getTags() {
        return this.d;
    }

    public int hashCode() {
        return (((((((((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.e.hashCode()) * 31) + this.f;
    }

    public String toString() {
        return "WorkInfo{mId='" + this.a + "', mState=" + this.b + ", mOutputData=" + this.c + ", mTags=" + this.d + ", mProgress=" + this.e + '}';
    }
}
