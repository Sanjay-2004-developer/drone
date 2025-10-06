package com.applovin.impl.sdk.network;

import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.p105e.AbstractC1748w;
import com.applovin.impl.sdk.p105e.AbstractRunnableC1729d;
import org.json.JSONObject;

/* renamed from: com.applovin.impl.sdk.network.a */
/* loaded from: classes.dex */
public class C1775a extends AbstractRunnableC1729d {
    private final C1777c<JSONObject> aHl;
    private final String aoM;

    public C1775a(String str, C1777c<JSONObject> c1777c, C1760n c1760n) {
        super("CommunicatorRequestTask", c1760n, str);
        this.aoM = str;
        this.aHl = c1777c;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.sdk.m9106BO().m8932b(new AbstractC1748w<JSONObject>(this.aHl, this.sdk, m8831Kh()) { // from class: com.applovin.impl.sdk.network.a.1
            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7545d(JSONObject jSONObject, int i2) {
                this.sdk.m9145Ch().m9022a(C1775a.this.aoM, C1775a.this.aHl.m9248zL(), i2, jSONObject, null, true);
            }

            @Override // com.applovin.impl.sdk.p105e.AbstractC1748w, com.applovin.impl.sdk.network.C1776b.d
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public void mo7542a(int i2, String str, JSONObject jSONObject) {
                this.sdk.m9145Ch().m9022a(C1775a.this.aoM, C1775a.this.aHl.m9248zL(), i2, jSONObject, str, false);
            }
        });
    }
}
