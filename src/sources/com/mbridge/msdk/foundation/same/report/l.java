package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.constants.a;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.e.w;
import com.mbridge.msdk.foundation.db.BatchReportDao;
import com.mbridge.msdk.foundation.tools.aa;
import com.mbridge.msdk.foundation.tools.ac;
import com.mbridge.msdk.foundation.tools.ai;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultRenderersFactory;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Stack;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* compiled from: MBRevenueBatchReportManager.java */
/* loaded from: classes3.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    private static final String f14066a = "l";

    /* renamed from: b, reason: collision with root package name */
    private static volatile l f14067b = null;

    /* renamed from: c, reason: collision with root package name */
    private static String f14068c = "roas";

    /* renamed from: d, reason: collision with root package name */
    private com.mbridge.msdk.e.m f14069d;

    /* renamed from: e, reason: collision with root package name */
    private Handler f14070e;

    /* renamed from: f, reason: collision with root package name */
    private int f14071f;

    /* renamed from: g, reason: collision with root package name */
    private long f14072g;

    /* renamed from: h, reason: collision with root package name */
    private String f14073h;

    /* renamed from: i, reason: collision with root package name */
    private BatchReportDao f14074i;

    /* renamed from: j, reason: collision with root package name */
    private AtomicInteger f14075j;

    /* renamed from: k, reason: collision with root package name */
    private Stack<Long> f14076k;

    /* renamed from: l, reason: collision with root package name */
    private Executor f14077l = Executors.newSingleThreadExecutor();

    /* renamed from: m, reason: collision with root package name */
    private volatile int f14078m;

    /* renamed from: n, reason: collision with root package name */
    private boolean f14079n;

    private l() {
        com.mbridge.msdk.c.a h2;
        com.mbridge.msdk.e.o oVar;
        this.f14071f = 1;
        this.f14072g = 0L;
        this.f14073h = com.mbridge.msdk.foundation.same.net.g.d.a().H;
        this.f14078m = 0;
        this.f14079n = false;
        com.mbridge.msdk.c.e b2 = com.mbridge.msdk.c.f.a().b(com.mbridge.msdk.foundation.controller.b.d().h());
        if (b2 != null && (h2 = b2.h()) != null) {
            this.f14071f = h2.f();
            this.f14072g = h2.g() * 1000;
            this.f14073h = com.mbridge.msdk.foundation.same.net.g.d.a().H;
            this.f14078m = h2.h();
            boolean z = h2.a() == 1;
            this.f14079n = z;
            if (z && this.f14078m != 1) {
                int a2 = ac.a().a("bcp", "type", ac.a().a("t_r_t", 0));
                if (a2 != 0 && a2 != 1) {
                    a2 = 0;
                }
                w.a a3 = new w.a().a(new i()).a(new u());
                if (a2 == 1) {
                    oVar = new com.mbridge.msdk.e.o(new t((byte) 2), com.mbridge.msdk.foundation.same.net.g.d.a().f13873i, com.mbridge.msdk.foundation.same.net.g.d.a().f13877m);
                } else {
                    oVar = new com.mbridge.msdk.e.o(new com.mbridge.msdk.e.a.a.g(), com.mbridge.msdk.foundation.same.net.g.d.a().H, 0);
                }
                this.f14069d = com.mbridge.msdk.e.m.a(f14068c, com.mbridge.msdk.foundation.controller.b.d().g(), a3.a(a2, oVar).e(ac.a().a("t_m_e_t", 604800000)).a(ac.a().a("t_m_e_s", 50)).d(ac.a().a("t_m_r_c", 50)).b(ac.a().a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).c(ac.a().a("t_m_r_t_s", 2)).a());
                JSONObject c2 = h.c();
                try {
                    c2.put("device_type", com.mbridge.msdk.foundation.tools.w.s(com.mbridge.msdk.foundation.controller.b.d().g()) ? "pad" : "phone");
                    if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_OTHER)) {
                        c2.put(com.mbridge.msdk.foundation.same.net.h.d.f13889d, com.mbridge.msdk.foundation.tools.w.s());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.f14069d.a(c2);
                this.f14069d.a();
            }
        }
        aa.a(f14066a, "初始化批量上报： " + this.f14073h + " " + this.f14071f + " " + this.f14072g + " " + this.f14078m);
        this.f14075j = new AtomicInteger(0);
        this.f14076k = new Stack<>();
        this.f14074i = BatchReportDao.getInstance(com.mbridge.msdk.foundation.controller.b.d().g());
        HandlerThread handlerThread = new HandlerThread("mb_revenue_batch_report_thread");
        handlerThread.start();
        this.f14070e = new Handler(handlerThread.getLooper()) { // from class: com.mbridge.msdk.foundation.same.report.l.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                if (i2 == 1) {
                    Bundle data = message.getData();
                    if (l.this.f14070e == null || l.this.f14074i == null || data == null) {
                        return;
                    }
                    l.this.f14070e.removeMessages(2);
                    long currentTimeMillis = System.currentTimeMillis();
                    ArrayList<BatchReportMessage> batchReportMessages = l.this.f14074i.getBatchReportMessages(currentTimeMillis, 2);
                    l.a(l.this, batchReportMessages, currentTimeMillis);
                    l.this.f14075j.set(0);
                    String str = l.f14066a;
                    StringBuilder sb = new StringBuilder("超时上报触发了，需要上报的数据： ");
                    sb.append(batchReportMessages != null ? batchReportMessages.size() : 0);
                    aa.a(str, sb.toString());
                    return;
                }
                if (i2 == 2) {
                    Bundle data2 = message.getData();
                    if (l.this.f14070e == null || l.this.f14074i == null || data2 == null) {
                        return;
                    }
                    l.this.f14070e.removeMessages(1);
                    long j2 = data2.getLong("last_report_time");
                    ArrayList<BatchReportMessage> batchReportMessages2 = l.this.f14074i.getBatchReportMessages(j2, 2);
                    l.a(l.this, batchReportMessages2, j2);
                    String str2 = l.f14066a;
                    StringBuilder sb2 = new StringBuilder("队列上报触发了，需要上报的数据： ");
                    sb2.append(batchReportMessages2 != null ? batchReportMessages2.size() : 0);
                    aa.a(str2, sb2.toString());
                    return;
                }
                if (i2 == 3) {
                    Bundle data3 = message.getData();
                    if (data3 != null) {
                        l.b(l.this, data3.getParcelableArrayList("report_message"), data3.getLong("last_report_time"));
                        return;
                    }
                    return;
                }
                if (i2 != 4) {
                    return;
                }
                Bundle data4 = message.getData();
                if (l.this.f14070e == null || l.this.f14074i == null || data4 == null || !l.this.f14079n) {
                    return;
                }
                l.this.f14070e.removeMessages(4);
                ArrayList<BatchReportMessage> batchReportMessages3 = l.this.f14074i.getBatchReportMessages(System.currentTimeMillis(), 2);
                if (batchReportMessages3 != null && batchReportMessages3.size() > 0) {
                    for (int i3 = 0; i3 < batchReportMessages3.size(); i3++) {
                        BatchReportMessage batchReportMessage = batchReportMessages3.get(i3);
                        l.a(l.this, batchReportMessage.getReportMessage(), batchReportMessage.getTimestamp());
                    }
                }
                String str3 = l.f14066a;
                StringBuilder sb3 = new StringBuilder("切换上报lib，需要上报的数据： ");
                sb3.append(batchReportMessages3 != null ? batchReportMessages3.size() : 0);
                aa.a(str3, sb3.toString());
            }
        };
    }

    public static synchronized l a() {
        l lVar;
        synchronized (l.class) {
            if (f14067b == null) {
                f14067b = new l();
            }
            lVar = f14067b;
        }
        return lVar;
    }

    public final void b() {
        Handler handler = this.f14070e;
        if (handler == null || handler.hasMessages(1) || this.f14078m == 1 || this.f14079n) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        this.f14070e.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("state", i2 + "");
        if (i2 == 2) {
            hashMap.put("reason", str);
        }
        m.a().b("m_ad_rev_s_s", "roas", "", "", hashMap);
    }

    public final synchronized void a(final String str) {
        if (this.f14078m == 1) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.l.3
            @Override // java.lang.Runnable
            public final void run() {
                if (l.this.f14074i == null) {
                    return;
                }
                aa.a(l.f14066a, "接收到上报数据： " + str);
                if (!l.this.f14079n) {
                    if (l.this.f14078m != 1) {
                        l.a(l.this, str);
                    }
                } else {
                    l.a(l.this, str, 0L);
                    if (((Integer) ai.b(com.mbridge.msdk.foundation.controller.b.d().g(), "roas_use_event", 0)).intValue() == 0) {
                        ai.a(com.mbridge.msdk.foundation.controller.b.d().g(), "roas_use_event", 1);
                        l.this.f14070e.sendEmptyMessage(4);
                    }
                }
            }
        };
        com.mbridge.msdk.foundation.controller.c.a();
        Executor executor = this.f14077l;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    private JSONObject b(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split(a.i.f11174c)) {
                String[] split = str2.split(a.i.f11173b);
                if (split.length == 2) {
                    jSONObject.put(split[0], split[1]);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    static /* synthetic */ void a(l lVar, ArrayList arrayList, long j2) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Message obtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("report_message", arrayList);
        bundle.putLong("last_report_time", j2);
        obtain.setData(bundle);
        obtain.what = 3;
        lVar.f14070e.sendMessage(obtain);
    }

    static /* synthetic */ void b(l lVar, final ArrayList arrayList, final long j2) {
        if (arrayList != null && arrayList.size() > 0) {
            aa.a(f14066a, "需要上报的数据条数： " + arrayList.size());
            Context g2 = com.mbridge.msdk.foundation.controller.b.d().g();
            if (g2 == null) {
                return;
            }
            com.mbridge.msdk.foundation.same.net.h.d a2 = q.a(g2);
            a2.a("app_id", com.mbridge.msdk.foundation.controller.b.d().h());
            a2.a("m_sdk", "msdk");
            a2.a("lqswt", String.valueOf(1));
            a2.a("device_type", com.mbridge.msdk.foundation.tools.w.s(g2) ? "pad" : "phone");
            if (com.mbridge.msdk.foundation.controller.authoritycontroller.a.a().a(MBridgeConstans.AUTHORITY_OTHER)) {
                a2.a(com.mbridge.msdk.foundation.same.net.h.d.f13889d, com.mbridge.msdk.foundation.tools.w.s());
            }
            StringBuilder sb = new StringBuilder();
            int size = arrayList.size();
            for (int i2 = 0; i2 < size; i2++) {
                try {
                    BatchReportMessage batchReportMessage = (BatchReportMessage) arrayList.get(i2);
                    if (batchReportMessage != null) {
                        sb.append(batchReportMessage.getReportMessage() + "&ts=" + batchReportMessage.getTimestamp());
                        if (i2 >= 0 && i2 < size - 1) {
                            sb.append("\n");
                        }
                    }
                } catch (Throwable th) {
                    aa.d(f14066a, th.getMessage());
                }
            }
            try {
                String encode = URLEncoder.encode(sb.toString(), com.ironsource.sdk.constants.b.L);
                a2.a("data", encode);
                aa.a(f14066a, "需要批量上报的数据： " + encode);
                com.mbridge.msdk.foundation.same.report.d.a aVar = new com.mbridge.msdk.foundation.same.report.d.a(com.mbridge.msdk.foundation.controller.b.d().g());
                lVar.a(0, "");
                aVar.post(0, lVar.f14073h, a2, new com.mbridge.msdk.foundation.same.report.d.b() { // from class: com.mbridge.msdk.foundation.same.report.l.2
                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onSuccess(String str) {
                        aa.a(l.f14066a, "批量上报成功");
                        l.this.a(1, "");
                        try {
                            if (l.this.f14074i != null) {
                                l.this.f14074i.deleteBatchReportMessagesByTimestamp(j2);
                            }
                        } catch (Exception e2) {
                            aa.d(l.f14066a, e2.getMessage());
                        }
                        synchronized (l.this.f14076k) {
                            l.this.f14076k.clear();
                        }
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.d.b
                    public final void onFailed(String str) {
                        Stack stack;
                        aa.a(l.f14066a, "批量上报失败： " + str);
                        l.this.a(2, str);
                        synchronized (l.this.f14076k) {
                            l.this.f14076k.add(Long.valueOf(j2));
                            if (l.this.f14074i != null) {
                                l.this.f14074i.updateMessagesReportState(arrayList);
                            }
                            if (l.this.f14076k.size() >= 5) {
                                aa.a(l.f14066a, "批量上报失败，上报失败的数据超过阈值");
                                try {
                                    try {
                                        l.this.f14076k.pop();
                                        long longValue = ((Long) l.this.f14076k.pop()).longValue();
                                        l.this.f14076k.clear();
                                        if (l.this.f14074i != null) {
                                            l.this.f14074i.deleteBatchReportMessagesByTimestamp(longValue);
                                        }
                                        stack = l.this.f14076k;
                                    } catch (Exception e2) {
                                        aa.d(l.f14066a, e2.getMessage());
                                        stack = l.this.f14076k;
                                    }
                                    stack.clear();
                                } catch (Throwable th2) {
                                    l.this.f14076k.clear();
                                    throw th2;
                                }
                            }
                        }
                    }
                });
                return;
            } catch (Exception e2) {
                aa.d(f14066a, e2.getMessage());
                return;
            }
        }
        aa.a(f14066a, "需要上报的数据条数： 0");
    }

    static /* synthetic */ void a(l lVar, String str, long j2) {
        if (lVar.f14069d != null) {
            com.mbridge.msdk.e.e eVar = new com.mbridge.msdk.e.e("roas");
            eVar.a(true);
            if (j2 != 0) {
                eVar.a(j2);
            }
            eVar.b(1);
            try {
                eVar.a(lVar.b(str));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            lVar.f14069d.a(eVar);
        }
    }

    static /* synthetic */ void a(l lVar, String str) {
        lVar.f14074i.addReportMessage(str, 2);
        Handler handler = lVar.f14070e;
        if (handler != null && !handler.hasMessages(1)) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            lVar.f14070e.sendMessageDelayed(obtain, lVar.f14072g);
        }
        if (lVar.f14075j.incrementAndGet() < lVar.f14071f || lVar.f14070e == null) {
            return;
        }
        Message obtain2 = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putLong("last_report_time", System.currentTimeMillis());
        obtain2.setData(bundle);
        obtain2.what = 2;
        lVar.f14070e.sendMessage(obtain2);
        lVar.f14075j.set(0);
    }
}
