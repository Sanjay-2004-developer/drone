package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: UnitCacheControllerRefactor.java */
/* renamed from: com.mbridge.msdk.videocommon.download.m */
/* loaded from: classes4.dex */
public final class C8534m {

    /* renamed from: a */
    private InterfaceC8536a f24529a;

    /* renamed from: b */
    private ConcurrentHashMap<String, InterfaceC8536a> f24530b;

    /* renamed from: c */
    private final Context f24531c;

    /* renamed from: d */
    private final String f24532d;

    /* renamed from: e */
    private C8521c f24533e;

    /* renamed from: f */
    private final int f24534f;

    /* renamed from: g */
    private final CopyOnWriteArrayList<CampaignEx> f24535g;

    /* renamed from: h */
    private final ConcurrentHashMap<String, C8522a> f24536h;

    public C8534m(List<CampaignEx> list, String str, int i2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f24535g = copyOnWriteArrayList;
        this.f24536h = new ConcurrentHashMap<>();
        this.f24531c = C7535b.m25216d().m25238g();
        this.f24532d = str;
        this.f24534f = i2;
        if (list != null) {
            copyOnWriteArrayList.addAll(list);
        }
    }

    public C8534m(CampaignEx campaignEx, String str, int i2) {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        this.f24535g = copyOnWriteArrayList;
        this.f24536h = new ConcurrentHashMap<>();
        this.f24531c = C7535b.m25216d().m25238g();
        this.f24532d = str;
        this.f24534f = i2;
        if (campaignEx != null) {
            copyOnWriteArrayList.add(campaignEx);
        }
    }

    /* renamed from: a */
    public final void m28981a(InterfaceC8536a interfaceC8536a) {
        this.f24529a = interfaceC8536a;
    }

    /* renamed from: a */
    public final void m28982a(String str, InterfaceC8536a interfaceC8536a) {
        if (this.f24530b == null) {
            this.f24530b = new ConcurrentHashMap<>();
        }
        if (interfaceC8536a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f24530b.put(str, interfaceC8536a);
    }

    /* renamed from: a */
    public final void m28983a(List<CampaignEx> list) {
        if (list != null) {
            try {
                this.f24535g.addAll(list);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26196b("RewardVideoRefactorManager", this.f24532d + " update error", e2);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m28980a(CampaignEx campaignEx) {
        if (campaignEx != null) {
            try {
                this.f24535g.add(campaignEx);
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26196b("RewardVideoRefactorManager", this.f24532d + " update error", e2);
                }
            }
        }
    }

    /* renamed from: a */
    public final void m28979a() {
        CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.f24535g;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " load campaignExes is null");
            return;
        }
        Iterator<CampaignEx> it = copyOnWriteArrayList.iterator();
        while (it.hasNext()) {
            CampaignEx next = it.next();
            if (next != null && next != null) {
                try {
                    String str = next.getRequestId() + next.getId() + next.getVideoUrlEncode();
                    if (!this.f24536h.containsKey(str)) {
                        m28966a(next, str, (C8522a) null);
                    }
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26196b("RewardVideoRefactorManager", this.f24532d + " handlerCampaignLoadEvent error", e2);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:17|18|19|20|(20:22|(19:26|(5:149|(1:(2:155|(4:159|(2:161|162)|(1:(3:168|(1:174)(1:172)|173)(2:175|176))|162))(1:154))|178|(2:164|(0)(0))|162)|30|31|32|(3:(1:35)(1:125)|36|(13:38|(3:41|42|43)|89|(4:91|(2:122|(9:96|(3:99|100|101)|49|(5:55|56|(1:58)|59|(1:87)(9:61|62|(1:64)|65|(1:67)(1:86)|68|(2:70|(1:(2:73|(2:75|(1:77)(1:81))(1:82))(1:83))(1:84))(1:85)|78|79))|88|56|(0)|59|(0)(0)))|94|(0))|123|(3:99|100|101)|49|(5:55|56|(0)|59|(0)(0))|88|56|(0)|59|(0)(0)))|126|(3:41|42|43)|89|(0)|123|(0)|49|(0)|88|56|(0)|59|(0)(0))|179|30|31|32|(0)|126|(0)|89|(0)|123|(0)|49|(0)|88|56|(0)|59|(0)(0))|180|31|32|(0)|126|(0)|89|(0)|123|(0)|49|(0)|88|56|(0)|59|(0)(0)) */
    /* JADX WARN: Code restructure failed: missing block: B:128:0x01be, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:129:0x01c2, code lost:
    
        r10 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x012c, code lost:
    
        if (com.mbridge.msdk.foundation.download.utils.Utils.getDownloadRate(r8.m28904i(), r8.m28907l()) >= r17) goto L63;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x01c8, code lost:
    
        com.mbridge.msdk.foundation.tools.C7712aa.m26196b("RewardVideoRefactorManager", r18.f24532d + " checkResourceReadyState error", r0);
     */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0105 A[Catch: Exception -> 0x01c0, TryCatch #0 {Exception -> 0x01c0, blocks: (B:20:0x005e, B:22:0x0068, B:26:0x0076, B:130:0x007e, B:133:0x0086, B:139:0x0097, B:145:0x00b7, B:149:0x00c5, B:151:0x00cf, B:159:0x00e2, B:161:0x00ed, B:164:0x00f8, B:168:0x0105, B:170:0x010b, B:175:0x011e), top: B:19:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:175:0x011e A[Catch: Exception -> 0x01c0, TRY_LEAVE, TryCatch #0 {Exception -> 0x01c0, blocks: (B:20:0x005e, B:22:0x0068, B:26:0x0076, B:130:0x007e, B:133:0x0086, B:139:0x0097, B:145:0x00b7, B:149:0x00c5, B:151:0x00cf, B:159:0x00e2, B:161:0x00ed, B:164:0x00f8, B:168:0x0105, B:170:0x010b, B:175:0x011e), top: B:19:0x005e }] */
    /* JADX WARN: Removed duplicated region for block: B:34:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0154 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x01c8 A[Catch: Exception -> 0x036e, TryCatch #2 {Exception -> 0x036e, blocks: (B:11:0x002d, B:46:0x01c4, B:48:0x01c8, B:49:0x01de, B:56:0x01ee, B:58:0x01f3, B:59:0x01f6, B:62:0x01fa, B:64:0x0200, B:65:0x0205, B:68:0x026d, B:78:0x0319), top: B:10:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01e4 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:58:0x01f3 A[Catch: Exception -> 0x036e, TryCatch #2 {Exception -> 0x036e, blocks: (B:11:0x002d, B:46:0x01c4, B:48:0x01c8, B:49:0x01de, B:56:0x01ee, B:58:0x01f3, B:59:0x01f6, B:62:0x01fa, B:64:0x0200, B:65:0x0205, B:68:0x026d, B:78:0x0319), top: B:10:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01fa A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:87:0x001d A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0160 A[Catch: Exception -> 0x01bc, TryCatch #3 {Exception -> 0x01bc, blocks: (B:43:0x0157, B:89:0x015a, B:91:0x0160, B:105:0x016d, B:108:0x0174, B:111:0x017b, B:113:0x0181, B:115:0x018b, B:118:0x019b, B:120:0x01a1), top: B:42:0x0157 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01b3 A[ADDED_TO_REGION] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List<com.mbridge.msdk.videocommon.download.C8522a> m28978a(java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r19, boolean r20) {
        /*
            Method dump skipped, instructions count: 931
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.C8534m.m28978a(java.util.List, boolean):java.util.List");
    }

    /* renamed from: a */
    private C8522a m28966a(CampaignEx campaignEx, String str, C8522a c8522a) {
        if (c8522a != null) {
            return c8522a;
        }
        C8522a m28970c = m28970c(campaignEx);
        m28970c.m28908m();
        this.f24536h.put(str, m28970c);
        return m28970c;
    }

    /* renamed from: b */
    private String m28968b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return "";
        }
        try {
            CampaignEx.C7587c rewardTemplateMode = campaignEx.getRewardTemplateMode();
            if (rewardTemplateMode != null) {
                return rewardTemplateMode.m25412e();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b("RewardVideoRefactorManager", this.f24532d + " getVideoTemplateUrl error", e2);
            }
        }
        return "";
    }

    /* renamed from: b */
    public final C8522a m28984b() {
        List<C8522a> list;
        if (this.f24535g.size() == 0) {
            C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " isReady campaignExes is null");
            return null;
        }
        try {
            list = m28978a((List<CampaignEx>) this.f24535g, false);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26196b("RewardVideoRefactorManager", this.f24532d + " isReady error", e2);
            }
            list = null;
        }
        if (list == null || list.size() <= 0) {
            return null;
        }
        return list.get(0);
    }

    /* renamed from: c */
    private C8522a m28970c(CampaignEx campaignEx) {
        C8522a c8522a;
        C8522a c8522a2 = null;
        try {
            c8522a = new C8522a(this.f24531c, campaignEx, this.f24532d, m28974f());
        } catch (Exception e2) {
            e = e2;
        }
        try {
            c8522a.m28880a(campaignEx);
            c8522a.m28894d(this.f24534f);
            c8522a.m28891c(m28975f(campaignEx));
            c8522a.m28886b(m28972e());
            c8522a.m28898e(m28971d(campaignEx));
            c8522a.m28881a((InterfaceC8525d) null);
            c8522a.m28882a(new a(this.f24532d, this.f24530b, this.f24529a));
            return c8522a;
        } catch (Exception e3) {
            e = e3;
            c8522a2 = c8522a;
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " createAndStartCampaignDownloadTask error " + e.getMessage());
            }
            return c8522a2;
        }
    }

    /* renamed from: c */
    private C8521c m28969c(String str) {
        try {
            if (this.f24533e == null) {
                this.f24533e = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), str, this.f24534f == 287);
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " getRewardUnitSetting error " + e2.getMessage());
            }
        }
        return this.f24533e;
    }

    /* renamed from: d */
    private int m28971d(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return 1;
        }
        try {
            return campaignEx.getVideoCtnType();
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return 1;
            }
            C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " getVideoCtnType error " + e2.getMessage());
            return 1;
        }
    }

    /* renamed from: a */
    private boolean m28967a(String str, CampaignEx campaignEx, C8522a c8522a) {
        boolean z;
        if (campaignEx != null && c8522a != null) {
            try {
                if (c8522a.m28890b()) {
                    C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " checkEndCardZipOrSourceDownLoad endCard download success");
                    return true;
                }
                if (campaignEx.getRsIgnoreCheckRule() != null && campaignEx.getRsIgnoreCheckRule().size() > 0 && campaignEx.getRsIgnoreCheckRule().contains(2)) {
                    return true;
                }
                if ((campaignEx.isDynamicView() && !C7717af.m26303j(str)) || C7722ak.m26317a(str)) {
                    return true;
                }
                if (campaignEx == null) {
                    z = false;
                } else {
                    if (!campaignEx.isMraid() && !TextUtils.isEmpty(str) && ((campaignEx.getLoadTimeoutState() != 1 || m28973e(campaignEx)) && ((campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) && !C7722ak.m26318b(C8531j.m28954a(str))))) {
                        z = C7722ak.m26318b(C8531j.m28955b(str));
                    }
                    z = true;
                }
                if (z) {
                    return true;
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " checkEndCardDownload error " + th.getMessage());
                }
            }
        }
        return false;
    }

    /* renamed from: c */
    public final C8522a m28986c() {
        try {
            return m28984b();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C7712aa.m26198d("RewardVideoRefactorManager", this.f24532d + " getCampaignDownLoadTask error:" + th.getMessage());
            return null;
        }
    }

    /* renamed from: a */
    public final C8522a m28977a(String str) {
        if (!TextUtils.isEmpty(str) && this.f24536h.containsKey(str)) {
            return this.f24536h.get(str);
        }
        return null;
    }

    /* renamed from: d */
    public final CopyOnWriteArrayList<Map<String, C8522a>> m28987d() {
        try {
            CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
            copyOnWriteArrayList.add(this.f24536h);
            return copyOnWriteArrayList;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return null;
            }
            C7712aa.m26198d("RewardVideoRefactorManager", this.f24532d + " getCampaignDownLoadTaskList error:" + e2.getMessage());
            return null;
        }
    }

    /* renamed from: e */
    private boolean m28973e(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " isPlayerAbleAds error:" + th.getMessage());
            return false;
        }
    }

    /* renamed from: b */
    public final void m28985b(String str) {
        C8522a remove;
        CampaignEx m28906k;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (!this.f24536h.containsKey(str) || (remove = this.f24536h.remove(str)) == null || (m28906k = remove.m28906k()) == null) {
                return;
            }
            this.f24535g.remove(m28906k);
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " removeCampaignDownloadTask campaign name: " + m28906k.getAppName());
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26198d("RewardVideoRefactorManager", this.f24532d + " removeCampaignDownloadTask error:" + e2.getMessage());
            }
        }
    }

    /* renamed from: f */
    private int m28975f(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return m28976g();
    }

    /* renamed from: g */
    private int m28976g() {
        try {
            return m28969c(this.f24532d).m28824r();
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return 100;
            }
            C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " getRewardReadyRate error:" + th.getMessage());
            return 100;
        }
    }

    /* compiled from: UnitCacheControllerRefactor.java */
    /* renamed from: com.mbridge.msdk.videocommon.download.m$a */
    private static final class a implements InterfaceC8536a {

        /* renamed from: a */
        private final String f24537a;

        /* renamed from: b */
        private final ConcurrentHashMap<String, InterfaceC8536a> f24538b;

        /* renamed from: c */
        private final InterfaceC8536a f24539c;

        public a(String str, ConcurrentHashMap<String, InterfaceC8536a> concurrentHashMap, InterfaceC8536a interfaceC8536a) {
            this.f24537a = str;
            this.f24538b = concurrentHashMap;
            this.f24539c = interfaceC8536a;
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
        /* renamed from: a */
        public final void mo24039a(String str) {
            InterfaceC8536a interfaceC8536a = this.f24539c;
            if (interfaceC8536a != null) {
                try {
                    interfaceC8536a.mo24039a(str);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("RewardVideoRefactorManager", this.f24537a + " videoDownloadListener onDownLoadDone error: " + e2.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, InterfaceC8536a> concurrentHashMap = this.f24538b;
            if (concurrentHashMap != null) {
                Iterator<InterfaceC8536a> it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo24039a(str);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("RewardVideoRefactorManager", this.f24537a + " videoDownloadListener onDownLoadDone error: " + e3.getMessage());
                        }
                    }
                }
            }
        }

        @Override // com.mbridge.msdk.videocommon.listener.InterfaceC8536a
        /* renamed from: a */
        public final void mo24040a(String str, String str2) {
            InterfaceC8536a interfaceC8536a = this.f24539c;
            if (interfaceC8536a != null) {
                try {
                    interfaceC8536a.mo24040a(str, str2);
                } catch (Exception e2) {
                    if (MBridgeConstans.DEBUG) {
                        C7712aa.m26198d("RewardVideoRefactorManager", this.f24537a + " videoDownloadListener onDownLoadFailed error: " + e2.getMessage());
                    }
                }
            }
            ConcurrentHashMap<String, InterfaceC8536a> concurrentHashMap = this.f24538b;
            if (concurrentHashMap != null) {
                Iterator<InterfaceC8536a> it = concurrentHashMap.values().iterator();
                while (it.hasNext()) {
                    try {
                        it.next().mo24040a(str, str2);
                    } catch (Exception e3) {
                        if (MBridgeConstans.DEBUG) {
                            C7712aa.m26198d("RewardVideoRefactorManager", this.f24537a + " videoDownloadListener onDownLoadFailed error: " + e3.getMessage());
                        }
                    }
                }
            }
        }
    }

    /* renamed from: e */
    private int m28972e() {
        C8521c m28969c = m28969c(this.f24532d);
        if (m28969c == null) {
            return 0;
        }
        try {
            return m28969c.m28826s();
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return 0;
            }
            C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " getCDRate error " + e2.getMessage());
            return 0;
        }
    }

    /* renamed from: f */
    private int m28974f() {
        if (TextUtils.isEmpty(this.f24532d)) {
            return 1;
        }
        try {
            C8521c m28969c = m28969c(this.f24532d);
            if (m28969c != null) {
                return m28969c.m28834w();
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                C7712aa.m26192a("RewardVideoRefactorManager", this.f24532d + " getDlnet error " + e2.getMessage());
            }
        }
        return 1;
    }
}
