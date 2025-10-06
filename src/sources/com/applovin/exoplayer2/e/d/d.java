package com.applovin.exoplayer2.e.d;

import com.applovin.exoplayer2.e.j;
import com.applovin.exoplayer2.e.v;
import com.applovin.exoplayer2.e.w;
import com.applovin.exoplayer2.e.x;

/* loaded from: classes.dex */
public final class d implements j {
    private final j vG;
    private final long wE;

    public d(long j2, j jVar) {
        this.wE = j2;
        this.vG = jVar;
    }

    @Override // com.applovin.exoplayer2.e.j
    public x y(int i2, int i3) {
        return this.vG.y(i2, i3);
    }

    @Override // com.applovin.exoplayer2.e.j
    public void ig() {
        this.vG.ig();
    }

    @Override // com.applovin.exoplayer2.e.j
    public void a(final v vVar) {
        this.vG.a(new v() { // from class: com.applovin.exoplayer2.e.d.d.1
            @Override // com.applovin.exoplayer2.e.v
            public boolean hU() {
                return vVar.hU();
            }

            @Override // com.applovin.exoplayer2.e.v
            public long dd() {
                return vVar.dd();
            }

            @Override // com.applovin.exoplayer2.e.v
            public v.a ai(long j2) {
                v.a ai = vVar.ai(j2);
                return new v.a(new w(ai.uQ.rJ, ai.uQ.uc + d.this.wE), new w(ai.uR.rJ, ai.uR.uc + d.this.wE));
            }
        });
    }
}
