package com.mbridge.msdk.videocommon.download;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: ResDownloadCheckManager.java */
/* loaded from: classes4.dex */
public final class i {

    /* renamed from: b, reason: collision with root package name */
    private static ConcurrentHashMap<String, Boolean> f16952b = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    private ConcurrentHashMap<String, Boolean> f16953a;

    /* renamed from: c, reason: collision with root package name */
    private ConcurrentHashMap<String, Boolean> f16954c;

    /* renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, Boolean> f16955d;

    /* renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, Boolean> f16956e;

    /* compiled from: ResDownloadCheckManager.java */
    private static final class a {

        /* renamed from: a, reason: collision with root package name */
        public static i f16957a = new i();
    }

    private i() {
        this.f16953a = new ConcurrentHashMap<>();
        this.f16954c = new ConcurrentHashMap<>();
        this.f16955d = new ConcurrentHashMap<>();
        this.f16956e = new ConcurrentHashMap<>();
    }

    public static i a() {
        return a.f16957a;
    }

    public final boolean a(String str) {
        if (this.f16953a == null || TextUtils.isEmpty(str) || !this.f16953a.containsKey(str)) {
            return false;
        }
        return this.f16953a.get(str).booleanValue();
    }

    public final boolean b(String str) {
        if (this.f16954c == null || TextUtils.isEmpty(str) || !this.f16954c.containsKey(str)) {
            return false;
        }
        return this.f16954c.get(str).booleanValue();
    }

    public final void a(CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList) {
        List<CampaignEx.c.a> f2;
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
                    if (!TextUtils.isEmpty(videoUrlEncode) && (concurrentHashMap3 = this.f16953a) != null && !concurrentHashMap3.containsKey(videoUrlEncode)) {
                        this.f16953a.put(videoUrlEncode, false);
                    }
                    String str = next.getendcard_url();
                    if (!TextUtils.isEmpty(str) && (concurrentHashMap2 = this.f16954c) != null && !concurrentHashMap2.containsKey(str)) {
                        this.f16954c.put(str, false);
                    }
                    CampaignEx.c rewardTemplateMode = next.getRewardTemplateMode();
                    if (rewardTemplateMode != null && (f2 = rewardTemplateMode.f()) != null) {
                        for (CampaignEx.c.a aVar : f2) {
                            if (aVar != null && (list = aVar.f13501b) != null && list.size() != 0) {
                                for (String str2 : list) {
                                    if (!TextUtils.isEmpty(str2) && (concurrentHashMap = f16952b) != null && !concurrentHashMap.containsKey(str2)) {
                                        f16952b.put(str2, Boolean.valueOf(com.mbridge.msdk.foundation.same.c.b.a(com.mbridge.msdk.foundation.controller.b.d().g()).b(str2)));
                                    }
                                }
                            }
                        }
                    }
                }
                String id = next.getId();
                if (this.f16955d == null) {
                    this.f16955d = new ConcurrentHashMap<>();
                }
                if (!TextUtils.isEmpty(id)) {
                    this.f16955d.put(id, false);
                }
            }
        }
    }

    public final void a(String str, boolean z) {
        if (this.f16953a == null) {
            this.f16953a = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16953a.put(str, Boolean.valueOf(z));
    }

    public final void b(String str, boolean z) {
        if (this.f16954c == null) {
            this.f16954c = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16954c.put(str, Boolean.valueOf(z));
    }

    public final void c(String str, boolean z) {
        if (f16952b == null) {
            f16952b = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        f16952b.put(str, Boolean.valueOf(z));
    }

    public final void d(String str, boolean z) {
        if (this.f16956e == null) {
            this.f16956e = new ConcurrentHashMap<>();
        }
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.f16956e.put(str, Boolean.valueOf(z));
    }

    public final boolean c(String str) {
        if (!TextUtils.isEmpty(str) && this.f16956e.containsKey(str)) {
            return this.f16956e.get(str).booleanValue();
        }
        return false;
    }
}
