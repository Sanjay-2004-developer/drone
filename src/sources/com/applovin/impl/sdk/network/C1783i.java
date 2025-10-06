package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.network.C1777c;
import com.applovin.impl.sdk.p103c.C1709b;
import com.applovin.impl.sdk.utils.C1807p;
import java.util.Map;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.i */
/* loaded from: classes.dex */
public class C1783i<T> extends C1777c {
    private String aIv;
    private boolean aIx;

    protected C1783i(a aVar) {
        super(aVar);
        this.aIv = aVar.aIv;
        this.aIx = aVar.aIx;
    }

    /* renamed from: IG */
    public boolean m9381IG() {
        return this.aIv != null;
    }

    /* renamed from: Iy */
    public String m9383Iy() {
        return this.aIv;
    }

    /* renamed from: Ix */
    public boolean m9382Ix() {
        return this.aIx;
    }

    /* renamed from: E */
    public static a m9380E(C1760n c1760n) {
        return new a(c1760n);
    }

    /* renamed from: com.applovin.impl.sdk.network.i$a */
    public static class a<T> extends C1777c.a<T> {
        private String aIv;
        private boolean aIx;

        public a(C1760n c1760n) {
            super(c1760n);
            this.aHH = ((Integer) c1760n.m9165a(C1709b.aND)).intValue();
            this.aHI = ((Integer) c1760n.m9165a(C1709b.aNC)).intValue();
            this.aHJ = ((Integer) c1760n.m9165a(C1709b.aNK)).intValue();
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: df, reason: merged with bridge method [inline-methods] */
        public a mo9259cW(String str) {
            this.aHr = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: dg, reason: merged with bridge method [inline-methods] */
        public a mo9261cY(String str) {
            this.aHF = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: dh, reason: merged with bridge method [inline-methods] */
        public a mo9260cX(String str) {
            this.aHC = str;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public a mo9250K(JSONObject jSONObject) {
            this.aHE = jSONObject;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: q, reason: merged with bridge method [inline-methods] */
        public a mo9265k(Map<String, String> map) {
            this.aHD = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public a mo9266l(Map<String, String> map) {
            this.awy = map;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: ae, reason: merged with bridge method [inline-methods] */
        public a mo9258ad(T t) {
            this.aHt = t;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: gK, reason: merged with bridge method [inline-methods] */
        public a mo9262gE(int i2) {
            this.aHH = i2;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: gL, reason: merged with bridge method [inline-methods] */
        public a mo9263gF(int i2) {
            this.aHI = i2;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: gM, reason: merged with bridge method [inline-methods] */
        public a mo9264gG(int i2) {
            this.aHJ = i2;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public a mo9251a(C1807p.a aVar) {
            this.aHO = aVar;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: aZ, reason: merged with bridge method [inline-methods] */
        public a mo9255aS(boolean z) {
            this.aHN = z;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: ba, reason: merged with bridge method [inline-methods] */
        public a mo9257aU(boolean z) {
            this.aHQ = z;
            return this;
        }

        /* renamed from: di */
        public a m9396di(String str) {
            this.aIv = str;
            return this;
        }

        /* renamed from: bb */
        public a m9391bb(boolean z) {
            this.aIx = z;
            return this;
        }

        @Override // com.applovin.impl.sdk.network.C1777c.a
        /* renamed from: IH, reason: merged with bridge method [inline-methods] */
        public C1783i<T> mo9249Ig() {
            return new C1783i<>(this);
        }
    }
}
