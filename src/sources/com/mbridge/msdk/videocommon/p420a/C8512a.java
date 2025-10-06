package com.mbridge.msdk.videocommon.p420a;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.C7589b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.p337db.C7544f;
import com.mbridge.msdk.foundation.p337db.C7546h;
import com.mbridge.msdk.foundation.same.p339a.C7608d;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.videocommon.C8511a;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: VideoCampaignCache.java */
/* renamed from: com.mbridge.msdk.videocommon.a.a */
/* loaded from: classes4.dex */
public class C8512a {

    /* renamed from: a */
    private static final String f24340a = "com.mbridge.msdk.videocommon.a.a";

    /* renamed from: b */
    private static C8512a f24341b;

    /* renamed from: c */
    private C7544f f24342c;

    private C8512a() {
        try {
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g != null) {
                this.f24342c = C7544f.m25294a(C7546h.m25341a(m25238g));
            } else {
                C7712aa.m26198d(f24340a, "RewardCampaignCache get Context is null");
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static synchronized C8512a m28696a() {
        C8512a c8512a;
        synchronized (C8512a.class) {
            if (f24341b == null) {
                f24341b = new C8512a();
            }
            c8512a = f24341b;
        }
        return c8512a;
    }

    /* renamed from: a */
    public final CopyOnWriteArrayList<CampaignEx> m28700a(String str, int i2) {
        List<CampaignEx> m25299a;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            if (TextUtils.isEmpty(str) || (m25299a = this.f24342c.m25299a(str, 0, 0, i2)) == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : m25299a) {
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

    /* renamed from: a */
    public final void m28709a(String str, List<CampaignEx> list, String str2, int i2) {
        C7544f c7544f;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || TextUtils.isEmpty(str2) || (c7544f = this.f24342c) == null) {
            return;
        }
        c7544f.m25313a(str, list, str2, i2);
    }

    /* renamed from: a */
    public final void m28707a(String str, List<CampaignEx> list) {
        C7544f c7544f;
        if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (c7544f = this.f24342c) == null) {
            return;
        }
        c7544f.m25324b(str, list);
    }

    /* renamed from: a */
    public final void m28708a(String str, List<CampaignEx> list, String str2) {
        C7544f c7544f;
        try {
            if (TextUtils.isEmpty(str) || list == null || list.size() <= 0 || (c7544f = this.f24342c) == null) {
                return;
            }
            c7544f.m25312a(str, list, str2);
        } catch (Exception e2) {
            C7712aa.m26198d(f24340a, e2.getMessage());
        }
    }

    /* renamed from: a */
    public final void m28705a(String str, String str2) {
        if (this.f24342c == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f24342c.m25333f(str, str2);
    }

    /* renamed from: a */
    public final List<CampaignEx> m28698a(String str, int i2, boolean z) {
        return m28701a(str, i2, z, "");
    }

    /* renamed from: a */
    public final CopyOnWriteArrayList<CampaignEx> m28701a(String str, int i2, boolean z, String str2) {
        List<CampaignEx> m25301a;
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = null;
        try {
            C8519a m28768b = C8520b.m28756a().m28768b();
            long m28749f = m28768b != null ? m28768b.m28749f() : 0L;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z) {
                m25301a = this.f24342c.m25300a(str, 0, 0, i2, str2);
            } else {
                m25301a = this.f24342c.m25301a(str, 0, 0, i2, false);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (m25301a == null) {
                return null;
            }
            CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = new CopyOnWriteArrayList<>();
            try {
                for (CampaignEx campaignEx : m25301a) {
                    if (campaignEx != null && (campaignEx.getReadyState() == 0 || campaignEx.getLoadTimeoutState() == 1)) {
                        long plct = campaignEx.getPlct() * 1000;
                        long timestamp = currentTimeMillis - campaignEx.getTimestamp();
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && m28749f >= timestamp)) {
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

    /* renamed from: a */
    public final List<CampaignEx> m28699a(List<CampaignEx> list) {
        ArrayList arrayList = null;
        if (list == null) {
            return null;
        }
        try {
            C8519a m28768b = C8520b.m28756a().m28768b();
            long m28749f = m28768b != null ? m28768b.m28749f() : 0L;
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
                        if ((plct > 0 && plct >= timestamp) || (plct <= 0 && m28749f >= timestamp)) {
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

    /* renamed from: a */
    public final List<C7589b> m28697a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f24342c.m25328d(str);
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* renamed from: b */
    public final int m28710b(String str, int i2, boolean z, String str2) {
        List<CampaignEx> m25301a;
        try {
            if (TextUtils.isEmpty(str)) {
                return 0;
            }
            ArrayList arrayList = new ArrayList();
            if (z) {
                m25301a = this.f24342c.m25300a(str, 0, 0, i2, str2);
            } else {
                m25301a = this.f24342c.m25301a(str, 0, 0, i2, false);
            }
            if (m25301a == null) {
                return 0;
            }
            for (CampaignEx campaignEx : m25301a) {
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

    /* renamed from: b */
    public final List<CampaignEx> m28711b(String str, int i2, boolean z) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            return this.f24342c.m25301a(str, 0, 0, i2, z);
        } catch (Exception e2) {
            C7712aa.m26198d(f24340a, e2.getLocalizedMessage());
            return null;
        }
    }

    /* renamed from: c */
    public final List<CampaignEx> m28716c(String str, int i2, boolean z, String str2) {
        long m24257Q;
        List<CampaignEx> m25301a;
        ArrayList arrayList = null;
        try {
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b != null) {
                m24257Q = m24393b.m24257Q();
            } else {
                m24257Q = C7354f.m24384a().m24392b().m24257Q();
            }
            long j2 = m24257Q * 1000;
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            if (z) {
                m25301a = this.f24342c.m25300a(str, 0, 0, i2, str2);
            } else {
                m25301a = this.f24342c.m25301a(str, 0, 0, i2, false);
            }
            long currentTimeMillis = System.currentTimeMillis();
            if (m25301a == null) {
                return null;
            }
            ArrayList arrayList2 = new ArrayList();
            try {
                for (CampaignEx campaignEx : m25301a) {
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

    /* renamed from: a */
    public final void m28704a(CampaignEx campaignEx, String str) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                if (campaignEx.isBidCampaign()) {
                    C7608d.m25665b(str, campaignEx.getRequestId());
                }
                this.f24342c.m25310a(campaignEx.getId(), str, campaignEx.isBidCampaign(), campaignEx.getRequestId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public final void m28703a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                if (TextUtils.isEmpty(campaignEx.getId())) {
                    return;
                }
                this.f24342c.m25323b(campaignEx.getId(), campaignEx.getRequestId());
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: b */
    public final void m28712b(String str) {
        ConcurrentHashMap<String, C7589b> m25332f;
        try {
            if (TextUtils.isEmpty(str) || (m25332f = this.f24342c.m25332f(str)) == null || m25332f.size() <= 0) {
                return;
            }
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            long m24257Q = m24393b != null ? m24393b.m24257Q() : 0L;
            long currentTimeMillis = System.currentTimeMillis();
            for (C7589b c7589b : m25332f.values()) {
                if (c7589b != null) {
                    long m25429d = c7589b.m25429d();
                    if (m25429d <= 0) {
                        m25429d = m24257Q;
                    }
                    if (c7589b.m25430e() + (m25429d * 1000) < currentTimeMillis && !TextUtils.isEmpty(c7589b.m25421b())) {
                        m28718c(str, c7589b.m25421b());
                    }
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: b */
    public final void m28714b(String str, String str2) {
        C7544f c7544f = this.f24342c;
        if (c7544f != null) {
            c7544f.m25331e(str, str2);
        }
    }

    /* renamed from: b */
    public final void m28713b(String str, int i2) {
        int size;
        try {
            List<C7589b> m25328d = this.f24342c.m25328d(str);
            if (m25328d == null || m25328d.size() <= 0 || (size = m25328d.size() - i2) <= 0) {
                return;
            }
            for (int i3 = 0; i3 < size; i3++) {
                m28718c(str, m25328d.get(i3).m25421b());
                C7608d.m25665b(str, m25328d.get(i3).m25421b());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public final List<String> m28715c(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            return this.f24342c.m25330e(str);
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return arrayList;
            }
            e2.printStackTrace();
            return arrayList;
        }
    }

    /* renamed from: c */
    public final synchronized void m28718c(String str, String str2) {
        try {
            this.f24342c.m25326c(str2, str);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final void m28706a(String str, String str2, List<CampaignEx> list) {
        try {
            if (TextUtils.isEmpty(str2) || list == null || list.size() <= 0) {
                return;
            }
            this.f24342c.m25317a(list, str, str2, 0);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: a */
    public final synchronized void m28702a(long j2, String str) {
        try {
            this.f24342c.m25303a(j2, str);
        } catch (Exception e2) {
            e2.printStackTrace();
            C7712aa.m26198d(f24340a, e2.getMessage());
        }
    }

    /* renamed from: c */
    public final synchronized void m28717c(String str, int i2) {
        int m24272aA;
        try {
            C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
            if (m24393b == null) {
                m24393b = C7354f.m24384a().m24392b();
            }
            m24272aA = m24393b.m24272aA();
        } catch (Exception e2) {
            C7712aa.m26198d(f24340a, e2.getMessage());
        }
        if (m24272aA == 0) {
            return;
        }
        boolean z = true;
        List<CampaignEx> m25321b = this.f24342c.m25321b(str, i2, m24272aA == 2);
        if (m25321b != null && m25321b.size() > 0) {
            for (CampaignEx campaignEx : m25321b) {
                String requestIdNotice = campaignEx.getRequestIdNotice();
                String id = campaignEx.getId();
                C8511a.m28686b(campaignEx.getCampaignUnitId() + "_" + id + "_" + requestIdNotice + "_" + campaignEx.getCMPTEntryUrl());
            }
        }
        C7544f c7544f = this.f24342c;
        if (m24272aA != 2) {
            z = false;
        }
        c7544f.m25307a(str, i2, z);
    }
}
