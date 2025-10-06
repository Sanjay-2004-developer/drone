package com.applovin.exoplayer2.p048h;

import android.content.Context;
import android.util.SparseArray;
import com.applovin.exoplayer2.p028e.InterfaceC1182l;
import com.applovin.exoplayer2.p048h.C1282u;
import com.applovin.exoplayer2.p062k.C1370o;
import com.applovin.exoplayer2.p062k.InterfaceC1364i;
import com.mbridge.msdk.playercommon.exoplayer2.C7963C;

/* renamed from: com.applovin.exoplayer2.h.f */
/* loaded from: classes.dex */
public final class C1267f implements InterfaceC1279r {

    /* renamed from: Lc */
    private final InterfaceC1364i.a f4153Lc;

    /* renamed from: Ld */
    private final SparseArray<InterfaceC1279r> f4154Ld;

    /* renamed from: Le */
    private final int[] f4155Le;

    /* renamed from: Lf */
    private long f4156Lf;

    /* renamed from: Lg */
    private long f4157Lg;

    /* renamed from: Lh */
    private long f4158Lh;

    /* renamed from: Li */
    private float f4159Li;

    /* renamed from: Lj */
    private float f4160Lj;

    public C1267f(Context context, InterfaceC1182l interfaceC1182l) {
        this(new C1370o.a(context), interfaceC1182l);
    }

    public C1267f(InterfaceC1364i.a aVar, InterfaceC1182l interfaceC1182l) {
        this.f4153Lc = aVar;
        SparseArray<InterfaceC1279r> m4972a = m4972a(aVar, interfaceC1182l);
        this.f4154Ld = m4972a;
        this.f4155Le = new int[m4972a.size()];
        for (int i2 = 0; i2 < this.f4154Ld.size(); i2++) {
            this.f4155Le[i2] = this.f4154Ld.keyAt(i2);
        }
        this.f4156Lf = C7963C.TIME_UNSET;
        this.f4157Lg = C7963C.TIME_UNSET;
        this.f4158Lh = C7963C.TIME_UNSET;
        this.f4159Li = -3.4028235E38f;
        this.f4160Lj = -3.4028235E38f;
    }

    /* renamed from: a */
    private static SparseArray<InterfaceC1279r> m4972a(InterfaceC1364i.a aVar, InterfaceC1182l interfaceC1182l) {
        SparseArray<InterfaceC1279r> sparseArray = new SparseArray<>();
        try {
            sparseArray.put(0, (InterfaceC1279r) Class.forName("com.applovin.exoplayer2.source.dash.DashMediaSource$Factory").asSubclass(InterfaceC1279r.class).getConstructor(InterfaceC1364i.a.class).newInstance(aVar));
        } catch (Exception unused) {
        }
        try {
            sparseArray.put(1, (InterfaceC1279r) Class.forName("com.applovin.exoplayer2.source.smoothstreaming.SsMediaSource$Factory").asSubclass(InterfaceC1279r.class).getConstructor(InterfaceC1364i.a.class).newInstance(aVar));
        } catch (Exception unused2) {
        }
        try {
            sparseArray.put(2, (InterfaceC1279r) Class.forName("com.applovin.exoplayer2.source.hls.HlsMediaSource$Factory").asSubclass(InterfaceC1279r.class).getConstructor(InterfaceC1364i.a.class).newInstance(aVar));
        } catch (Exception unused3) {
        }
        try {
            sparseArray.put(3, (InterfaceC1279r) Class.forName("com.applovin.exoplayer2.source.rtsp.RtspMediaSource$Factory").asSubclass(InterfaceC1279r.class).getConstructor(new Class[0]).newInstance(new Object[0]));
        } catch (Exception unused4) {
        }
        sparseArray.put(4, new C1282u.a(aVar, interfaceC1182l));
        return sparseArray;
    }
}
