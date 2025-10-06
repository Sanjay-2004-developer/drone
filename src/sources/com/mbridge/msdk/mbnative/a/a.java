package com.mbridge.msdk.mbnative.a;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.out.Campaign;
import java.util.ArrayList;
import java.util.List;

/* compiled from: APICache.java */
/* loaded from: classes3.dex */
public final class a extends b<String, List<Campaign>> {

    /* renamed from: a, reason: collision with root package name */
    private f f14692a = f.a(h.a(com.mbridge.msdk.foundation.controller.b.d().g()));

    /* renamed from: b, reason: collision with root package name */
    private int f14693b;

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ List<Campaign> a(String str, int i2) {
        String str2 = str;
        List<CampaignEx> a2 = this.f14692a.a(str2, i2, 2, this.f14693b);
        if (a2 == null) {
            return null;
        }
        if (a(a2, 2)) {
            this.f14692a.a(str2, 2, this.f14693b);
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(a2);
        return arrayList;
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ void a(String str, List<Campaign> list) {
        String str2 = str;
        List<Campaign> list2 = list;
        if (TextUtils.isEmpty(str2) || list2 == null || list2.size() <= 0) {
            return;
        }
        this.f14692a.a(str2, 1, this.f14693b, false);
        this.f14692a.a(str2, 2, this.f14693b, false);
        for (int i2 = 0; i2 < list2.size(); i2++) {
            CampaignEx campaignEx = (CampaignEx) list2.get(i2);
            campaignEx.setCacheLevel(1);
            this.f14692a.a(campaignEx, str2, 1);
        }
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ void a(String str, List<Campaign> list, String str2) {
        final String str3 = str;
        final List<Campaign> list2 = list;
        boolean z = !TextUtils.isEmpty(str2);
        if (TextUtils.isEmpty(str3) || list2 == null || list2.size() <= 0) {
            return;
        }
        this.f14692a.a(str3, 1, this.f14693b, z);
        this.f14692a.a(str3, 2, this.f14693b, z);
        com.mbridge.msdk.foundation.same.f.b.a().execute(new Runnable() { // from class: com.mbridge.msdk.mbnative.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                for (int i2 = 0; i2 < list2.size(); i2++) {
                    CampaignEx campaignEx = (CampaignEx) list2.get(i2);
                    campaignEx.setCacheLevel(1);
                    a.this.f14692a.a(campaignEx, str3, 1);
                }
            }
        });
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final /* synthetic */ List<Campaign> b(String str, int i2) {
        String str2 = str;
        List<CampaignEx> a2 = this.f14692a.a(str2, i2, 1, this.f14693b);
        if (a2 == null) {
            return null;
        }
        if (!a(a2, 1)) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(a2);
            return arrayList;
        }
        for (int i3 = 0; i3 < a2.size(); i3++) {
            CampaignEx campaignEx = a2.get(i3);
            campaignEx.setCacheLevel(2);
            this.f14692a.a(campaignEx, str2, 1);
        }
        return null;
    }

    public a(int i2) {
        this.f14693b = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0066 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private boolean a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r10, int r11) {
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
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.c.f.a()
            com.mbridge.msdk.foundation.controller.b r7 = com.mbridge.msdk.foundation.controller.b.d()
            java.lang.String r7 = r7.h()
            com.mbridge.msdk.c.e r11 = r11.b(r7)
            if (r11 != 0) goto L3c
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.c.f.a()
            com.mbridge.msdk.c.e r11 = r11.b()
        L3c:
            long r7 = r11.Q()
            goto L5f
        L41:
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.c.f.a()
            com.mbridge.msdk.foundation.controller.b r7 = com.mbridge.msdk.foundation.controller.b.d()
            java.lang.String r7 = r7.h()
            com.mbridge.msdk.c.e r11 = r11.b(r7)
            if (r11 != 0) goto L5b
            com.mbridge.msdk.c.f r11 = com.mbridge.msdk.c.f.a()
            com.mbridge.msdk.c.e r11 = r11.b()
        L5b:
            long r7 = r11.W()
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
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.mbnative.a.a.a(java.util.List, int):boolean");
    }

    @Override // com.mbridge.msdk.mbnative.a.b
    public final void a(String str, Campaign campaign, String str2) {
        boolean z = !TextUtils.isEmpty(str2);
        if (campaign == null || TextUtils.isEmpty(str)) {
            return;
        }
        try {
            CampaignEx campaignEx = (CampaignEx) campaign;
            if (this.f14692a.a(campaignEx.getId(), campaignEx.getTab(), str, campaignEx.getCacheLevel(), campaignEx.getType(), z)) {
                this.f14692a.a(campaignEx.getId(), str, campaignEx.getCacheLevel(), this.f14693b, z);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
