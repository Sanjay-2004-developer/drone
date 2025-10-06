package com.applovin.exoplayer2.p039f;

import android.media.MediaCodec;
import com.applovin.exoplayer2.p024c.C0944f;

/* renamed from: com.applovin.exoplayer2.f.h */
/* loaded from: classes.dex */
public class C1205h extends C0944f {

    /* renamed from: Hk */
    public final C1206i f3831Hk;

    /* renamed from: Hq */
    public final String f3832Hq;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1205h(java.lang.Throwable r4, com.applovin.exoplayer2.p039f.C1206i r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Decoder failed: "
            r0.<init>(r1)
            r1 = 0
            if (r5 != 0) goto Lc
            r2 = r1
            goto Le
        Lc:
            java.lang.String r2 = r5.name
        Le:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            r3.<init>(r0, r4)
            r3.f3831Hk = r5
            int r5 = com.applovin.exoplayer2.p063l.C1392ai.acV
            r0 = 21
            if (r5 < r0) goto L24
            java.lang.String r1 = m4610g(r4)
        L24:
            r3.f3832Hq = r1
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.exoplayer2.p039f.C1205h.<init>(java.lang.Throwable, com.applovin.exoplayer2.f.i):void");
    }

    /* renamed from: g */
    private static String m4610g(Throwable th) {
        if (th instanceof MediaCodec.CodecException) {
            return ((MediaCodec.CodecException) th).getDiagnosticInfo();
        }
        return null;
    }
}
