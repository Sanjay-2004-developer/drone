package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.same.p341c.C7617b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: ResDownloadCheckManager.java */
/* renamed from: com.mbridge.msdk.videocommon.download.i */
/* loaded from: classes4.dex */
public final class C8530i {

    /* renamed from: b */
    private static ConcurrentHashMap<String, Boolean> f24516b = new ConcurrentHashMap<>();

    /* renamed from: a */
    private ConcurrentHashMap<String, Boolean> f24517a;

    /* renamed from: c */
    private ConcurrentHashMap<String, Boolean> f24518c;

    /* renamed from: d */
    private ConcurrentHashMap<String, Boolean> f24519d;

    /* renamed from: e */
    private ConcurrentHashMap<String, Boolean> f24520e;

    /* compiled from: ResDownloadCheckManager.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.i$a */
    private static final class a {

        /* renamed from: a */
        public static C8530i f24521a = new C8530i();
    }

    private C8530i() {
        this.f24517a = new ConcurrentHashMap<>();
        this.f24518c = new ConcurrentHashMap<>();
        this.f24519d = new ConcurrentHashMap<>();
        this.f24520e = new ConcurrentHashMap<>();
    }

    /* renamed from: a */
    public static C8530i m28945a() {
        return a.f24521a;
    }

    /* renamed from: a */
    public final boolean m28948a(String str) {
        if (this.f24517a == null || TextUtils.isEmpty(str) || !this.f24517a.containsKey(str)) {
            return false;
        }
        return this.f24517a.get(str).booleanValue();
    }

    /* renamed from: b */
    public final boolean m28950b(String str) {
        if (this.f24518c == null || TextUtils.isEmpty(str) || !this.f24518c.containsKey(str)) {
            return false;
        }
        return this.f24518c.get(str).booleanValue();
    }

    /* renamed from: a */
    public final void m28947a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        List<CampaignEx.C7587c.a> m25413f;
        List<String> list;
        ConcurrentHashMap<String, Boolean> concurrentHashMap;
        ConcurrentHashMap<String, Boolean> concurrentHashMap2;
        ConcurrentHashMap<String, Boolean> concurrentHashMap3;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return;
        }
        Iterator<CampaignEx> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            CampaignEx next = it.next();
            if (next != null) {
                if (next != null) {
                    String videoUrlEncode = next.getVideoUrlEncode();
                    if (!TextUtils.isEmpty(videoUrlEncode) && (concurrentHashMap3 = this.f24517a) != null && !concurrentHashMap3.containsKey(videoUrlEncode)) {
                        this.f24517a.put(videoUrlEncode, false);
                    }
                    String str = next.getendcard_url();
                    if (!TextUtils.isEmpty(str) && (concurrentHashMap2 = this.f24518c) != null && !concurrentHashMap2.containsKey(str)) {
                        this.f24518c.put(str, false);
                    }
                    CampaignEx.C7587c rewardTemplateMode = next.getRewardTemplateMode();
                    if (rewardTemplateMode != null && (m25413f = rewardTemplateMode.m25413f()) != null) {
                        for (CampaignEx.C7587c.a aVar : m25413f) {
                            if (aVar != null && (list = aVar.f20325b) != null && list.size() != 0) {
                                for (String str2 : list) {
                                    if (!TextUtils.isEmpty(str2) && (concurrentHashMap = f24516b) != null && !concurrentHashMap.containsKey(str2)) {
                                        f24516b.put(str2, Boolean.valueOf(C7617b.m25692a(C7535b.m25216d().m25238g()).m25706b(str2)));
                                    }
                                }
                            }
                        }
                    }
                }
                String id = next.getId();
                if (this.f24519d == null) {
                    this.f24519d = new ConcurrentHashMap<>();
                }
                if (!TextUtils.isEmpty(id)) {
                    this.f24519d.put(id, false);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m28946a(String str, boolean z) {
        if (this.f24517a == null) {
            this.f24517a = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f24517a.put(str, Boolean.valueOf(z));
    }

    /* renamed from: b */
    public final void m28949b(String str, boolean z) {
        if (this.f24518c == null) {
            this.f24518c = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f24518c.put(str, Boolean.valueOf(z));
    }

    /* renamed from: c */
    public final void m28951c(String str, boolean z) {
        if (f24516b == null) {
            f24516b = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f24516b.put(str, Boolean.valueOf(z));
    }

    /* renamed from: d */
    public final void m28953d(String str, boolean z) {
        if (this.f24520e == null) {
            this.f24520e = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f24520e.put(str, Boolean.valueOf(z));
    }

    /* renamed from: c */
    public final boolean m28952c(String str) {
        if (!TextUtils.isEmpty(str) && this.f24520e.containsKey(str)) {
            return this.f24520e.get(str).booleanValue();
        }
        return false;
    }
}
