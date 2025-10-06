package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.af;
import com.mbridge.msdk.foundation.tools.ak;
import com.mbridge.msdk.videocommon.download.h;
import com.mbridge.msdk.videocommon.download.l;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* compiled from: UnitCacheCtroller.java */
/* loaded from: classes4.dex */
public final class n {

    /* renamed from: e, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.listener.a f16980e;

    /* renamed from: g, reason: collision with root package name */
    private ConcurrentHashMap<String, com.mbridge.msdk.videocommon.listener.a> f16982g;

    /* renamed from: j, reason: collision with root package name */
    private Context f16985j;

    /* renamed from: k, reason: collision with root package name */
    private ExecutorService f16986k;

    /* renamed from: m, reason: collision with root package name */
    private String f16988m;

    /* renamed from: n, reason: collision with root package name */
    private com.mbridge.msdk.videocommon.d.c f16989n;

    /* renamed from: p, reason: collision with root package name */
    private int f16991p;

    /* renamed from: q, reason: collision with root package name */
    private m f16992q;

    /* renamed from: r, reason: collision with root package name */
    private boolean f16993r;

    /* renamed from: c, reason: collision with root package name */
    private List<CampaignEx> f16978c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    private boolean f16979d = true;

    /* renamed from: f, reason: collision with root package name */
    private String f16981f = "";

    /* renamed from: h, reason: collision with root package name */
    private d f16983h = new d() { // from class: com.mbridge.msdk.videocommon.download.n.1
        @Override // com.mbridge.msdk.videocommon.download.d
        public final void a(long j2, int i2) {
            if (i2 == 5 || i2 == 4) {
                n.this.f16979d = true;
                n.this.a();
            }
            if (i2 == 2) {
                n.this.f16979d = true;
            }
        }
    };

    /* renamed from: i, reason: collision with root package name */
    private CopyOnWriteArrayList<Map<String, a>> f16984i = new CopyOnWriteArrayList<>();

    /* renamed from: l, reason: collision with root package name */
    private long f16987l = 3600;

    /* renamed from: o, reason: collision with root package name */
    private int f16990o = 1;

    /* renamed from: a, reason: collision with root package name */
    com.mbridge.msdk.c.h f16976a = null;

    /* renamed from: b, reason: collision with root package name */
    com.mbridge.msdk.c.h f16977b = null;

    public n(Context context, List<CampaignEx> list, ExecutorService executorService, String str, int i2) {
        this.f16991p = 1;
        try {
            boolean a2 = l.a.f16964a.a(i2);
            this.f16993r = a2;
            if (a2) {
                this.f16988m = str;
                this.f16991p = i2;
                this.f16992q = new m(list, str, i2);
                return;
            }
        } catch (Exception unused) {
            this.f16992q = null;
            this.f16993r = false;
        }
        this.f16985j = com.mbridge.msdk.foundation.controller.b.d().g();
        List<CampaignEx> list2 = this.f16978c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.f16986k = executorService;
        this.f16988m = str;
        this.f16991p = i2;
        b(this.f16978c);
    }

    public n(Context context, CampaignEx campaignEx, ExecutorService executorService, String str, int i2) {
        this.f16991p = 1;
        try {
            boolean a2 = l.a.f16964a.a(i2);
            this.f16993r = a2;
            if (a2) {
                this.f16988m = str;
                this.f16991p = i2;
                this.f16992q = new m(campaignEx, str, i2);
                return;
            }
        } catch (Exception unused) {
            this.f16992q = null;
            this.f16993r = false;
        }
        this.f16985j = com.mbridge.msdk.foundation.controller.b.d().g();
        List<CampaignEx> list = this.f16978c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        this.f16986k = executorService;
        this.f16988m = str;
        this.f16991p = i2;
        b(this.f16978c);
    }

    public final void a(com.mbridge.msdk.videocommon.listener.a aVar) {
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            mVar.a(aVar);
        } else {
            this.f16980e = aVar;
        }
    }

    public final void a(String str, com.mbridge.msdk.videocommon.listener.a aVar) {
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            mVar.a(str, aVar);
            return;
        }
        if (this.f16982g == null) {
            this.f16982g = new ConcurrentHashMap<>();
        }
        if (aVar == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f16982g.put(str, aVar);
    }

    public final void a(List<CampaignEx> list) {
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            mVar.a(list);
            return;
        }
        List<CampaignEx> list2 = this.f16978c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        b(this.f16978c);
    }

    public final void a(CampaignEx campaignEx) {
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            mVar.a(campaignEx);
            return;
        }
        List<CampaignEx> list = this.f16978c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        b(this.f16978c);
    }

    private void b(List<CampaignEx> list) {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        boolean z;
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.get(0) != null) {
            this.f16981f = list.get(0).getCurrentLRid();
        }
        e();
        d();
        int i2 = this.f16991p;
        if (i2 == 1) {
            try {
                if (!TextUtils.isEmpty(this.f16988m)) {
                    com.mbridge.msdk.c.h e2 = com.mbridge.msdk.c.f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16988m);
                    this.f16976a = e2;
                    if (e2 == null) {
                        this.f16976a = com.mbridge.msdk.c.h.d(this.f16988m);
                    }
                    com.mbridge.msdk.c.h hVar = this.f16976a;
                    if (hVar != null) {
                        this.f16987l = hVar.i();
                        this.f16990o = this.f16976a.k();
                    }
                }
            } catch (Exception unused) {
                aa.d("UnitCacheCtroller", "make sure your had put native video jar into your project");
                return;
            }
        } else {
            if (i2 != 287) {
                if (i2 == 298) {
                    com.mbridge.msdk.c.h f2 = com.mbridge.msdk.c.f.a().f(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16988m);
                    this.f16977b = f2;
                    if (f2 == null) {
                        this.f16977b = com.mbridge.msdk.c.f.a().d(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16988m);
                    }
                    com.mbridge.msdk.c.h hVar2 = this.f16977b;
                    if (hVar2 != null) {
                        this.f16987l = hVar2.i();
                        this.f16990o = this.f16977b.k();
                    }
                } else if (i2 != 94) {
                    if (i2 == 95) {
                        try {
                            if (!TextUtils.isEmpty(this.f16988m)) {
                                com.mbridge.msdk.c.h e3 = com.mbridge.msdk.c.f.a().e(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16988m);
                                if (e3 == null) {
                                    e3 = com.mbridge.msdk.c.h.e(this.f16988m);
                                }
                                if (e3 != null) {
                                    this.f16987l = e3.i();
                                    this.f16990o = e3.k();
                                }
                            }
                        } catch (Exception unused2) {
                            aa.d("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                            return;
                        }
                    }
                }
            }
            try {
                Class.forName("com.mbridge.msdk.videocommon.d.a");
                com.mbridge.msdk.videocommon.d.a b2 = com.mbridge.msdk.videocommon.d.b.a().b();
                if (b2 == null) {
                    com.mbridge.msdk.videocommon.d.b.a().c();
                }
                if (b2 != null) {
                    this.f16987l = b2.g();
                }
                if (!TextUtils.isEmpty(this.f16988m)) {
                    this.f16989n = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16988m);
                }
                com.mbridge.msdk.videocommon.d.c cVar = this.f16989n;
                if (cVar != null) {
                    this.f16990o = cVar.w();
                }
            } catch (Exception unused3) {
                aa.d("UnitCacheCtroller", "make sure your had put reward jar into your project");
                return;
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            CampaignEx campaignEx = list.get(i3);
            if (campaignEx != null) {
                int i4 = this.f16991p;
                String str = (i4 == 94 || i4 == 287) ? campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode() : campaignEx.getId() + campaignEx.getVideoUrlEncode() + campaignEx.getBidToken();
                if ((c(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && (copyOnWriteArrayList = this.f16984i) != null) {
                    synchronized (copyOnWriteArrayList) {
                        int i5 = 0;
                        while (true) {
                            try {
                                if (i5 >= this.f16984i.size()) {
                                    z = false;
                                    break;
                                }
                                Map<String, a> map = this.f16984i.get(i5);
                                if (map != null && map.containsKey(str)) {
                                    a aVar = map.get(str);
                                    aVar.a(campaignEx);
                                    aVar.a(this.f16990o);
                                    aVar.e(false);
                                    map.remove(str);
                                    map.put(str, aVar);
                                    this.f16984i.set(i5, map);
                                    z = true;
                                    break;
                                }
                                i5++;
                            } catch (Throwable unused4) {
                            }
                        }
                        if (!z) {
                            a aVar2 = new a(this.f16985j, campaignEx, this.f16988m, this.f16990o);
                            aVar2.a(this.f16990o);
                            aVar2.d(this.f16991p);
                            HashMap hashMap = new HashMap();
                            hashMap.put(str, aVar2);
                            this.f16984i.add(hashMap);
                        }
                    }
                }
            }
        }
        List<CampaignEx> list2 = this.f16978c;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.f16978c.clear();
    }

    private void d() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        if ((this.f16993r && this.f16992q != null) || ac.a().a("u_n_c_e_d", true) || (copyOnWriteArrayList = this.f16984i) == null) {
            return;
        }
        try {
            synchronized (copyOnWriteArrayList) {
                long currentTimeMillis = System.currentTimeMillis();
                int i2 = 0;
                while (i2 < this.f16984i.size()) {
                    Map<String, a> map = this.f16984i.get(i2);
                    Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        a value = it.next().getValue();
                        if (value != null) {
                            if (currentTimeMillis - value.g() > this.f16987l * 1000 && value.j() == 1) {
                                value.b("download timeout");
                                value.a(this.f16990o);
                                value.r();
                                this.f16984i.remove(map);
                                i2--;
                            }
                            if (value.j() != 1 && value.j() != 5 && value.j() != 0) {
                                value.r();
                                this.f16984i.remove(map);
                                i2--;
                            }
                        }
                    }
                    i2++;
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    private void e() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.f16984i;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i2 = 0;
                    while (i2 < this.f16984i.size()) {
                        Map<String, a> map = this.f16984i.get(i2);
                        Iterator<Map.Entry<String, a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            a value = it.next().getValue();
                            if (value != null && value.k() != null && value.f()) {
                                value.q();
                                this.f16984i.remove(map);
                                i2--;
                            }
                        }
                        i2++;
                    }
                }
            } catch (Throwable unused) {
                aa.d("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    public final List<a> a(String str, int i2, boolean z, List<CampaignEx> list, boolean z2) {
        long j2;
        Iterator<Map.Entry<String, a>> it;
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            return mVar.a(list, z2);
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.f16984i;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i3 = 0;
                    while (i3 < this.f16984i.size()) {
                        Map<String, a> map = this.f16984i.get(i3);
                        Iterator<Map.Entry<String, a>> it2 = map.entrySet().iterator();
                        while (it2.hasNext()) {
                            a value = it2.next().getValue();
                            if (value != null && value.k() != null) {
                                CampaignEx k2 = value.k();
                                boolean z3 = false;
                                for (CampaignEx campaignEx : list) {
                                    if (k2 != null && campaignEx != null && !TextUtils.isEmpty(k2.getRequestId()) && !TextUtils.isEmpty(campaignEx.getRequestId()) && k2.getId().equals(campaignEx.getId()) && k2.getRequestId().equals(campaignEx.getRequestId())) {
                                        if (!TextUtils.isEmpty(campaignEx.getLocalRequestId())) {
                                            k2.setLocalRequestId(campaignEx.getLocalRequestId());
                                        }
                                        if (!TextUtils.isEmpty(campaignEx.getNLRid())) {
                                            k2.setNLRid(campaignEx.getNLRid());
                                        }
                                        z3 = true;
                                    }
                                }
                                if (z3 && ((!z || k2.isBidCampaign()) && (z || !k2.isBidCampaign()))) {
                                    String str2 = k2.getendcard_url();
                                    String videoUrlEncode = k2.getVideoUrlEncode();
                                    String str3 = "";
                                    if (k2 != null && k2.getRewardTemplateMode() != null) {
                                        str3 = k2.getRewardTemplateMode().e();
                                    }
                                    k2.getRewardTemplateMode();
                                    it = it2;
                                    if (i2 == 94 || i2 == 287) {
                                        if (TextUtils.isEmpty(str3) || str3.contains(CampaignEx.KEY_IS_CMPT_ENTRY) || a(i2, k2, str3)) {
                                            if (b(str2, k2)) {
                                                if (value.f()) {
                                                    value.q();
                                                } else if (ak.a(videoUrlEncode)) {
                                                    arrayList.add(value);
                                                } else if (a(value, b(k2), z2)) {
                                                    arrayList.add(value);
                                                }
                                            }
                                        }
                                        j2 = currentTimeMillis;
                                        it2 = it;
                                        currentTimeMillis = j2;
                                    }
                                    boolean isEmpty = TextUtils.isEmpty(value.p());
                                    int j3 = value.j();
                                    if (j3 == 5) {
                                        if (value.f()) {
                                            value.q();
                                            this.f16984i.remove(map);
                                            i3--;
                                            it2 = it;
                                        } else {
                                            if (!isEmpty) {
                                                value.a(0, 0);
                                                if (i2 == 95) {
                                                    arrayList.add(value);
                                                }
                                            } else {
                                                if (!a(str2, k2)) {
                                                    return null;
                                                }
                                                arrayList.add(value);
                                            }
                                            j2 = currentTimeMillis;
                                            it2 = it;
                                            currentTimeMillis = j2;
                                        }
                                    } else {
                                        if (ac.a().a("u_n_c_e_d", true)) {
                                            j2 = currentTimeMillis;
                                        } else {
                                            long g2 = value.g();
                                            if (value.j() == 1) {
                                                j2 = currentTimeMillis;
                                                if (currentTimeMillis - g2 > this.f16987l * 1000) {
                                                    value.b("download timeout");
                                                    value.r();
                                                    this.f16984i.remove(map);
                                                    i3--;
                                                    if (i2 != 1) {
                                                        if (i2 == 94) {
                                                        }
                                                    }
                                                    it2 = it;
                                                    currentTimeMillis = j2;
                                                }
                                            } else {
                                                j2 = currentTimeMillis;
                                            }
                                            if (j3 == 4 || j3 == 2) {
                                                this.f16984i.remove(map);
                                                value.r();
                                                i3--;
                                                it2 = it;
                                                currentTimeMillis = j2;
                                            }
                                        }
                                        if (j3 == 1) {
                                            if (!value.f()) {
                                                if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY && a(value, b(k2), z2) && a(str2, k2)) {
                                                    arrayList.add(value);
                                                }
                                            }
                                            it2 = it;
                                            currentTimeMillis = j2;
                                        }
                                        if ((i2 == 94 || i2 == 287) && a(value, b(k2), z2) && a(str2, k2)) {
                                            arrayList.add(value);
                                        }
                                        it2 = it;
                                        currentTimeMillis = j2;
                                    }
                                }
                            }
                            j2 = currentTimeMillis;
                            it = it2;
                            it2 = it;
                            currentTimeMillis = j2;
                        }
                        i3++;
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
            }
        }
        return arrayList;
    }

    public final boolean a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = list.get(i2);
            if (campaignEx == null || !a(new a(com.mbridge.msdk.foundation.controller.b.d().g(), campaignEx, str, this.f16990o), b(campaignEx), false) || !a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    private int b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return e(campaignEx);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01ea A[Catch: all -> 0x0285, Exception -> 0x0287, TryCatch #1 {Exception -> 0x0287, blocks: (B:12:0x001b, B:16:0x0027, B:20:0x006f, B:21:0x0074, B:23:0x007c, B:24:0x008c, B:26:0x0092, B:28:0x00a0, B:30:0x00a8, B:31:0x00b2, B:33:0x00b8, B:42:0x00d6, B:51:0x00de, B:55:0x00e6, B:57:0x00f2, B:59:0x00f8, B:60:0x0100, B:64:0x0151, B:66:0x0163, B:73:0x0174, B:92:0x017a, B:77:0x0190, B:85:0x019a, B:96:0x01a6, B:98:0x01b3, B:100:0x01bd, B:102:0x01ca, B:108:0x01e4, B:110:0x01ea, B:112:0x01f0, B:117:0x0203, B:123:0x0216, B:126:0x0222, B:129:0x022a, B:131:0x022e, B:133:0x0238, B:138:0x0240, B:141:0x024a, B:143:0x0254, B:149:0x010d, B:151:0x0113, B:153:0x011d, B:157:0x0126, B:159:0x012c, B:172:0x0132, B:161:0x013d, B:163:0x0145, B:184:0x0035, B:186:0x0041, B:189:0x0059, B:190:0x027b, B:195:0x004b), top: B:11:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0203 A[Catch: all -> 0x0285, Exception -> 0x0287, TRY_ENTER, TryCatch #1 {Exception -> 0x0287, blocks: (B:12:0x001b, B:16:0x0027, B:20:0x006f, B:21:0x0074, B:23:0x007c, B:24:0x008c, B:26:0x0092, B:28:0x00a0, B:30:0x00a8, B:31:0x00b2, B:33:0x00b8, B:42:0x00d6, B:51:0x00de, B:55:0x00e6, B:57:0x00f2, B:59:0x00f8, B:60:0x0100, B:64:0x0151, B:66:0x0163, B:73:0x0174, B:92:0x017a, B:77:0x0190, B:85:0x019a, B:96:0x01a6, B:98:0x01b3, B:100:0x01bd, B:102:0x01ca, B:108:0x01e4, B:110:0x01ea, B:112:0x01f0, B:117:0x0203, B:123:0x0216, B:126:0x0222, B:129:0x022a, B:131:0x022e, B:133:0x0238, B:138:0x0240, B:141:0x024a, B:143:0x0254, B:149:0x010d, B:151:0x0113, B:153:0x011d, B:157:0x0126, B:159:0x012c, B:172:0x0132, B:161:0x013d, B:163:0x0145, B:184:0x0035, B:186:0x0041, B:189:0x0059, B:190:0x027b, B:195:0x004b), top: B:11:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[Catch: all -> 0x0285, Exception -> 0x0287, TryCatch #1 {Exception -> 0x0287, blocks: (B:12:0x001b, B:16:0x0027, B:20:0x006f, B:21:0x0074, B:23:0x007c, B:24:0x008c, B:26:0x0092, B:28:0x00a0, B:30:0x00a8, B:31:0x00b2, B:33:0x00b8, B:42:0x00d6, B:51:0x00de, B:55:0x00e6, B:57:0x00f2, B:59:0x00f8, B:60:0x0100, B:64:0x0151, B:66:0x0163, B:73:0x0174, B:92:0x017a, B:77:0x0190, B:85:0x019a, B:96:0x01a6, B:98:0x01b3, B:100:0x01bd, B:102:0x01ca, B:108:0x01e4, B:110:0x01ea, B:112:0x01f0, B:117:0x0203, B:123:0x0216, B:126:0x0222, B:129:0x022a, B:131:0x022e, B:133:0x0238, B:138:0x0240, B:141:0x024a, B:143:0x0254, B:149:0x010d, B:151:0x0113, B:153:0x011d, B:157:0x0126, B:159:0x012c, B:172:0x0132, B:161:0x013d, B:163:0x0145, B:184:0x0035, B:186:0x0041, B:189:0x0059, B:190:0x027b, B:195:0x004b), top: B:11:0x001b, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.videocommon.download.a a(int r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.n.a(int, boolean):com.mbridge.msdk.videocommon.download.a");
    }

    public static boolean a(a aVar, int i2) {
        long l2 = aVar.l();
        long i3 = aVar.i();
        if (TextUtils.isEmpty(aVar.e())) {
            aa.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i2 == 0) {
            if (aVar.k() != null && !TextUtils.isEmpty(aVar.k().getVideoUrlEncode())) {
                return true;
            }
        } else if (i3 > 0 && l2 * 100 >= i3 * i2) {
            if (i2 != 100 || aVar.j() == 5) {
                return true;
            }
            aVar.r();
            return false;
        }
        return false;
    }

    private static boolean a(a aVar, int i2, boolean z) {
        long l2 = aVar.l();
        long i3 = aVar.i();
        if (TextUtils.isEmpty(aVar.e())) {
            aa.a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx k2 = aVar.k();
        if (k2 != null) {
            if (k2.getRsIgnoreCheckRule() != null && k2.getRsIgnoreCheckRule().size() > 0 && k2.getRsIgnoreCheckRule().contains(0)) {
                aa.b("UnitCacheCtroller", "Is not check video download status");
                return true;
            }
            if (k2.getIsTimeoutCheckVideoStatus() == 1 && k2.getVideoCheckType() == 1) {
                return true;
            }
            if (z && k2.getVideoCheckType() == 1) {
                if (i2 == 0) {
                    return true;
                }
                if ((i3 != 0 || l2 != 0) && l2 >= (i2 / 100) * i3) {
                    k2.setIsTimeoutCheckVideoStatus(1);
                    return true;
                }
            }
        }
        return a(aVar, i2);
    }

    private boolean a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return (campaignEx.isDynamicView() && !af.j(str)) || ak.a(str) || b(str, campaignEx);
            }
            aa.b("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } catch (Throwable th) {
            aa.b("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    private boolean b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !c(campaignEx)) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
            return ak.b(g.a().b(str)) || ak.b(h.a.f16951a.b(str));
        }
        aa.b("UnitCacheCtroller", "Is not check endCard download status : " + str);
        return true;
    }

    private boolean a(int i2, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) {
            return (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0 && g.a().b(str) == null) ? false : true;
        }
        aa.b("UnitCacheCtroller", "Is not check template download status");
        return true;
    }

    public final a b(int i2, boolean z) {
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            return mVar.c();
        }
        try {
            return a(i2, z);
        } catch (Throwable th) {
            aa.b("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    public final a a(String str) {
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            return mVar.a(str);
        }
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList = this.f16984i;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                Iterator<Map<String, a>> it = this.f16984i.iterator();
                while (it.hasNext()) {
                    Map<String, a> next = it.next();
                    if (next != null && next.containsKey(str)) {
                        return next.get(str);
                    }
                }
            } catch (Throwable unused) {
                aa.d("UnitCacheCtroller", "failed to get campaignTast by cid");
            }
            return null;
        }
    }

    private boolean a(CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList) {
        try {
            Iterator<Map<String, a>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Map<String, a> next = it.next();
                if (next != null) {
                    Iterator<Map.Entry<String, a>> it2 = next.entrySet().iterator();
                    while (it2.hasNext()) {
                        if (it2.next().getValue().j() == 1) {
                            return true;
                        }
                    }
                }
            }
            return false;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:136:0x003e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:139:0x003e A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x012f  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00db A[Catch: all -> 0x0225, TryCatch #0 {, blocks: (B:12:0x0016, B:14:0x001f, B:15:0x0021, B:16:0x0027, B:18:0x002d, B:21:0x0036, B:22:0x003e, B:24:0x0044, B:27:0x0054, B:30:0x005b, B:32:0x0061, B:33:0x0063, B:36:0x006f, B:37:0x007f, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a0, B:49:0x00b5, B:51:0x00b9, B:52:0x00cd, B:54:0x00d1, B:55:0x00d7, B:57:0x00db, B:59:0x00df, B:60:0x00f3, B:62:0x00f7, B:63:0x0125, B:65:0x012a, B:66:0x0130, B:68:0x0163, B:70:0x0167, B:73:0x016f, B:74:0x0176, B:76:0x017a, B:78:0x0180, B:82:0x0191, B:84:0x019d, B:85:0x01cb, B:88:0x01c2, B:93:0x01d7, B:99:0x01e0, B:101:0x01eb, B:104:0x01ef, B:107:0x01f3, B:110:0x01f9, B:123:0x0204, B:128:0x020c, B:113:0x0211, B:118:0x021e, B:121:0x021b, B:142:0x00fc, B:144:0x0100, B:147:0x0115, B:149:0x011b, B:151:0x011f, B:165:0x0223), top: B:11:0x0016, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x012a A[Catch: all -> 0x0225, TryCatch #0 {, blocks: (B:12:0x0016, B:14:0x001f, B:15:0x0021, B:16:0x0027, B:18:0x002d, B:21:0x0036, B:22:0x003e, B:24:0x0044, B:27:0x0054, B:30:0x005b, B:32:0x0061, B:33:0x0063, B:36:0x006f, B:37:0x007f, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a0, B:49:0x00b5, B:51:0x00b9, B:52:0x00cd, B:54:0x00d1, B:55:0x00d7, B:57:0x00db, B:59:0x00df, B:60:0x00f3, B:62:0x00f7, B:63:0x0125, B:65:0x012a, B:66:0x0130, B:68:0x0163, B:70:0x0167, B:73:0x016f, B:74:0x0176, B:76:0x017a, B:78:0x0180, B:82:0x0191, B:84:0x019d, B:85:0x01cb, B:88:0x01c2, B:93:0x01d7, B:99:0x01e0, B:101:0x01eb, B:104:0x01ef, B:107:0x01f3, B:110:0x01f9, B:123:0x0204, B:128:0x020c, B:113:0x0211, B:118:0x021e, B:121:0x021b, B:142:0x00fc, B:144:0x0100, B:147:0x0115, B:149:0x011b, B:151:0x011f, B:165:0x0223), top: B:11:0x0016, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0163 A[Catch: all -> 0x0225, TryCatch #0 {, blocks: (B:12:0x0016, B:14:0x001f, B:15:0x0021, B:16:0x0027, B:18:0x002d, B:21:0x0036, B:22:0x003e, B:24:0x0044, B:27:0x0054, B:30:0x005b, B:32:0x0061, B:33:0x0063, B:36:0x006f, B:37:0x007f, B:39:0x0090, B:41:0x0094, B:42:0x009c, B:43:0x00a0, B:49:0x00b5, B:51:0x00b9, B:52:0x00cd, B:54:0x00d1, B:55:0x00d7, B:57:0x00db, B:59:0x00df, B:60:0x00f3, B:62:0x00f7, B:63:0x0125, B:65:0x012a, B:66:0x0130, B:68:0x0163, B:70:0x0167, B:73:0x016f, B:74:0x0176, B:76:0x017a, B:78:0x0180, B:82:0x0191, B:84:0x019d, B:85:0x01cb, B:88:0x01c2, B:93:0x01d7, B:99:0x01e0, B:101:0x01eb, B:104:0x01ef, B:107:0x01f3, B:110:0x01f9, B:123:0x0204, B:128:0x020c, B:113:0x0211, B:118:0x021e, B:121:0x021b, B:142:0x00fc, B:144:0x0100, B:147:0x0115, B:149:0x011b, B:151:0x011f, B:165:0x0223), top: B:11:0x0016, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01d4 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01e0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void a() {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.n.a():void");
    }

    public final void b() {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        if ((!this.f16993r || this.f16992q == null) && (copyOnWriteArrayList = this.f16984i) != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    Iterator<Map<String, a>> it = this.f16984i.iterator();
                    while (it.hasNext()) {
                        Map<String, a> next = it.next();
                        if (next != null) {
                            Iterator<Map.Entry<String, a>> it2 = next.entrySet().iterator();
                            while (it2.hasNext()) {
                                a value = it2.next().getValue();
                                if (value != null && value.j() == 1) {
                                    value.b("playing and stop download");
                                    value.r();
                                    this.f16984i.remove(next);
                                    return;
                                }
                            }
                        }
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }

    public final CopyOnWriteArrayList<Map<String, a>> c() {
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            return mVar.d();
        }
        return this.f16984i;
    }

    private boolean c(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return false;
        }
        try {
            return campaignEx.getPlayable_ads_without_video() == 2;
        } catch (Throwable th) {
            if (!MBridgeConstans.DEBUG) {
                return false;
            }
            th.printStackTrace();
            return false;
        }
    }

    private int d(CampaignEx campaignEx) {
        try {
            com.mbridge.msdk.c.h hVar = this.f16976a;
            if (hVar != null) {
                return hVar.f();
            }
            return 100;
        } catch (Exception unused) {
            return 100;
        }
    }

    public final void b(String str) {
        CopyOnWriteArrayList<Map<String, a>> copyOnWriteArrayList;
        m mVar;
        if (this.f16993r && (mVar = this.f16992q) != null) {
            mVar.b(str);
            return;
        }
        try {
            synchronized (this.f16984i) {
                if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.f16984i) != null && copyOnWriteArrayList.size() > 0) {
                    Iterator<Map<String, a>> it = this.f16984i.iterator();
                    while (it.hasNext()) {
                        Map<String, a> next = it.next();
                        if (next != null) {
                            for (Map.Entry<String, a> entry : next.entrySet()) {
                                if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                    this.f16984i.remove(next);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    private int e(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.f16977b == null) {
                    this.f16977b = com.mbridge.msdk.c.f.a().c(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16988m);
                }
                return this.f16977b.f();
            }
            if (campaignEx.getAdType() == 42) {
                return d(null);
            }
            if (this.f16989n == null) {
                this.f16989n = com.mbridge.msdk.videocommon.d.b.a().a(com.mbridge.msdk.foundation.controller.b.d().h(), this.f16988m, false);
            }
            return this.f16989n.r();
        } catch (Throwable th) {
            aa.b("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }
}
