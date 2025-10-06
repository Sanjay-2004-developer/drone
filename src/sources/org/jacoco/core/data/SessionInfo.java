package org.jacoco.core.data;

import com.ironsource.sdk.constants.C7198a;

/* loaded from: classes4.dex */
public class SessionInfo implements Comparable<SessionInfo> {
    private final long dump;

    /* renamed from: id */
    private final String f25113id;
    private final long start;

    public SessionInfo(String str, long j2, long j3) {
        if (str == null) {
            throw new IllegalArgumentException();
        }
        this.f25113id = str;
        this.start = j2;
        this.dump = j3;
    }

    public String getId() {
        return this.f25113id;
    }

    public long getStartTimeStamp() {
        return this.start;
    }

    public long getDumpTimeStamp() {
        return this.dump;
    }

    @Override // java.lang.Comparable
    public int compareTo(SessionInfo sessionInfo) {
        long j2 = this.dump;
        long j3 = sessionInfo.dump;
        if (j2 < j3) {
            return -1;
        }
        return j2 > j3 ? 1 : 0;
    }

    public String toString() {
        return "SessionInfo[" + this.f25113id + C7198a.i.f17669e;
    }
}
