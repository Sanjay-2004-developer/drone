package com.applovin.exoplayer2.k;

import com.applovin.exoplayer2.ai;
import com.applovin.exoplayer2.k.t;
import com.applovin.exoplayer2.k.v;
import com.applovin.exoplayer2.k.w;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.FileNotFoundException;
import java.io.IOException;

/* loaded from: classes.dex */
public class r implements v {
    private final int aaH;

    @Override // com.applovin.exoplayer2.k.v
    public /* synthetic */ void bm(long j2) {
        v.CC.$default$bm(this, j2);
    }

    public r() {
        this(-1);
    }

    public r(int i2) {
        this.aaH = i2;
    }

    @Override // com.applovin.exoplayer2.k.v
    public long a(v.a aVar) {
        IOException iOException = aVar.aaU;
        return ((iOException instanceof ai) || (iOException instanceof FileNotFoundException) || (iOException instanceof t.a) || (iOException instanceof w.g) || j.a(iOException)) ? C.TIME_UNSET : Math.min((aVar.sE - 1) * 1000, 5000);
    }

    @Override // com.applovin.exoplayer2.k.v
    public int fl(int i2) {
        int i3 = this.aaH;
        return i3 == -1 ? i2 == 7 ? 6 : 3 : i3;
    }
}
