package com.applovin.exoplayer2.h;

import android.net.Uri;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* loaded from: classes.dex */
public final class j {
    private static final AtomicLong Lp = new AtomicLong();
    public final long Lq;
    public final long Lr;
    public final long Ls;
    public final Uri ef;
    public final com.applovin.exoplayer2.k.l tw;
    public final Map<String, List<String>> ty;
    public final long tz;

    public static long kV() {
        return Lp.getAndIncrement();
    }

    public j(long j2, com.applovin.exoplayer2.k.l lVar, long j3) {
        this(j2, lVar, lVar.ef, Collections.emptyMap(), j3, 0L, 0L);
    }

    public j(long j2, com.applovin.exoplayer2.k.l lVar, Uri uri, Map<String, List<String>> map, long j3, long j4, long j5) {
        this.Lq = j2;
        this.tw = lVar;
        this.ef = uri;
        this.ty = map;
        this.Lr = j3;
        this.Ls = j4;
        this.tz = j5;
    }
}
