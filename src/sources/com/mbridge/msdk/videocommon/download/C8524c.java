package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: DownLoadManager.java */
/* renamed from: com.mbridge.msdk.videocommon.download.c */
/* loaded from: classes4.dex */
public class C8524c {

    /* renamed from: a */
    private static volatile C8524c f24483a;

    /* renamed from: b */
    private ThreadPoolExecutor f24484b;

    /* renamed from: c */
    private boolean f24485c = false;

    /* renamed from: d */
    private ConcurrentHashMap<String, C8535n> f24486d = new ConcurrentHashMap<>();

    /* renamed from: e */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<Map<String, C8522a>>> f24487e;

    /* renamed from: f */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> f24488f;

    /* renamed from: g */
    private ConcurrentHashMap<String, CopyOnWriteArrayList<C8522a>> f24489g;

    private C8524c() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 15, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque(), new ThreadPoolExecutor.DiscardPolicy());
        this.f24484b = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
    }

    public static C8524c getInstance() {
        if (f24483a == null) {
            synchronized (C8524c.class) {
                if (f24483a == null) {
                    f24483a = new C8524c();
                }
            }
        }
        return f24483a;
    }

    /* renamed from: a */
    public final C8522a m28919a(String str, String str2) {
        C8535n m28929c = m28929c(str);
        if (m28929c != null) {
            return m28929c.m29005a(str2);
        }
        return null;
    }

    /* renamed from: a */
    public final CopyOnWriteArrayList<CampaignEx> m28920a(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<CampaignEx>> concurrentHashMap = this.f24488f;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f24488f.get(str);
    }

    /* renamed from: b */
    public final CopyOnWriteArrayList<C8522a> m28927b(String str) {
        ConcurrentHashMap<String, CopyOnWriteArrayList<C8522a>> concurrentHashMap = this.f24489g;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f24489g.get(str);
    }

    /* renamed from: c */
    public final C8535n m28929c(String str) {
        ConcurrentHashMap<String, C8535n> concurrentHashMap = this.f24486d;
        if (concurrentHashMap == null || !concurrentHashMap.containsKey(str)) {
            return null;
        }
        return this.f24486d.get(str);
    }

    /* renamed from: a */
    public final boolean m28923a(int i2, String str, boolean z) {
        try {
            C8535n m28929c = m28929c(str);
            if (m28929c != null) {
                return m28929c.m29004a(i2, z) != null;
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

    /* renamed from: a */
    public final boolean m28924a(int i2, String str, boolean z, int i3, boolean z2, int i4, List<CampaignEx> list) {
        return m28925a(i2, str, z, i3, z2, i4, list, false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:137:0x0189, code lost:
    
        if (r4.size() > 0) goto L90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:139:0x018e, code lost:
    
        r3 = r14.f24487e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:140:0x0190, code lost:
    
        if (r3 != null) goto L95;
     */
    /* JADX WARN: Code restructure failed: missing block: B:141:0x0192, code lost:
    
        r14.f24487e = new java.util.concurrent.ConcurrentHashMap<>();
     */
    /* JADX WARN: Code restructure failed: missing block: B:142:0x01a5, code lost:
    
        r3 = r14.f24489g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01a7, code lost:
    
        if (r3 != null) goto L101;
     */
    /* JADX WARN: Code restructure failed: missing block: B:144:0x01a9, code lost:
    
        r14.f24489g = new java.util.concurrent.ConcurrentHashMap<>();
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x01bc, code lost:
    
        r3 = r14.f24488f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:146:0x01be, code lost:
    
        if (r3 != null) goto L107;
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x01c0, code lost:
    
        r14.f24488f = new java.util.concurrent.ConcurrentHashMap<>();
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
        r8 = r6.m28906k();
        r7.put(r8.getId() + r8.getVideoUrlEncode() + r8.getBidToken(), r6);
        r3.add(r7);
        r4.add(r8);
        r5.add(r6);
     */
    /* JADX WARN: Code restructure failed: missing block: B:156:0x022e, code lost:
    
        r14.f24487e.put(r16, r3);
        r14.f24488f.put(r16, r4);
        r14.f24489g.put(r16, r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:159:0x01cc, code lost:
    
        if (r3.containsKey(r16) == false) goto L110;
     */
    /* JADX WARN: Code restructure failed: missing block: B:160:0x01ce, code lost:
    
        r14.f24488f.remove(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x01b5, code lost:
    
        if (r3.containsKey(r16) == false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:163:0x01b7, code lost:
    
        r14.f24489g.remove(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:165:0x019e, code lost:
    
        if (r3.containsKey(r16) == false) goto L98;
     */
    /* JADX WARN: Code restructure failed: missing block: B:166:0x01a0, code lost:
    
        r14.f24487e.remove(r16);
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0127, code lost:
    
        if (r5.size() >= r18) goto L90;
     */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean m28925a(int r15, java.lang.String r16, boolean r17, int r18, boolean r19, int r20, java.util.List<com.mbridge.msdk.foundation.entity.CampaignEx> r21, boolean r22) {
        /*
            Method dump skipped, instructions count: 583
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.C8524c.m28925a(int, java.lang.String, boolean, int, boolean, int, java.util.List, boolean):boolean");
    }

    public void load(String str) {
        C8535n m28929c = m28929c(str);
        if (m28929c != null) {
            m28929c.m29007a();
        }
    }

    public C8535n createUnitCache(Context context, String str, CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList, int i2, InterfaceC8536a interfaceC8536a) {
        if (TextUtils.isEmpty(str) || copyOnWriteArrayList == null || copyOnWriteArrayList.size() == 0) {
            return null;
        }
        if (this.f24486d.containsKey(str)) {
            C8535n c8535n = this.f24486d.get(str);
            if (i2 == 94 || i2 == 287) {
                c8535n.m29010a(copyOnWriteArrayList.get(0).getRequestId(), interfaceC8536a);
            } else {
                c8535n.m29009a(interfaceC8536a);
            }
            c8535n.m29011a(copyOnWriteArrayList);
            return c8535n;
        }
        C8535n c8535n2 = new C8535n(context, copyOnWriteArrayList, this.f24484b, str, i2);
        if (interfaceC8536a != null) {
            c8535n2.m29009a(interfaceC8536a);
        }
        this.f24486d.put(str, c8535n2);
        return c8535n2;
    }

    public C8535n createUnitCache(Context context, String str, CampaignEx campaignEx, int i2, InterfaceC8536a interfaceC8536a) {
        if (TextUtils.isEmpty(str) || campaignEx == null) {
            return null;
        }
        if (this.f24486d.containsKey(str)) {
            C8535n c8535n = this.f24486d.get(str);
            if (i2 == 94 || i2 == 287) {
                c8535n.m29010a(campaignEx.getRequestId(), interfaceC8536a);
            } else {
                c8535n.m29009a(interfaceC8536a);
            }
            c8535n.m29008a(campaignEx);
            return c8535n;
        }
        C8535n c8535n2 = new C8535n(context, campaignEx, this.f24484b, str, i2);
        if (interfaceC8536a != null) {
            c8535n2.m29009a(interfaceC8536a);
        }
        this.f24486d.put(str, c8535n2);
        return c8535n2;
    }

    /* renamed from: a */
    public final void m28922a(boolean z) {
        this.f24485c = z;
        ConcurrentHashMap<String, C8535n> concurrentHashMap = this.f24486d;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, C8535n>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C8535n value = it.next().getValue();
                if (value != null) {
                    value.m29014b();
                }
            }
        }
    }

    /* renamed from: b */
    public final int m28926b(String str, String str2) {
        CopyOnWriteArrayList<Map<String, C8522a>> m29016c;
        C8522a value;
        CampaignEx m28906k;
        ConcurrentHashMap<String, C8535n> concurrentHashMap = this.f24486d;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, C8535n>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                C8535n value2 = it.next().getValue();
                if (value2 != null && (m29016c = value2.m29016c()) != null) {
                    int size = m29016c.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        Map<String, C8522a> map = m29016c.get(i2);
                        if (map != null) {
                            Iterator<Map.Entry<String, C8522a>> it2 = map.entrySet().iterator();
                            if (it2.hasNext() && (value = it2.next().getValue()) != null && (m28906k = value.m28906k()) != null) {
                                String videoUrlEncode = m28906k.getVideoUrlEncode();
                                if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(videoUrlEncode) && str2.equals(videoUrlEncode)) {
                                    return value.m28905j();
                                }
                            }
                        }
                    }
                }
            }
        }
        return 0;
    }

    /* renamed from: b */
    public final void m28928b(boolean z) {
        if (z) {
            if (this.f24485c) {
                return;
            }
        } else {
            this.f24485c = false;
        }
        ConcurrentHashMap<String, C8535n> concurrentHashMap = this.f24486d;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<String, C8535n>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().m29007a();
            }
        }
    }

    /* renamed from: a */
    public final void m28921a() {
        ConcurrentHashMap<String, C8535n> concurrentHashMap = this.f24486d;
        if (concurrentHashMap != null) {
            for (Map.Entry<String, C8535n> entry : concurrentHashMap.entrySet()) {
                C8535n value = entry.getValue();
                String key = entry.getKey();
                try {
                    Class.forName("com.mbridge.msdk.videocommon.d.a");
                    C8521c m28762a = C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), key);
                    if (m28762a != null) {
                        if (m28762a.m28834w() == 2) {
                            value.m29014b();
                        } else {
                            value.m29007a();
                        }
                    }
                } catch (Exception e2) {
                    C7712aa.m26198d("DownLoadManager", e2.getMessage());
                    try {
                        if (!TextUtils.isEmpty(key)) {
                            C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), key);
                            if (m24399e == null) {
                                m24399e = C7356h.m24421e(key);
                            }
                            if (m24399e.m24439k() == 2) {
                                value.m29014b();
                            } else {
                                value.m29007a();
                            }
                        }
                    } catch (Exception e3) {
                        C7712aa.m26198d("DownLoadManager", e3.getMessage());
                    }
                }
            }
        }
    }
}
