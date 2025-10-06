package com.applovin.impl.p067a.p068a.p069a;

import com.applovin.impl.mediation.p077b.AbstractC1561a;
import com.applovin.impl.sdk.p101ad.AbstractC1694e;

/* renamed from: com.applovin.impl.a.a.a.a */
/* loaded from: classes.dex */
public class C1474a {
    private final long aks;
    private final Object akt;
    private String aku;
    private String akv;

    public C1474a(Object obj, long j2) {
        this.akt = obj;
        this.aks = j2;
        if (obj instanceof AbstractC1694e) {
            AbstractC1694e abstractC1694e = (AbstractC1694e) obj;
            this.aku = abstractC1694e.getAdZone().getFormat() != null ? abstractC1694e.getAdZone().getFormat().getLabel() : null;
            this.akv = "AppLovin";
        } else if (obj instanceof AbstractC1561a) {
            AbstractC1561a abstractC1561a = (AbstractC1561a) obj;
            this.aku = abstractC1561a.getFormat().getLabel();
            this.akv = abstractC1561a.getNetworkName();
        }
    }

    /* renamed from: tG */
    public String m6740tG() {
        String str = this.aku;
        return str != null ? str : "Unknown";
    }

    public String getNetworkName() {
        String str = this.akv;
        return str != null ? str : "Unknown";
    }

    /* renamed from: tH */
    public Object m6741tH() {
        return this.akt;
    }

    /* renamed from: tI */
    public long m6742tI() {
        return this.aks;
    }
}
