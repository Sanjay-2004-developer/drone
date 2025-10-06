package com.applovin.exoplayer2.p028e.p032d;

import com.applovin.exoplayer2.p040g.p046f.C1242b;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.List;

/* renamed from: com.applovin.exoplayer2.e.d.b */
/* loaded from: classes.dex */
final class C1099b {

    /* renamed from: wy */
    public final long f2851wy;

    /* renamed from: wz */
    public final List<a> f2852wz;

    /* renamed from: com.applovin.exoplayer2.e.d.b$a */
    public static final class a {

        /* renamed from: wA */
        public final String f2853wA;

        /* renamed from: wB */
        public final String f2854wB;

        /* renamed from: wC */
        public final long f2855wC;

        /* renamed from: wD */
        public final long f2856wD;

        public a(String str, String str2, long j2, long j3) {
            this.f2853wA = str;
            this.f2854wB = str2;
            this.f2855wC = j2;
            this.f2856wD = j3;
        }
    }

    public C1099b(long j2, List<a> list) {
        this.f2851wy = j2;
        this.f2852wz = list;
    }

    /* renamed from: ao */
    public C1242b m3924ao(long j2) {
        long j3;
        if (this.f2852wz.size() < 2) {
            return null;
        }
        long j4 = j2;
        long j5 = -1;
        long j6 = -1;
        long j7 = -1;
        long j8 = -1;
        boolean z = false;
        for (int size = this.f2852wz.size() - 1; size >= 0; size--) {
            a aVar = this.f2852wz.get(size);
            boolean equals = MimeTypes.VIDEO_MP4.equals(aVar.f2853wA) | z;
            if (size == 0) {
                j4 -= aVar.f2856wD;
                j3 = 0;
            } else {
                j3 = j4 - aVar.f2855wC;
            }
            long j9 = j4;
            j4 = j3;
            if (!equals || j4 == j9) {
                z = equals;
            } else {
                j8 = j9 - j4;
                j7 = j4;
                z = false;
            }
            if (size == 0) {
                j5 = j4;
                j6 = j9;
            }
        }
        if (j7 == -1 || j8 == -1 || j5 == -1 || j6 == -1) {
            return null;
        }
        return new C1242b(j5, j6, this.f2851wy, j7, j8);
    }
}
