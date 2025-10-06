package com.mbridge.msdk.videocommon.a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.e;
import com.mbridge.msdk.foundation.controller.b;
import com.mbridge.msdk.foundation.db.f;
import com.mbridge.msdk.foundation.db.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.a.d;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: VideoCampaignCache.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static final String f16834a = "com.mbridge.msdk.videocommon.a.a";

    /* renamed from: b, reason: collision with root package name */
    private static a f16835b;

    /* renamed from: c, reason: collision with root package name */
    private f f16836c;

    private a() {
        try {
            Context g2 = b.d().g();
            if (g2 != null) {
                this.f16836c = f.a(h.a(g2));
            } else {
                aa.d(f16834a, "RewardCampaignCache get Context is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public static synchronized a a() {
        a aVar;
        synchronized (a.class) {
            if (f16835b == null) {
                f16835b = new a();
            }
            aVar = f16835b;
        }
        return aVar;
    }

    public final CopyOnWriteArrayList<CampaignEx> a(String str, int i2) {
        List<CampaignEx> a2;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (a2 = this.f16836c.a(str, 0, 0, i2)) == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : a2) {
                    if (campaignEx != null) {
                        copyOnWriteArrayList2.add(campaignEx);
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e2) {
                e = e2;
                copyOnWriteArrayList = copyOnWriteArrayList2;
                e.printStackTrace();
                return copyOnWriteArrayList;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final void a(String str, List<CampaignEx> list, String str2, int i2) {
        f fVar;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || TextUtils.isEmpty(str2) || (fVar = this.f16836c) == null) {
            return;
        }
        fVar.a(str, list, str2, i2);
    }

    public final void a(String str, List<CampaignEx> list) {
        f fVar;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (fVar = this.f16836c) == null) {
            return;
        }
        fVar.b(str, list);
    }

    public final void a(String str, List<CampaignEx> list, String str2) {
        f fVar;
        try {
            if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (fVar = this.f16836c) == null) {
                return;
            }
            fVar.a(str, list, str2);
        } catch (Exception e2) {
            aa.d(f16834a, e2.getMessage());
        }
    }

    public final void a(String str, String str2) {
        if (this.f16836c == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f16836c.f(str, str2);
    }

    public final List<CampaignEx> a(String str, int i2, boolean z) {
        return a(str, i2, z, "");
    }

    public final CopyOnWriteArrayList<CampaignEx> a(String str, int i2, boolean z, String str2) {
        List<CampaignEx> a2;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
            long f2 = b2 != null ? b2.f() : 0L;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z) {
                a2 = this.f16836c.a(str, 0, 0, i2, str2);
            } else {
                a2 = this.f16836c.a(str, 0, 0, i2, false);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (a2 == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : a2) {
                    if (campaignEx != null && (campaignEx.getReadyState() == 0 || campaignEx.getLoadTimeoutState() == 1)) {
                        long plct = campaignEx.getPlct() * 1000;
                        long timestamp = currentTimeMillis - campaignEx.getTimestamp();
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && f2 >= timestamp)) {
                            copyOnWriteArrayList2.add(campaignEx);
                        }
                    }
                }
                return copyOnWriteArrayList2;
            } catch (Exception e2) {
                e = e2;
                copyOnWriteArrayList = copyOnWriteArrayList2;
                e.printStackTrace();
                return copyOnWriteArrayList;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final List<CampaignEx> a(List<CampaignEx> list) {
        ArrayList arrayList = null;
        if (list == null) {
            return null;
        }
        try {
            com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
            long f2 = b2 != null ? b2.f() : 0L;
            long currentTimeMillis = System.currentTimeMillis();
            if (list == null || list.size() <= 0) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx campaignEx : list) {
                    if (campaignEx != null) {
                        long plct = campaignEx.getPlct() * 1000;
                        long timestamp = currentTimeMillis - campaignEx.getTimestamp();
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && f2 >= timestamp)) {
                            arrayList2.add(campaignEx);
                        }
                    }
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
                e.printStackTrace();
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final List<com.mbridge.msdk.foundation.entity.b> a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f16836c.d(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final int b(String str, int i2, boolean z, String str2) {
        List<CampaignEx> a2;
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            if (z) {
                a2 = this.f16836c.a(str, 0, 0, i2, str2);
            } else {
                a2 = this.f16836c.a(str, 0, 0, i2, false);
            }
            if (a2 == null) {
                return 0;
            }
            for (CampaignEx campaignEx : a2) {
                if (campaignEx != null && campaignEx.getReadyState() == 0) {
                    arrayList.add(campaignEx);
                }
            }
            return arrayList.size();
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public final List<CampaignEx> b(String str, int i2, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f16836c.a(str, 0, 0, i2, z);
        } catch (Exception e2) {
            aa.d(f16834a, e2.getLocalizedMessage());
            return null;
        }
    }

    public final List<CampaignEx> c(String str, int i2, boolean z, String str2) {
        long Q;
        List<CampaignEx> a2;
        ArrayList arrayList = null;
        try {
            e b2 = com.mbridge.msdk.c.f.a().b(b.d().h());
            if (b2 != null) {
                Q = b2.Q();
            } else {
                Q = com.mbridge.msdk.c.f.a().b().Q();
            }
            long j2 = Q * 1000;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z) {
                a2 = this.f16836c.a(str, 0, 0, i2, str2);
            } else {
                a2 = this.f16836c.a(str, 0, 0, i2, false);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (a2 == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx campaignEx : a2) {
                    if (campaignEx != null && campaignEx.getReadyState() == 0) {
                        long plctb = campaignEx.getPlctb() * 1000;
                        long timestamp = currentTimeMillis - campaignEx.getTimestamp();
                        if ((plctb <= 0 && j2 >= timestamp) || (plctb > 0 && plctb >= timestamp)) {
                            arrayList2.add(campaignEx);
                        }
                    }
                }
                return arrayList2;
            } catch (Exception e2) {
                e = e2;
                arrayList = arrayList2;
                e.printStackTrace();
                return arrayList;
            }
        } catch (Exception e3) {
            e = e3;
        }
    }

    public final void a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (campaignEx.isBidCampaign()) {
                    d.b(str, campaignEx.getRequestId());
                }
                this.f16836c.a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getId())) {
                    return;
                }
                this.f16836c.b(campaignEx.getId(), campaignEx.getRequestId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public final void b(String str) {
        ConcurrentHashMap<String, com.mbridge.msdk.foundation.entity.b> f2;
        try {
            if (TextUtils.isEmpty(str) || (f2 = this.f16836c.f(str)) == null || f2.size() <= 0) {
                return;
            }
            e b2 = com.mbridge.msdk.c.f.a().b(b.d().h());
            if (b2 == null) {
                b2 = com.mbridge.msdk.c.f.a().b();
            }
            long Q = b2 != null ? b2.Q() : 0L;
            long currentTimeMillis = System.currentTimeMillis();
            for (com.mbridge.msdk.foundation.entity.b bVar : f2.values()) {
                if (bVar != null) {
                    long d2 = bVar.d();
                    if (d2 <= 0) {
                        d2 = Q;
                    }
                    if (bVar.e() + (d2 * 1000) < currentTimeMillis && !TextUtils.isEmpty(bVar.b())) {
                        c(str, bVar.b());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void b(String str, String str2) {
        f fVar = this.f16836c;
        if (fVar != null) {
            fVar.e(str, str2);
        }
    }

    public final void b(String str, int i2) {
        int size;
        try {
            List<com.mbridge.msdk.foundation.entity.b> d2 = this.f16836c.d(str);
            if (d2 == null || d2.size() <= 0 || (size = d2.size() - i2) <= 0) {
                return;
            }
            for (int i3 = 0; i3 < size; i3++) {
                c(str, d2.get(i3).b());
                d.b(str, d2.get(i3).b());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final List<String> c(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            return this.f16836c.e(str);
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return arrayList;
            }
            e2.printStackTrace();
            return arrayList;
        }
    }

    public final synchronized void c(String str, String str2) {
        try {
            this.f16836c.c(str2, str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final void a(String str, String str2, List<CampaignEx> list) {
        try {
            if (TextUtils.isEmpty(str2) || list == null || list.size() <= 0) {
                return;
            }
            this.f16836c.a(list, str, str2, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public final synchronized void a(long j2, String str) {
        try {
            this.f16836c.a(j2, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            aa.d(f16834a, e2.getMessage());
        }
    }

    public final synchronized void c(String str, int i2) {
        int aA;
        try {
            e b2 = com.mbridge.msdk.c.f.a().b(b.d().h());
            if (b2 == null) {
                b2 = com.mbridge.msdk.c.f.a().b();
            }
            aA = b2.aA();
        } catch (Exception e2) {
            aa.d(f16834a, e2.getMessage());
        }
        if (aA == 0) {
            return;
        }
        boolean z = true;
        List<CampaignEx> b3 = this.f16836c.b(str, i2, aA == 2);
        if (b3 != null && b3.size() > 0) {
            for (CampaignEx campaignEx : b3) {
                String requestIdNotice = campaignEx.getRequestIdNotice();
                String id = campaignEx.getId();
                com.mbridge.msdk.videocommon.a.b(campaignEx.getCampaignUnitId() + "_" + id + "_" + requestIdNotice + "_" + campaignEx.getCMPTEntryUrl());
            }
        }
        f fVar = this.f16836c;
        if (aA != 2) {
            z = false;
        }
        fVar.a(str, i2, z);
    }
}
