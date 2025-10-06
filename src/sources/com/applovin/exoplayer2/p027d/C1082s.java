package com.applovin.exoplayer2.p027d;

import android.net.Uri;
import com.applovin.exoplayer2.p062k.C1367l;
import java.io.IOException;
import java.util.List;
import java.util.Map;

/* renamed from: com.applovin.exoplayer2.d.s */
/* loaded from: classes.dex */
public final class C1082s extends IOException {

    /* renamed from: tw */
    public final C1367l f2718tw;

    /* renamed from: tx */
    public final Uri f2719tx;

    /* renamed from: ty */
    public final Map<String, List<String>> f2720ty;

    /* renamed from: tz */
    public final long f2721tz;

    public C1082s(C1367l c1367l, Uri uri, Map<String, List<String>> map, long j2, Throwable th) {
        super(th);
        this.f2718tw = c1367l;
        this.f2719tx = uri;
        this.f2720ty = map;
        this.f2721tz = j2;
    }
}
