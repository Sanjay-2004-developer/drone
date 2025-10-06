package com.applovin.exoplayer2.e.f;

import com.applovin.exoplayer2.e.v;
import com.mbridge.msdk.playercommon.exoplayer2.C;

/* loaded from: classes.dex */
interface e extends v {
    long aq(long j2);

    long iF();

    public static class a extends v.b implements e {
        @Override // com.applovin.exoplayer2.e.f.e
        public long aq(long j2) {
            return 0L;
        }

        @Override // com.applovin.exoplayer2.e.f.e
        public long iF() {
            return -1L;
        }

        public a() {
            super(C.TIME_UNSET);
        }
    }
}
