package com.mbridge.msdk.mbnative.p372a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.same.p344f.C7630b;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.List;

/* compiled from: APICache.java */
/* renamed from: com.mbridge.msdk.mbnative.a.a */
/* loaded from: classes3.dex */
public final class C7822a extends AbstractC7823b<String, List<Campaign>> {

    /* renamed from: a */
    private C7544f f21636a = C7544f.m25294a(C7546h.m25341a(C7535b.m25216d().m25238g()));

    /* renamed from: b */
    private int f21637b;

    @Override // com.mbridge.msdk.mbnative.p372a.AbstractC7823b
    /* renamed from: a */
    public final /* synthetic */ List<Campaign> mo26831a(String str, int i2) {
        String str2 = str;
        List<CampaignEx> m25299a = this.f21636a.m25299a(str2, i2, 2, this.f21637b);
        if (m25299a == null) {
            return null;
        }
        if (m26830a(m25299a, 2)) {
            this.f21636a.m25305a(str2, 2, this.f21637b);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(m25299a);
        return arrayList;
    }

    @Override // com.mbridge.msdk.mbnative.p372a.AbstractC7823b
    /* renamed from: a */
    public final /* synthetic */ void mo26832a(String str, List<Campaign> list) {
        String str2 = str;
        List<Campaign> list2 = list;
        if (TextUtils.isEmpty(str2) || list2 == null || list2.size() <= 0) {
            return;
        }
        this.f21636a.m25306a(str2, 1, this.f21637b, false);
        this.f21636a.m25306a(str2, 2, this.f21637b, false);
        for (int i2 = 0; i2 < list2.size(); i2++) {
            CampaignEx campaignEx = (CampaignEx) list2.get(i2);
            campaignEx.setCacheLevel(1);
            this.f21636a.m25298a(campaignEx, str2, 1);
        }
    }

    @Override // com.mbridge.msdk.mbnative.p372a.AbstractC7823b
    /* renamed from: a */
    public final /* synthetic */ void mo26833a(String str, List<Campaign> list, String str2) {
        final String str3 = str;
        final List<Campaign> list2 = list;
        boolean z = !TextUtils.isEmpty(str2);
        if (TextUtils.isEmpty(str3) || list2 == null || list2.size() <= 0) {
            return;
        }
        this.f21636a.m25306a(str3, 1, this.f21637b, z);
        this.f21636a.m25306a(str3, 2, this.f21637b, z);
        C7630b.m25751a().execute(new Runnable() { // from class: com.mbridge.msdk.mbnative.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    CampaignEx campaignEx = (CampaignEx) list2.get(i2);
                    campaignEx.setCacheLevel(1);
                    C7822a.this.f21636a.m25298a(campaignEx, str3, 1);
                }
            }
        });
    }

    @Override // com.mbridge.msdk.mbnative.p372a.AbstractC7823b
    /* renamed from: b */
    public final /* synthetic */ List<Campaign> mo26835b(String str, int i2) {
        String str2 = str;
        List<CampaignEx> m25299a = this.f21636a.m25299a(str2, i2, 1, this.f21637b);
        if (m25299a == null) {
            return null;
        }
        if (!m26830a(m25299a, 1)) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(m25299a);
            return arrayList;
        }
        for (int i3 = 0; i3 < m25299a.size(); i3++) {
            CampaignEx campaignEx = m25299a.get(i3);
            campaignEx.setCacheLevel(2);
            this.f21636a.m25298a(campaignEx, str2, 1);
        }
        return null;
    }

    public C7822a(int i2) {
        this.f21637b = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066 A[RETURN] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean m26830a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r10, int r11) {
        /*
            r9 = this;
            r0 = 0
            if (r10 == 0) goto L67
            int r1 = r10.size()
            if (r1 <= 0) goto L67
            long r1 = java.lang.System.currentTimeMillis()
            java.lang.Object r10 = r10.get(r0)
            com.mbridge.msdk.foundation.entity.CampaignEx r10 = (com.mbridge.msdk.foundation.entity.CampaignEx) r10
            long r3 = r10.getTimestamp()
            r5 = 1000(0x3e8, double:4.94E-321)
            r10 = 1
            if (r11 == r10) goto L41
            r7 = 2
            if (r11 == r7) goto L22
            r5 = 0
            goto L61
        L22:
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.p312c.C7354f.m24384a()
            com.mbridge.msdk.foundation.controller.b r7 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r7 = r7.m25239h()
            com.mbridge.msdk.c.e r11 = r11.m24393b(r7)
            if (r11 != 0) goto L3c
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.p312c.C7354f.m24384a()
            com.mbridge.msdk.c.e r11 = r11.m24392b()
        L3c:
            long r7 = r11.m24257Q()
            goto L5f
        L41:
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.p312c.C7354f.m24384a()
            com.mbridge.msdk.foundation.controller.b r7 = com.mbridge.msdk.foundation.controller.C7535b.m25216d()
            java.lang.String r7 = r7.m25239h()
            com.mbridge.msdk.c.e r11 = r11.m24393b(r7)
            if (r11 != 0) goto L5b
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.p312c.C7354f.m24384a()
            com.mbridge.msdk.c.e r11 = r11.m24392b()
        L5b:
            long r7 = r11.m24263W()
        L5f:
            long r5 = r5 * r7
        L61:
            long r1 = r1 - r3
            int r11 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r11 <= 0) goto L67
            return r10
        L67:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.p372a.C7822a.m26830a(java.util.List, int):boolean");
    }

    @Override // com.mbridge.msdk.mbnative.p372a.AbstractC7823b
    /* renamed from: a */
    public final void mo26834a(String str, Campaign campaign, String str2) {
        boolean z = !TextUtils.isEmpty(str2);
        if (campaign == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (this.f21636a.m25318a(campaignEx.getId(), campaignEx.getTab(), str, campaignEx.getCacheLevel(), campaignEx.getType(), z)) {
                this.f21636a.m25309a(campaignEx.getId(), str, campaignEx.getCacheLevel(), this.f21637b, z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
