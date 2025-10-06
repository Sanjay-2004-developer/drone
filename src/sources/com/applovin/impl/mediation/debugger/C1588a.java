package com.applovin.impl.mediation.debugger;

import com.applovin.impl.mediation.debugger.p083b.p085b.C1598a;
import com.applovin.impl.mediation.debugger.p083b.p085b.C1599b;
import com.applovin.impl.mediation.debugger.p087c.C1603a;
import com.applovin.impl.mediation.debugger.p087c.C1604b;
import com.applovin.impl.sdk.C1760n;
import com.applovin.impl.sdk.C1820x;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

/* renamed from: com.applovin.impl.mediation.debugger.a */
/* loaded from: classes.dex */
public class C1588a implements C1603a.a, C1604b.a {
    private final a anR;
    private C1598a anS;
    private String anT;
    private final C1760n sdk;

    /* renamed from: com.applovin.impl.mediation.debugger.a$a */
    public interface a {
        /* renamed from: a */
        void mo7755a(C1598a c1598a, String str);

        /* renamed from: b */
        void mo7756b(b bVar, String str);
    }

    /* renamed from: com.applovin.impl.mediation.debugger.a$b */
    public enum b {
        DEVELOPER_URI_NOT_FOUND,
        APPADSTXT_NOT_FOUND,
        MISSING_APPLOVIN_ENTRIES,
        MISSING_NON_APPLOVIN_ENTRIES
    }

    public C1588a(C1760n c1760n, a aVar) {
        this.sdk = c1760n;
        this.anR = aVar;
    }

    /* renamed from: uA */
    public void m7754uA() {
        C1598a c1598a = this.anS;
        if (c1598a != null) {
            this.anR.mo7755a(c1598a, this.anT);
        } else {
            this.sdk.m9106BO().m8932b(new C1604b(this.sdk, this));
        }
    }

    @Override // com.applovin.impl.mediation.debugger.p087c.C1604b.a
    /* renamed from: bG */
    public void mo7752bG(String str) {
        this.sdk.m9106BO().m8932b(new C1603a(this.sdk, str, this));
    }

    @Override // com.applovin.impl.mediation.debugger.p087c.C1604b.a
    /* renamed from: a */
    public void mo7750a(b bVar) {
        this.anR.mo7756b(bVar, null);
    }

    @Override // com.applovin.impl.mediation.debugger.p087c.C1603a.a
    /* renamed from: t */
    public void mo7753t(String str, String str2) {
        HashMap hashMap = new HashMap();
        ArrayList arrayList = new ArrayList();
        String[] split = str.split("\n");
        int length = split.length;
        int i2 = 1;
        int i3 = 0;
        while (i3 < length) {
            int i4 = i2 + 1;
            C1599b c1599b = new C1599b(split[i3], i2);
            if (c1599b.m7817vi()) {
                String m7812vd = c1599b.m7812vd();
                List arrayList2 = hashMap.containsKey(m7812vd) ? (List) hashMap.get(m7812vd) : new ArrayList();
                if (arrayList2 != null) {
                    arrayList2.add(c1599b);
                    hashMap.put(m7812vd, arrayList2);
                }
            } else {
                arrayList.add(c1599b);
            }
            i3++;
            i2 = i4;
        }
        this.anS = new C1598a(hashMap, arrayList);
        this.anT = str2;
        this.sdk.m9105BN();
        if (C1820x.m10022Fn()) {
            this.sdk.m9105BN().m10033f("AppAdsTxtService", "app-ads.txt fetched: " + this.anS);
        }
        this.anR.mo7755a(this.anS, str2);
    }

    @Override // com.applovin.impl.mediation.debugger.p087c.C1603a.a
    /* renamed from: a */
    public void mo7751a(b bVar, String str) {
        this.anR.mo7756b(bVar, str);
    }
}
