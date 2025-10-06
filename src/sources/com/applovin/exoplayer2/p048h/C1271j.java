package com.applovin.exoplayer2.p048h;

import android.net.Uri;
import com.applovin.exoplayer2.p062k.C1367l;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

/* renamed from: com.applovin.exoplayer2.h.j */
/* loaded from: classes.dex */
public final class C1271j {

    /* renamed from: Lp */
    private static final AtomicLong f4167Lp = new AtomicLong();

    /* renamed from: Lq */
    public final long f4168Lq;

    /* renamed from: Lr */
    public final long f4169Lr;

    /* renamed from: Ls */
    public final long f4170Ls;

    /* renamed from: ef */
    public final Uri f4171ef;

    /* renamed from: tw */
    public final C1367l f4172tw;

    /* renamed from: ty */
    public final Map<String, List<String>> f4173ty;

    /* renamed from: tz */
    public final long f4174tz;

    /* renamed from: kV */
    public static long m4978kV() {
        return f4167Lp.getAndIncrement();
    }

    public C1271j(long j2, C1367l c1367l, long j3) {
        this(j2, c1367l, c1367l.f4998ef, Collections.emptyMap(), j3, 0L, 0L);
    }

    public C1271j(long j2, C1367l c1367l, Uri uri, Map<String, List<String>> map, long j3, long j4, long j5) {
        this.f4168Lq = j2;
        this.f4172tw = c1367l;
        this.f4171ef = uri;
        this.f4173ty = map;
        this.f4169Lr = j3;
        this.f4170Ls = j4;
        this.f4174tz = j5;
    }
}
