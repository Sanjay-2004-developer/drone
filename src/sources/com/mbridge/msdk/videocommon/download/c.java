package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: DownLoadManager.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    private static volatile c f16919a;

    /* renamed from: b, reason: collision with root package name */
    private ThreadPoolExecutor f16920b;

    /* renamed from: c, reason: collision with root package name */
    private boolean f16921c = false;

    /* renamed from: d, reason: collision with root package name */
    private ConcurrentHashMap<String, n> f16922d = new ConcurrentHashMap<>();

    /* renamed from: e, reason: collision with root package name */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, a>>> f16923e;

    /* renamed from: f, reason: collision with root package name */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f16924f;

    /* renamed from: g, reason: collision with root package name */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<a>> f16925g;

    private c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 15, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        this.f16920b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static c getInstance() {
        if (f16919a == null) {
            synchronized (c.class) {
                if (f16919a == null) {
                    f16919a = new c();
                }
            }
        }
        return f16919a;
    }

    public final a a(String str, String str2) {
        n c2 = c(str);
        if (c2 != null) {
            return c2.a(str2);
        }
        return null;
    }

    public final CopyOnWriteArrayList<CampaignEx> a(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap = this.f16924f;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f16924f.get(str);
    }

    public final CopyOnWriteArrayList<a> b(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<a>> concurrentHashMap = this.f16925g;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f16925g.get(str);
    }

    public final n c(String str) {
        ConcurrentHashMap<String, n> concurrentHashMap = this.f16922d;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f16922d.get(str);
    }

    public final boolean a(int i2, String str, boolean z) {
        try {
            n c2 = c(str);
            if (c2 != null) {
                return c2.a(i2, z) != null;
            }
            return false;
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            e2.printStackTrace();
            return false;
        }
    }

    public final boolean a(int i2, String str, boolean z, int i3, boolean z2, int i4, List<CampaignEx> list) {
        return a(i2, str, z, i3, z2, i4, list, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0189, code lost:
    
        if (r4.size() > 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x018e, code lost:
    
        r3 = r14.f16923e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0190, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0192, code lost:
    
        r14.f16923e = new java.util.concurrent.ConcurrentHashMap<>();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01a5, code lost:
    
        r3 = r14.f16925g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01a7, code lost:
    
        if (r3 != null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01a9, code lost:
    
        r14.f16925g = new java.util.concurrent.ConcurrentHashMap<>();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01bc, code lost:
    
        r3 = r14.f16924f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01be, code lost:
    
        if (r3 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01c0, code lost:
    
        r14.f16924f = new java.util.concurrent.ConcurrentHashMap<>();
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x01d3, code lost:
    
        if (r2 == null) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:150:0x01d9, code lost:
    
        if (r2.size() <= 0) goto L123;
     */
    /* JADX WARN: Code restructure failed: missing block: B:151:0x01db, code lost:
    
        r3 = new java.util.concurrent.CopyOnWriteArrayList<>();
        r4 = new java.util.concurrent.CopyOnWriteArrayList<>();
        r5 = new java.util.concurrent.CopyOnWriteArrayList<>();
        r2 = r2.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:153:0x01f2, code lost:
    
        if (r2.hasNext() == false) goto L169;
     */
    /* JADX WARN: Code restructure failed: missing block: B:154:0x01f4, code lost:
    
        r6 = r2.next();
        r7 = new java.util.concurrent.ConcurrentHashMap();
        r8 = r6.k();
        r7.put(r8.getId() + r8.getVideoUrlEncode() + r8.getBidToken(), r6);
        r3.add(r7);
        r4.add(r8);
        r5.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x022e, code lost:
    
        r14.f16923e.put(r16, r3);
        r14.f16924f.put(r16, r4);
        r14.f16925g.put(r16, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01cc, code lost:
    
        if (r3.containsKey(r16) == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01ce, code lost:
    
        r14.f16924f.remove(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01b5, code lost:
    
        if (r3.containsKey(r16) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01b7, code lost:
    
        r14.f16925g.remove(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x019e, code lost:
    
        if (r3.containsKey(r16) == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01a0, code lost:
    
        r14.f16923e.remove(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0127, code lost:
    
        if (r5.size() >= r18) goto L90;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean a(int r15, java.lang.String r16, boolean r17, int r18, boolean r19, int r20, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.c.a(int, java.lang.String, boolean, int, boolean, int, java.util.List, boolean):boolean");
    }

    public void load(String str) {
        n c2 = c(str);
        if (c2 != null) {
            c2.a();
        }
    }

    public n createUnitCache(Context context, String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, int i2, com.mbridge.msdk.videocommon.listener.a aVar) {
        if (TextUtils.isEmpty(str) || copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return null;
        }
        if (this.f16922d.containsKey(str)) {
            n nVar = this.f16922d.get(str);
            if (i2 == 94 || i2 == 287) {
                nVar.a(copyOnWriteArrayList.get(0).getRequestId(), aVar);
            } else {
                nVar.a(aVar);
            }
            nVar.a(copyOnWriteArrayList);
            return nVar;
        }
        n nVar2 = new n(context, copyOnWriteArrayList, this.f16920b, str, i2);
        if (aVar != null) {
            nVar2.a(aVar);
        }
        this.f16922d.put(str, nVar2);
        return nVar2;
    }

    public n createUnitCache(Context context, String str, CampaignEx campaignEx, int i2, com.mbridge.msdk.videocommon.listener.a aVar) {
        if (TextUtils.isEmpty(str) || campaignEx == null) {
            return null;
        }
        if (this.f16922d.containsKey(str)) {
            n nVar = this.f16922d.get(str);
            if (i2 == 94 || i2 == 287) {
                nVar.a(campaignEx.getRequestId(), aVar);
            } else {
                nVar.a(aVar);
            }
            nVar.a(campaignEx);
            return nVar;
        }
        n nVar2 = new n(context, campaignEx, this.f16920b, str, i2);
        if (aVar != null) {
            nVar2.a(aVar);
        }
        this.f16922d.put(str, nVar2);
        return nVar2;
    }

    public final void a(boolean z) {
        this.f16921c = z;
        ConcurrentHashMap<String, n> concurrentHashMap = this.f16922d;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, n>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                n value = it.next().getValue();
                if (value != null) {
                    value.b();
                }
            }
        }
    }

    public final int b(String str, String str2) {
        CopyOnWriteArrayList<Map<String, a>> c2;
        a value;
        CampaignEx k2;
        ConcurrentHashMap<String, n> concurrentHashMap = this.f16922d;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, n>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                n value2 = it.next().getValue();
                if (value2 != null && (c2 = value2.c()) != null) {
                    int size = c2.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Map<String, a> map = c2.get(i2);
                        if (map != null) {
                            Iterator<Map.Entry<String, a>> it2 = map.entrySet().iterator();
                            if (it2.hasNext() && (value = it2.next().getValue()) != null && (k2 = value.k()) != null) {
                                String videoUrlEncode = k2.getVideoUrlEncode();
                                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(videoUrlEncode) && str2.equals(videoUrlEncode)) {
                                    return value.j();
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    public final void b(boolean z) {
        if (z) {
            if (this.f16921c) {
                return;
            }
        } else {
            this.f16921c = false;
        }
        ConcurrentHashMap<String, n> concurrentHashMap = this.f16922d;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, n>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().a();
            }
        }
    }

    public final void a() {
        ConcurrentHashMap<String, n> concurrentHashMap = this.f16922d;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, n> entry : concurrentHashMap.entrySet()) {
                n value = entry.getValue();
                String key = entry.getKey();
                try {
                    Class.forName("com.mbridge.msdk.videocommon.d.a");
                    com.mbridge.msdk.videocommon.d.c a2 = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), key);
                    if (a2 != null) {
                        if (a2.w() == 2) {
                            value.b();
                        } else {
                            value.a();
                        }
                    }
                } catch (Exception e2) {
                    aa.d("DownLoadManager", e2.getMessage());
                    try {
                        if (!TextUtils.isEmpty(key)) {
                            com.mbridge.msdk.c.h e3 = com.mbridge.msdk.c.f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), key);
                            if (e3 == null) {
                                e3 = com.mbridge.msdk.c.h.e(key);
                            }
                            if (e3.k() == 2) {
                                value.b();
                            } else {
                                value.a();
                            }
                        }
                    } catch (Exception e4) {
                        aa.d("DownLoadManager", e4.getMessage());
                    }
                }
            }
        }
    }
}
