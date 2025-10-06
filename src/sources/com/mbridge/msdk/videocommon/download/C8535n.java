package com.mbridge.msdk.videocommon.download;

import android.content.Context;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7717af;
import com.mbridge.msdk.foundation.tools.C7722ak;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p312c.C7356h;
import com.mbridge.msdk.videocommon.download.C8529h;
import com.mbridge.msdk.videocommon.download.C8533l;
import com.mbridge.msdk.videocommon.listener.InterfaceC8536a;
import com.mbridge.msdk.videocommon.p423d.C8519a;
import com.mbridge.msdk.videocommon.p423d.C8520b;
import com.mbridge.msdk.videocommon.p423d.C8521c;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;

/* compiled from: UnitCacheCtroller.java */
/* renamed from: com.mbridge.msdk.videocommon.download.n */
/* loaded from: classes4.dex */
public final class C8535n {

    /* renamed from: e */
    private InterfaceC8536a f24544e;

    /* renamed from: g */
    private ConcurrentHashMap<String, InterfaceC8536a> f24546g;

    /* renamed from: j */
    private Context f24549j;

    /* renamed from: k */
    private ExecutorService f24550k;

    /* renamed from: m */
    private String f24552m;

    /* renamed from: n */
    private C8521c f24553n;

    /* renamed from: p */
    private int f24555p;

    /* renamed from: q */
    private C8534m f24556q;

    /* renamed from: r */
    private boolean f24557r;

    /* renamed from: c */
    private List<CampaignEx> f24542c = new ArrayList();

    /* renamed from: d */
    private boolean f24543d = true;

    /* renamed from: f */
    private String f24545f = "";

    /* renamed from: h */
    private InterfaceC8525d f24547h = new InterfaceC8525d() { // from class: com.mbridge.msdk.videocommon.download.n.1
        @Override // com.mbridge.msdk.videocommon.download.InterfaceC8525d
        /* renamed from: a */
        public final void mo28930a(long j2, int i2) {
            if (i2 == 5 || i2 == 4) {
                C8535n.this.f24543d = true;
                C8535n.this.m29007a();
            }
            if (i2 == 2) {
                C8535n.this.f24543d = true;
            }
        }
    };

    /* renamed from: i */
    private CopyOnWriteArrayList<Map<String, C8522a>> f24548i = new CopyOnWriteArrayList<>();

    /* renamed from: l */
    private long f24551l = 3600;

    /* renamed from: o */
    private int f24554o = 1;

    /* renamed from: a */
    C7356h f24540a = null;

    /* renamed from: b */
    C7356h f24541b = null;

    public C8535n(Context context, List<CampaignEx> list, ExecutorService executorService, String str, int i2) {
        this.f24555p = 1;
        try {
            boolean m28963a = C8533l.a.f24528a.m28963a(i2);
            this.f24557r = m28963a;
            if (m28963a) {
                this.f24552m = str;
                this.f24555p = i2;
                this.f24556q = new C8534m(list, str, i2);
                return;
            }
        } catch (Exception unused) {
            this.f24556q = null;
            this.f24557r = false;
        }
        this.f24549j = C7535b.m25216d().m25238g();
        List<CampaignEx> list2 = this.f24542c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        this.f24550k = executorService;
        this.f24552m = str;
        this.f24555p = i2;
        m28997b(this.f24542c);
    }

    public C8535n(Context context, CampaignEx campaignEx, ExecutorService executorService, String str, int i2) {
        this.f24555p = 1;
        try {
            boolean m28963a = C8533l.a.f24528a.m28963a(i2);
            this.f24557r = m28963a;
            if (m28963a) {
                this.f24552m = str;
                this.f24555p = i2;
                this.f24556q = new C8534m(campaignEx, str, i2);
                return;
            }
        } catch (Exception unused) {
            this.f24556q = null;
            this.f24557r = false;
        }
        this.f24549j = C7535b.m25216d().m25238g();
        List<CampaignEx> list = this.f24542c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        this.f24550k = executorService;
        this.f24552m = str;
        this.f24555p = i2;
        m28997b(this.f24542c);
    }

    /* renamed from: a */
    public final void m29009a(InterfaceC8536a interfaceC8536a) {
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            c8534m.m28981a(interfaceC8536a);
        } else {
            this.f24544e = interfaceC8536a;
        }
    }

    /* renamed from: a */
    public final void m29010a(String str, InterfaceC8536a interfaceC8536a) {
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            c8534m.m28982a(str, interfaceC8536a);
            return;
        }
        if (this.f24546g == null) {
            this.f24546g = new ConcurrentHashMap<>();
        }
        if (interfaceC8536a == null || TextUtils.isEmpty(str)) {
            return;
        }
        this.f24546g.put(str, interfaceC8536a);
    }

    /* renamed from: a */
    public final void m29011a(List<CampaignEx> list) {
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            c8534m.m28983a(list);
            return;
        }
        List<CampaignEx> list2 = this.f24542c;
        if (list2 != null && list != null) {
            list2.addAll(list);
        }
        m28997b(this.f24542c);
    }

    /* renamed from: a */
    public final void m29008a(CampaignEx campaignEx) {
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            c8534m.m28980a(campaignEx);
            return;
        }
        List<CampaignEx> list = this.f24542c;
        if (list != null && campaignEx != null) {
            list.add(campaignEx);
        }
        m28997b(this.f24542c);
    }

    /* renamed from: b */
    private void m28997b(List<CampaignEx> list) {
        CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList;
        boolean z;
        if (list == null || list.size() == 0) {
            return;
        }
        if (list.get(0) != null) {
            this.f24545f = list.get(0).getCurrentLRid();
        }
        m29003e();
        m29001d();
        int i2 = this.f24555p;
        if (i2 == 1) {
            try {
                if (!TextUtils.isEmpty(this.f24552m)) {
                    C7356h m24399e = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f24552m);
                    this.f24540a = m24399e;
                    if (m24399e == null) {
                        this.f24540a = C7356h.m24420d(this.f24552m);
                    }
                    C7356h c7356h = this.f24540a;
                    if (c7356h != null) {
                        this.f24551l = c7356h.m24437i();
                        this.f24554o = this.f24540a.m24439k();
                    }
                }
            } catch (Exception unused) {
                C7712aa.m26198d("UnitCacheCtroller", "make sure your had put native video jar into your project");
                return;
            }
        } else {
            if (i2 != 287) {
                if (i2 == 298) {
                    C7356h m24401f = C7354f.m24384a().m24401f(C7535b.m25216d().m25239h(), this.f24552m);
                    this.f24541b = m24401f;
                    if (m24401f == null) {
                        this.f24541b = C7354f.m24384a().m24397d(C7535b.m25216d().m25239h(), this.f24552m);
                    }
                    C7356h c7356h2 = this.f24541b;
                    if (c7356h2 != null) {
                        this.f24551l = c7356h2.m24437i();
                        this.f24554o = this.f24541b.m24439k();
                    }
                } else if (i2 != 94) {
                    if (i2 == 95) {
                        try {
                            if (!TextUtils.isEmpty(this.f24552m)) {
                                C7356h m24399e2 = C7354f.m24384a().m24399e(C7535b.m25216d().m25239h(), this.f24552m);
                                if (m24399e2 == null) {
                                    m24399e2 = C7356h.m24421e(this.f24552m);
                                }
                                if (m24399e2 != null) {
                                    this.f24551l = m24399e2.m24437i();
                                    this.f24554o = m24399e2.m24439k();
                                }
                            }
                        } catch (Exception unused2) {
                            C7712aa.m26198d("UnitCacheCtroller", "make sure your had put feeds jar into your project");
                            return;
                        }
                    }
                }
            }
            try {
                Class.forName("com.mbridge.msdk.videocommon.d.a");
                C8519a m28768b = C8520b.m28756a().m28768b();
                if (m28768b == null) {
                    C8520b.m28756a().m28771c();
                }
                if (m28768b != null) {
                    this.f24551l = m28768b.m28750g();
                }
                if (!TextUtils.isEmpty(this.f24552m)) {
                    this.f24553n = C8520b.m28756a().m28762a(C7535b.m25216d().m25239h(), this.f24552m);
                }
                C8521c c8521c = this.f24553n;
                if (c8521c != null) {
                    this.f24554o = c8521c.m28834w();
                }
            } catch (Exception unused3) {
                C7712aa.m26198d("UnitCacheCtroller", "make sure your had put reward jar into your project");
                return;
            }
        }
        for (int i3 = 0; i3 < list.size(); i3++) {
            CampaignEx campaignEx = list.get(i3);
            if (campaignEx != null) {
                int i4 = this.f24555p;
                String str = (i4 == 94 || i4 == 287) ? campaignEx.getRequestId() + campaignEx.getId() + campaignEx.getVideoUrlEncode() : campaignEx.getId() + campaignEx.getVideoUrlEncode() + campaignEx.getBidToken();
                if ((m28999c(campaignEx) || !TextUtils.isEmpty(campaignEx.getVideoUrlEncode())) && (copyOnWriteArrayList = this.f24548i) != null) {
                    synchronized (copyOnWriteArrayList) {
                        int i5 = 0;
                        while (true) {
                            try {
                                if (i5 >= this.f24548i.size()) {
                                    z = false;
                                    break;
                                }
                                Map<String, C8522a> map = this.f24548i.get(i5);
                                if (map != null && map.containsKey(str)) {
                                    C8522a c8522a = map.get(str);
                                    c8522a.m28880a(campaignEx);
                                    c8522a.m28877a(this.f24554o);
                                    c8522a.m28899e(false);
                                    map.remove(str);
                                    map.put(str, c8522a);
                                    this.f24548i.set(i5, map);
                                    z = true;
                                    break;
                                }
                                i5++;
                            } catch (Throwable unused4) {
                            }
                        }
                        if (!z) {
                            C8522a c8522a2 = new C8522a(this.f24549j, campaignEx, this.f24552m, this.f24554o);
                            c8522a2.m28877a(this.f24554o);
                            c8522a2.m28894d(this.f24555p);
                            HashMap hashMap = new HashMap();
                            hashMap.put(str, c8522a2);
                            this.f24548i.add(hashMap);
                        }
                    }
                }
            }
        }
        List<CampaignEx> list2 = this.f24542c;
        if (list2 == null || list2.size() <= 0) {
            return;
        }
        this.f24542c.clear();
    }

    /* renamed from: d */
    private void m29001d() {
        CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList;
        if ((this.f24557r && this.f24556q != null) || C7714ac.m26204a().m26215a("u_n_c_e_d", true) || (copyOnWriteArrayList = this.f24548i) == null) {
            return;
        }
        try {
            synchronized (copyOnWriteArrayList) {
                long currentTimeMillis = System.currentTimeMillis();
                int i2 = 0;
                while (i2 < this.f24548i.size()) {
                    Map<String, C8522a> map = this.f24548i.get(i2);
                    Iterator<Map.Entry<String, C8522a>> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        C8522a value = it.next().getValue();
                        if (value != null) {
                            if (currentTimeMillis - value.m28902g() > this.f24551l * 1000 && value.m28905j() == 1) {
                                value.m28888b("download timeout");
                                value.m28877a(this.f24554o);
                                value.m28913r();
                                this.f24548i.remove(map);
                                i2--;
                            }
                            if (value.m28905j() != 1 && value.m28905j() != 5 && value.m28905j() != 0) {
                                value.m28913r();
                                this.f24548i.remove(map);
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

    /* renamed from: e */
    private void m29003e() {
        CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList = this.f24548i;
        if (copyOnWriteArrayList != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    int i2 = 0;
                    while (i2 < this.f24548i.size()) {
                        Map<String, C8522a> map = this.f24548i.get(i2);
                        Iterator<Map.Entry<String, C8522a>> it = map.entrySet().iterator();
                        while (it.hasNext()) {
                            C8522a value = it.next().getValue();
                            if (value != null && value.m28906k() != null && value.m28901f()) {
                                value.m28912q();
                                this.f24548i.remove(map);
                                i2--;
                            }
                        }
                        i2++;
                    }
                }
            } catch (Throwable unused) {
                C7712aa.m26198d("UnitCacheCtroller", "cleanDisplayTask ERROR");
            }
        }
    }

    /* renamed from: a */
    public final List<C8522a> m29006a(String str, int i2, boolean z, List<CampaignEx> list, boolean z2) {
        long j2;
        Iterator<Map.Entry<String, C8522a>> it;
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            return c8534m.m28978a(list, z2);
        }
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList = this.f24548i;
        if (copyOnWriteArrayList != null) {
            synchronized (copyOnWriteArrayList) {
                try {
                    long currentTimeMillis = System.currentTimeMillis();
                    int i3 = 0;
                    while (i3 < this.f24548i.size()) {
                        Map<String, C8522a> map = this.f24548i.get(i3);
                        Iterator<Map.Entry<String, C8522a>> it2 = map.entrySet().iterator();
                        while (it2.hasNext()) {
                            C8522a value = it2.next().getValue();
                            if (value != null && value.m28906k() != null) {
                                CampaignEx m28906k = value.m28906k();
                                boolean z3 = false;
                                for (CampaignEx campaignEx : list) {
                                    if (m28906k != null && campaignEx != null && !TextUtils.isEmpty(m28906k.getRequestId()) && !TextUtils.isEmpty(campaignEx.getRequestId()) && m28906k.getId().equals(campaignEx.getId()) && m28906k.getRequestId().equals(campaignEx.getRequestId())) {
                                        if (!TextUtils.isEmpty(campaignEx.getLocalRequestId())) {
                                            m28906k.setLocalRequestId(campaignEx.getLocalRequestId());
                                        }
                                        if (!TextUtils.isEmpty(campaignEx.getNLRid())) {
                                            m28906k.setNLRid(campaignEx.getNLRid());
                                        }
                                        z3 = true;
                                    }
                                }
                                if (z3 && ((!z || m28906k.isBidCampaign()) && (z || !m28906k.isBidCampaign()))) {
                                    String str2 = m28906k.getendcard_url();
                                    String videoUrlEncode = m28906k.getVideoUrlEncode();
                                    String str3 = "";
                                    if (m28906k != null && m28906k.getRewardTemplateMode() != null) {
                                        str3 = m28906k.getRewardTemplateMode().m25412e();
                                    }
                                    m28906k.getRewardTemplateMode();
                                    it = it2;
                                    if (i2 == 94 || i2 == 287) {
                                        if (TextUtils.isEmpty(str3) || str3.contains(CampaignEx.KEY_IS_CMPT_ENTRY) || m28989a(i2, m28906k, str3)) {
                                            if (m28998b(str2, m28906k)) {
                                                if (value.m28901f()) {
                                                    value.m28912q();
                                                } else if (C7722ak.m26317a(videoUrlEncode)) {
                                                    arrayList.add(value);
                                                } else if (m28991a(value, m28995b(m28906k), z2)) {
                                                    arrayList.add(value);
                                                }
                                            }
                                        }
                                        j2 = currentTimeMillis;
                                        it2 = it;
                                        currentTimeMillis = j2;
                                    }
                                    boolean isEmpty = TextUtils.isEmpty(value.m28911p());
                                    int m28905j = value.m28905j();
                                    if (m28905j == 5) {
                                        if (value.m28901f()) {
                                            value.m28912q();
                                            this.f24548i.remove(map);
                                            i3--;
                                            it2 = it;
                                        } else {
                                            if (!isEmpty) {
                                                value.m28878a(0, 0);
                                                if (i2 == 95) {
                                                    arrayList.add(value);
                                                }
                                            } else {
                                                if (!m28993a(str2, m28906k)) {
                                                    return null;
                                                }
                                                arrayList.add(value);
                                            }
                                            j2 = currentTimeMillis;
                                            it2 = it;
                                            currentTimeMillis = j2;
                                        }
                                    } else {
                                        if (C7714ac.m26204a().m26215a("u_n_c_e_d", true)) {
                                            j2 = currentTimeMillis;
                                        } else {
                                            long m28902g = value.m28902g();
                                            if (value.m28905j() == 1) {
                                                j2 = currentTimeMillis;
                                                if (currentTimeMillis - m28902g > this.f24551l * 1000) {
                                                    value.m28888b("download timeout");
                                                    value.m28913r();
                                                    this.f24548i.remove(map);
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
                                            if (m28905j == 4 || m28905j == 2) {
                                                this.f24548i.remove(map);
                                                value.m28913r();
                                                i3--;
                                                it2 = it;
                                                currentTimeMillis = j2;
                                            }
                                        }
                                        if (m28905j == 1) {
                                            if (!value.m28901f()) {
                                                if (!MBridgeConstans.IS_DOWANLOAD_FINSH_PLAY && m28991a(value, m28995b(m28906k), z2) && m28993a(str2, m28906k)) {
                                                    arrayList.add(value);
                                                }
                                            }
                                            it2 = it;
                                            currentTimeMillis = j2;
                                        }
                                        if ((i2 == 94 || i2 == 287) && m28991a(value, m28995b(m28906k), z2) && m28993a(str2, m28906k)) {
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

    /* renamed from: a */
    public final boolean m29012a(List<CampaignEx> list, String str) {
        if (list == null || list.size() == 0) {
            return false;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            CampaignEx campaignEx = list.get(i2);
            if (campaignEx == null || !m28991a(new C8522a(C7535b.m25216d().m25238g(), campaignEx, str, this.f24554o), m28995b(campaignEx), false) || !m28993a(campaignEx.getendcard_url(), campaignEx)) {
                return false;
            }
        }
        return true;
    }

    /* renamed from: b */
    private int m28995b(CampaignEx campaignEx) {
        if (campaignEx == null) {
            return -1;
        }
        if (campaignEx.getReady_rate() != -1) {
            return campaignEx.getReady_rate();
        }
        return m29002e(campaignEx);
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x01ea A[Catch: all -> 0x0285, Exception -> 0x0287, TryCatch #1 {Exception -> 0x0287, blocks: (B:12:0x001b, B:16:0x0027, B:20:0x006f, B:21:0x0074, B:23:0x007c, B:24:0x008c, B:26:0x0092, B:28:0x00a0, B:30:0x00a8, B:31:0x00b2, B:33:0x00b8, B:42:0x00d6, B:51:0x00de, B:55:0x00e6, B:57:0x00f2, B:59:0x00f8, B:60:0x0100, B:64:0x0151, B:66:0x0163, B:73:0x0174, B:92:0x017a, B:77:0x0190, B:85:0x019a, B:96:0x01a6, B:98:0x01b3, B:100:0x01bd, B:102:0x01ca, B:108:0x01e4, B:110:0x01ea, B:112:0x01f0, B:117:0x0203, B:123:0x0216, B:126:0x0222, B:129:0x022a, B:131:0x022e, B:133:0x0238, B:138:0x0240, B:141:0x024a, B:143:0x0254, B:149:0x010d, B:151:0x0113, B:153:0x011d, B:157:0x0126, B:159:0x012c, B:172:0x0132, B:161:0x013d, B:163:0x0145, B:184:0x0035, B:186:0x0041, B:189:0x0059, B:190:0x027b, B:195:0x004b), top: B:11:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0203 A[Catch: all -> 0x0285, Exception -> 0x0287, TRY_ENTER, TryCatch #1 {Exception -> 0x0287, blocks: (B:12:0x001b, B:16:0x0027, B:20:0x006f, B:21:0x0074, B:23:0x007c, B:24:0x008c, B:26:0x0092, B:28:0x00a0, B:30:0x00a8, B:31:0x00b2, B:33:0x00b8, B:42:0x00d6, B:51:0x00de, B:55:0x00e6, B:57:0x00f2, B:59:0x00f8, B:60:0x0100, B:64:0x0151, B:66:0x0163, B:73:0x0174, B:92:0x017a, B:77:0x0190, B:85:0x019a, B:96:0x01a6, B:98:0x01b3, B:100:0x01bd, B:102:0x01ca, B:108:0x01e4, B:110:0x01ea, B:112:0x01f0, B:117:0x0203, B:123:0x0216, B:126:0x0222, B:129:0x022a, B:131:0x022e, B:133:0x0238, B:138:0x0240, B:141:0x024a, B:143:0x0254, B:149:0x010d, B:151:0x0113, B:153:0x011d, B:157:0x0126, B:159:0x012c, B:172:0x0132, B:161:0x013d, B:163:0x0145, B:184:0x0035, B:186:0x0041, B:189:0x0059, B:190:0x027b, B:195:0x004b), top: B:11:0x001b, outer: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007c A[Catch: all -> 0x0285, Exception -> 0x0287, TryCatch #1 {Exception -> 0x0287, blocks: (B:12:0x001b, B:16:0x0027, B:20:0x006f, B:21:0x0074, B:23:0x007c, B:24:0x008c, B:26:0x0092, B:28:0x00a0, B:30:0x00a8, B:31:0x00b2, B:33:0x00b8, B:42:0x00d6, B:51:0x00de, B:55:0x00e6, B:57:0x00f2, B:59:0x00f8, B:60:0x0100, B:64:0x0151, B:66:0x0163, B:73:0x0174, B:92:0x017a, B:77:0x0190, B:85:0x019a, B:96:0x01a6, B:98:0x01b3, B:100:0x01bd, B:102:0x01ca, B:108:0x01e4, B:110:0x01ea, B:112:0x01f0, B:117:0x0203, B:123:0x0216, B:126:0x0222, B:129:0x022a, B:131:0x022e, B:133:0x0238, B:138:0x0240, B:141:0x024a, B:143:0x0254, B:149:0x010d, B:151:0x0113, B:153:0x011d, B:157:0x0126, B:159:0x012c, B:172:0x0132, B:161:0x013d, B:163:0x0145, B:184:0x0035, B:186:0x0041, B:189:0x0059, B:190:0x027b, B:195:0x004b), top: B:11:0x001b, outer: #0 }] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.mbridge.msdk.videocommon.download.C8522a m29004a(int r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 658
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.C8535n.m29004a(int, boolean):com.mbridge.msdk.videocommon.download.a");
    }

    /* renamed from: a */
    public static boolean m28990a(C8522a c8522a, int i2) {
        long m28907l = c8522a.m28907l();
        long m28904i = c8522a.m28904i();
        if (TextUtils.isEmpty(c8522a.m28897e())) {
            C7712aa.m26192a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        if (i2 == 0) {
            if (c8522a.m28906k() != null && !TextUtils.isEmpty(c8522a.m28906k().getVideoUrlEncode())) {
                return true;
            }
        } else if (m28904i > 0 && m28907l * 100 >= m28904i * i2) {
            if (i2 != 100 || c8522a.m28905j() == 5) {
                return true;
            }
            c8522a.m28913r();
            return false;
        }
        return false;
    }

    /* renamed from: a */
    private static boolean m28991a(C8522a c8522a, int i2, boolean z) {
        long m28907l = c8522a.m28907l();
        long m28904i = c8522a.m28904i();
        if (TextUtils.isEmpty(c8522a.m28897e())) {
            C7712aa.m26192a("UnitCacheCtroller", "checkVideoDownload video done return true");
            return true;
        }
        CampaignEx m28906k = c8522a.m28906k();
        if (m28906k != null) {
            if (m28906k.getRsIgnoreCheckRule() != null && m28906k.getRsIgnoreCheckRule().size() > 0 && m28906k.getRsIgnoreCheckRule().contains(0)) {
                C7712aa.m26195b("UnitCacheCtroller", "Is not check video download status");
                return true;
            }
            if (m28906k.getIsTimeoutCheckVideoStatus() == 1 && m28906k.getVideoCheckType() == 1) {
                return true;
            }
            if (z && m28906k.getVideoCheckType() == 1) {
                if (i2 == 0) {
                    return true;
                }
                if ((m28904i != 0 || m28907l != 0) && m28907l >= (i2 / 100) * m28904i) {
                    m28906k.setIsTimeoutCheckVideoStatus(1);
                    return true;
                }
            }
        }
        return m28990a(c8522a, i2);
    }

    /* renamed from: a */
    private boolean m28993a(String str, CampaignEx campaignEx) {
        try {
            if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
                return (campaignEx.isDynamicView() && !C7717af.m26303j(str)) || C7722ak.m26317a(str) || m28998b(str, campaignEx);
            }
            C7712aa.m26195b("UnitCacheCtroller", "Is not check endCard download status : " + str);
            return true;
        } catch (Throwable th) {
            C7712aa.m26196b("UnitCacheCtroller", th.getMessage(), th);
            return false;
        }
    }

    /* renamed from: b */
    private boolean m28998b(String str, CampaignEx campaignEx) {
        if (campaignEx.isMraid() || TextUtils.isEmpty(str)) {
            return true;
        }
        if (campaignEx.getLoadTimeoutState() == 1 && !m28999c(campaignEx)) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(2)) {
            return C7722ak.m26318b(C8528g.m28933a().m28939b(str)) || C7722ak.m26318b(C8529h.a.f24515a.m28944b(str));
        }
        C7712aa.m26195b("UnitCacheCtroller", "Is not check endCard download status : " + str);
        return true;
    }

    /* renamed from: a */
    private boolean m28989a(int i2, CampaignEx campaignEx, String str) {
        if (campaignEx.isDynamicView()) {
            return true;
        }
        if (campaignEx.getRsIgnoreCheckRule() == null || campaignEx.getRsIgnoreCheckRule().size() <= 0 || !campaignEx.getRsIgnoreCheckRule().contains(1)) {
            return (!TextUtils.isEmpty(str) && campaignEx.getLoadTimeoutState() == 0 && C8528g.m28933a().m28939b(str) == null) ? false : true;
        }
        C7712aa.m26195b("UnitCacheCtroller", "Is not check template download status");
        return true;
    }

    /* renamed from: b */
    public final C8522a m29013b(int i2, boolean z) {
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            return c8534m.m28986c();
        }
        try {
            return m29004a(i2, z);
        } catch (Throwable th) {
            C7712aa.m26196b("UnitCacheCtroller", th.getMessage(), th);
            return null;
        }
    }

    /* renamed from: a */
    public final C8522a m29005a(String str) {
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            return c8534m.m28977a(str);
        }
        CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList = this.f24548i;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        synchronized (copyOnWriteArrayList) {
            try {
                Iterator<Map<String, C8522a>> it = this.f24548i.iterator();
                while (it.hasNext()) {
                    Map<String, C8522a> next = it.next();
                    if (next != null && next.containsKey(str)) {
                        return next.get(str);
                    }
                }
            } catch (Throwable unused) {
                C7712aa.m26198d("UnitCacheCtroller", "failed to get campaignTast by cid");
            }
            return null;
        }
    }

    /* renamed from: a */
    private boolean m28994a(CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList) {
        try {
            Iterator<Map<String, C8522a>> it = copyOnWriteArrayList.iterator();
            while (it.hasNext()) {
                Map<String, C8522a> next = it.next();
                if (next != null) {
                    Iterator<Map.Entry<String, C8522a>> it2 = next.entrySet().iterator();
                    while (it2.hasNext()) {
                        if (it2.next().getValue().m28905j() == 1) {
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
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m29007a() {
        /*
            Method dump skipped, instructions count: 553
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.videocommon.download.C8535n.m29007a():void");
    }

    /* renamed from: b */
    public final void m29014b() {
        CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList;
        if ((!this.f24557r || this.f24556q == null) && (copyOnWriteArrayList = this.f24548i) != null) {
            try {
                synchronized (copyOnWriteArrayList) {
                    Iterator<Map<String, C8522a>> it = this.f24548i.iterator();
                    while (it.hasNext()) {
                        Map<String, C8522a> next = it.next();
                        if (next != null) {
                            Iterator<Map.Entry<String, C8522a>> it2 = next.entrySet().iterator();
                            while (it2.hasNext()) {
                                C8522a value = it2.next().getValue();
                                if (value != null && value.m28905j() == 1) {
                                    value.m28888b("playing and stop download");
                                    value.m28913r();
                                    this.f24548i.remove(next);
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

    /* renamed from: c */
    public final CopyOnWriteArrayList<Map<String, C8522a>> m29016c() {
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            return c8534m.m28987d();
        }
        return this.f24548i;
    }

    /* renamed from: c */
    private boolean m28999c(CampaignEx campaignEx) {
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

    /* renamed from: d */
    private int m29000d(CampaignEx campaignEx) {
        try {
            C7356h c7356h = this.f24540a;
            if (c7356h != null) {
                return c7356h.m24433f();
            }
            return 100;
        } catch (Exception unused) {
            return 100;
        }
    }

    /* renamed from: b */
    public final void m29015b(String str) {
        CopyOnWriteArrayList<Map<String, C8522a>> copyOnWriteArrayList;
        C8534m c8534m;
        if (this.f24557r && (c8534m = this.f24556q) != null) {
            c8534m.m28985b(str);
            return;
        }
        try {
            synchronized (this.f24548i) {
                if (!TextUtils.isEmpty(str) && (copyOnWriteArrayList = this.f24548i) != null && copyOnWriteArrayList.size() > 0) {
                    Iterator<Map<String, C8522a>> it = this.f24548i.iterator();
                    while (it.hasNext()) {
                        Map<String, C8522a> next = it.next();
                        if (next != null) {
                            for (Map.Entry<String, C8522a> entry : next.entrySet()) {
                                if (entry != null && TextUtils.equals(entry.getKey(), str)) {
                                    this.f24548i.remove(next);
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }

    /* renamed from: e */
    private int m29002e(CampaignEx campaignEx) {
        try {
            if (campaignEx.getAdType() == 298) {
                if (this.f24541b == null) {
                    this.f24541b = C7354f.m24384a().m24395c(C7535b.m25216d().m25239h(), this.f24552m);
                }
                return this.f24541b.m24433f();
            }
            if (campaignEx.getAdType() == 42) {
                return m29000d(null);
            }
            if (this.f24553n == null) {
                this.f24553n = C8520b.m28756a().m28763a(C7535b.m25216d().m25239h(), this.f24552m, false);
            }
            return this.f24553n.m28824r();
        } catch (Throwable th) {
            C7712aa.m26196b("UnitCacheCtroller", th.getMessage(), th);
            return 100;
        }
    }
}
