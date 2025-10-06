package com.mbridge.msdk.foundation.same.report;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.ironsource.sdk.constants.C7198a;
import com.ironsource.sdk.constants.C7199b;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.C7535b;
import com.mbridge.msdk.foundation.controller.C7536c;
import com.mbridge.msdk.foundation.controller.authoritycontroller.C7534a;
import com.mbridge.msdk.foundation.p337db.BatchReportDao;
import com.mbridge.msdk.foundation.same.net.p351g.C7658d;
import com.mbridge.msdk.foundation.same.net.p352h.C7663d;
import com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b;
import com.mbridge.msdk.foundation.same.report.p356d.C7687a;
import com.mbridge.msdk.foundation.tools.C7712aa;
import com.mbridge.msdk.foundation.tools.C7714ac;
import com.mbridge.msdk.foundation.tools.C7720ai;
import com.mbridge.msdk.foundation.tools.C7748w;
import com.mbridge.msdk.p312c.C7344a;
import com.mbridge.msdk.p312c.C7353e;
import com.mbridge.msdk.p312c.C7354f;
import com.mbridge.msdk.p327e.C7500e;
import com.mbridge.msdk.p327e.C7508m;
import com.mbridge.msdk.p327e.C7510o;
import com.mbridge.msdk.p327e.C7518w;
import com.mbridge.msdk.p327e.p328a.p329a.C7470g;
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
/* renamed from: com.mbridge.msdk.foundation.same.report.l */
/* loaded from: classes3.dex */
public final class C7696l {

    /* renamed from: a */
    private static final String f20975a = "l";

    /* renamed from: b */
    private static volatile C7696l f20976b = null;

    /* renamed from: c */
    private static String f20977c = "roas";

    /* renamed from: d */
    private C7508m f20978d;

    /* renamed from: e */
    private Handler f20979e;

    /* renamed from: f */
    private int f20980f;

    /* renamed from: g */
    private long f20981g;

    /* renamed from: h */
    private String f20982h;

    /* renamed from: i */
    private BatchReportDao f20983i;

    /* renamed from: j */
    private AtomicInteger f20984j;

    /* renamed from: k */
    private Stack<Long> f20985k;

    /* renamed from: l */
    private Executor f20986l = Executors.newSingleThreadExecutor();

    /* renamed from: m */
    private volatile int f20987m;

    /* renamed from: n */
    private boolean f20988n;

    private C7696l() {
        C7344a m24335h;
        C7510o c7510o;
        this.f20980f = 1;
        this.f20981g = 0L;
        this.f20982h = C7658d.m25828a().f20735H;
        this.f20987m = 0;
        this.f20988n = false;
        C7353e m24393b = C7354f.m24384a().m24393b(C7535b.m25216d().m25239h());
        if (m24393b != null && (m24335h = m24393b.m24335h()) != null) {
            this.f20980f = m24335h.m24201f();
            this.f20981g = m24335h.m24202g() * 1000;
            this.f20982h = C7658d.m25828a().f20735H;
            this.f20987m = m24335h.m24203h();
            boolean z = m24335h.m24196a() == 1;
            this.f20988n = z;
            if (z && this.f20987m != 1) {
                int m26214a = C7714ac.m26204a().m26214a("bcp", "type", C7714ac.m26204a().m26213a("t_r_t", 0));
                if (m26214a != 0 && m26214a != 1) {
                    m26214a = 0;
                }
                C7518w.a m25039a = new C7518w.a().m25037a(new C7693i()).m25039a(new C7705u());
                if (m26214a == 1) {
                    c7510o = new C7510o(new C7704t((byte) 2), C7658d.m25828a().f20768i, C7658d.m25828a().f20772m);
                } else {
                    c7510o = new C7510o(new C7470g(), C7658d.m25828a().f20735H, 0);
                }
                this.f20978d = C7508m.m24970a(f20977c, C7535b.m25216d().m25238g(), m25039a.m25036a(m26214a, c7510o).m25044e(C7714ac.m26204a().m26213a("t_m_e_t", 604800000)).m25035a(C7714ac.m26204a().m26213a("t_m_e_s", 50)).m25043d(C7714ac.m26204a().m26213a("t_m_r_c", 50)).m25041b(C7714ac.m26204a().m26213a("t_m_t", DefaultLoadControl.DEFAULT_MIN_BUFFER_MS)).m25042c(C7714ac.m26204a().m26213a("t_m_r_t_s", 2)).m25040a());
                JSONObject m26029c = C7692h.m26029c();
                try {
                    m26029c.put("device_type", C7748w.m26459s(C7535b.m25216d().m25238g()) ? "pad" : "phone");
                    if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_OTHER)) {
                        m26029c.put(C7663d.f20791d, C7748w.m26458s());
                    }
                } catch (Exception e2) {
                    e2.printStackTrace();
                }
                this.f20978d.m24977a(m26029c);
                this.f20978d.m24975a();
            }
        }
        C7712aa.m26192a(f20975a, "初始化批量上报： " + this.f20982h + " " + this.f20980f + " " + this.f20981g + " " + this.f20987m);
        this.f20984j = new AtomicInteger(0);
        this.f20985k = new Stack<>();
        this.f20983i = BatchReportDao.getInstance(C7535b.m25216d().m25238g());
        HandlerThread handlerThread = new HandlerThread("mb_revenue_batch_report_thread");
        handlerThread.start();
        this.f20979e = new Handler(handlerThread.getLooper()) { // from class: com.mbridge.msdk.foundation.same.report.l.1
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                int i2 = message.what;
                if (i2 == 1) {
                    Bundle data = message.getData();
                    if (C7696l.this.f20979e == null || C7696l.this.f20983i == null || data == null) {
                        return;
                    }
                    C7696l.this.f20979e.removeMessages(2);
                    long currentTimeMillis = System.currentTimeMillis();
                    ArrayList<BatchReportMessage> batchReportMessages = C7696l.this.f20983i.getBatchReportMessages(currentTimeMillis, 2);
                    C7696l.m26054a(C7696l.this, batchReportMessages, currentTimeMillis);
                    C7696l.this.f20984j.set(0);
                    String str = C7696l.f20975a;
                    StringBuilder sb = new StringBuilder("超时上报触发了，需要上报的数据： ");
                    sb.append(batchReportMessages != null ? batchReportMessages.size() : 0);
                    C7712aa.m26192a(str, sb.toString());
                    return;
                }
                if (i2 == 2) {
                    Bundle data2 = message.getData();
                    if (C7696l.this.f20979e == null || C7696l.this.f20983i == null || data2 == null) {
                        return;
                    }
                    C7696l.this.f20979e.removeMessages(1);
                    long j2 = data2.getLong("last_report_time");
                    ArrayList<BatchReportMessage> batchReportMessages2 = C7696l.this.f20983i.getBatchReportMessages(j2, 2);
                    C7696l.m26054a(C7696l.this, batchReportMessages2, j2);
                    String str2 = C7696l.f20975a;
                    StringBuilder sb2 = new StringBuilder("队列上报触发了，需要上报的数据： ");
                    sb2.append(batchReportMessages2 != null ? batchReportMessages2.size() : 0);
                    C7712aa.m26192a(str2, sb2.toString());
                    return;
                }
                if (i2 == 3) {
                    Bundle data3 = message.getData();
                    if (data3 != null) {
                        C7696l.m26057b(C7696l.this, data3.getParcelableArrayList("report_message"), data3.getLong("last_report_time"));
                        return;
                    }
                    return;
                }
                if (i2 != 4) {
                    return;
                }
                Bundle data4 = message.getData();
                if (C7696l.this.f20979e == null || C7696l.this.f20983i == null || data4 == null || !C7696l.this.f20988n) {
                    return;
                }
                C7696l.this.f20979e.removeMessages(4);
                ArrayList<BatchReportMessage> batchReportMessages3 = C7696l.this.f20983i.getBatchReportMessages(System.currentTimeMillis(), 2);
                if (batchReportMessages3 != null && batchReportMessages3.size() > 0) {
                    for (int i3 = 0; i3 < batchReportMessages3.size(); i3++) {
                        BatchReportMessage batchReportMessage = batchReportMessages3.get(i3);
                        C7696l.m26053a(C7696l.this, batchReportMessage.getReportMessage(), batchReportMessage.getTimestamp());
                    }
                }
                String str3 = C7696l.f20975a;
                StringBuilder sb3 = new StringBuilder("切换上报lib，需要上报的数据： ");
                sb3.append(batchReportMessages3 != null ? batchReportMessages3.size() : 0);
                C7712aa.m26192a(str3, sb3.toString());
            }
        };
    }

    /* renamed from: a */
    public static synchronized C7696l m26049a() {
        C7696l c7696l;
        synchronized (C7696l.class) {
            if (f20976b == null) {
                f20976b = new C7696l();
            }
            c7696l = f20976b;
        }
        return c7696l;
    }

    /* renamed from: b */
    public final void m26064b() {
        Handler handler = this.f20979e;
        if (handler == null || handler.hasMessages(1) || this.f20987m == 1 || this.f20988n) {
            return;
        }
        Message obtain = Message.obtain();
        obtain.what = 1;
        this.f20979e.sendMessageDelayed(obtain, DefaultRenderersFactory.DEFAULT_ALLOWED_VIDEO_JOINING_TIME_MS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m26050a(int i2, String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("state", i2 + "");
        if (i2 == 2) {
            hashMap.put("reason", str);
        }
        C7697m.m26065a().m26095b("m_ad_rev_s_s", "roas", "", "", hashMap);
    }

    /* renamed from: a */
    public final synchronized void m26063a(final String str) {
        if (this.f20987m == 1) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: com.mbridge.msdk.foundation.same.report.l.3
            @Override // java.lang.Runnable
            public final void run() {
                if (C7696l.this.f20983i == null) {
                    return;
                }
                C7712aa.m26192a(C7696l.f20975a, "接收到上报数据： " + str);
                if (!C7696l.this.f20988n) {
                    if (C7696l.this.f20987m != 1) {
                        C7696l.m26052a(C7696l.this, str);
                    }
                } else {
                    C7696l.m26053a(C7696l.this, str, 0L);
                    if (((Integer) C7720ai.m26316b(C7535b.m25216d().m25238g(), "roas_use_event", 0)).intValue() == 0) {
                        C7720ai.m26315a(C7535b.m25216d().m25238g(), "roas_use_event", 1);
                        C7696l.this.f20979e.sendEmptyMessage(4);
                    }
                }
            }
        };
        C7536c.m25244a();
        Executor executor = this.f20986l;
        if (executor != null) {
            executor.execute(runnable);
        } else {
            runnable.run();
        }
    }

    /* renamed from: b */
    private JSONObject m26056b(String str) {
        JSONObject jSONObject = new JSONObject();
        if (TextUtils.isEmpty(str)) {
            return jSONObject;
        }
        try {
            for (String str2 : str.split(C7198a.i.f17665c)) {
                String[] split = str2.split(C7198a.i.f17663b);
                if (split.length == 2) {
                    jSONObject.put(split[0], split[1]);
                }
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    /* renamed from: a */
    static /* synthetic */ void m26054a(C7696l c7696l, ArrayList arrayList, long j2) {
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        Message obtain = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("report_message", arrayList);
        bundle.putLong("last_report_time", j2);
        obtain.setData(bundle);
        obtain.what = 3;
        c7696l.f20979e.sendMessage(obtain);
    }

    /* renamed from: b */
    static /* synthetic */ void m26057b(C7696l c7696l, final ArrayList arrayList, final long j2) {
        if (arrayList != null && arrayList.size() > 0) {
            C7712aa.m26192a(f20975a, "需要上报的数据条数： " + arrayList.size());
            Context m25238g = C7535b.m25216d().m25238g();
            if (m25238g == null) {
                return;
            }
            C7663d m26123a = C7701q.m26123a(m25238g);
            m26123a.m25843a("app_id", C7535b.m25216d().m25239h());
            m26123a.m25843a("m_sdk", "msdk");
            m26123a.m25843a("lqswt", String.valueOf(1));
            m26123a.m25843a("device_type", C7748w.m26459s(m25238g) ? "pad" : "phone");
            if (C7534a.m25189a().m25205a(MBridgeConstans.AUTHORITY_OTHER)) {
                m26123a.m25843a(C7663d.f20791d, C7748w.m26458s());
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
                    C7712aa.m26198d(f20975a, th.getMessage());
                }
            }
            try {
                String encode = URLEncoder.encode(sb.toString(), C7199b.f17716L);
                m26123a.m25843a("data", encode);
                C7712aa.m26192a(f20975a, "需要批量上报的数据： " + encode);
                C7687a c7687a = new C7687a(C7535b.m25216d().m25238g());
                c7696l.m26050a(0, "");
                c7687a.post(0, c7696l.f20982h, m26123a, new AbstractC7688b() { // from class: com.mbridge.msdk.foundation.same.report.l.2
                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onSuccess(String str) {
                        C7712aa.m26192a(C7696l.f20975a, "批量上报成功");
                        C7696l.this.m26050a(1, "");
                        try {
                            if (C7696l.this.f20983i != null) {
                                C7696l.this.f20983i.deleteBatchReportMessagesByTimestamp(j2);
                            }
                        } catch (Exception e2) {
                            C7712aa.m26198d(C7696l.f20975a, e2.getMessage());
                        }
                        synchronized (C7696l.this.f20985k) {
                            C7696l.this.f20985k.clear();
                        }
                    }

                    @Override // com.mbridge.msdk.foundation.same.report.p356d.AbstractC7688b
                    public final void onFailed(String str) {
                        Stack stack;
                        C7712aa.m26192a(C7696l.f20975a, "批量上报失败： " + str);
                        C7696l.this.m26050a(2, str);
                        synchronized (C7696l.this.f20985k) {
                            C7696l.this.f20985k.add(Long.valueOf(j2));
                            if (C7696l.this.f20983i != null) {
                                C7696l.this.f20983i.updateMessagesReportState(arrayList);
                            }
                            if (C7696l.this.f20985k.size() >= 5) {
                                C7712aa.m26192a(C7696l.f20975a, "批量上报失败，上报失败的数据超过阈值");
                                try {
                                    try {
                                        C7696l.this.f20985k.pop();
                                        long longValue = ((Long) C7696l.this.f20985k.pop()).longValue();
                                        C7696l.this.f20985k.clear();
                                        if (C7696l.this.f20983i != null) {
                                            C7696l.this.f20983i.deleteBatchReportMessagesByTimestamp(longValue);
                                        }
                                        stack = C7696l.this.f20985k;
                                    } catch (Exception e2) {
                                        C7712aa.m26198d(C7696l.f20975a, e2.getMessage());
                                        stack = C7696l.this.f20985k;
                                    }
                                    stack.clear();
                                } catch (Throwable th2) {
                                    C7696l.this.f20985k.clear();
                                    throw th2;
                                }
                            }
                        }
                    }
                });
                return;
            } catch (Exception e2) {
                C7712aa.m26198d(f20975a, e2.getMessage());
                return;
            }
        }
        C7712aa.m26192a(f20975a, "需要上报的数据条数： 0");
    }

    /* renamed from: a */
    static /* synthetic */ void m26053a(C7696l c7696l, String str, long j2) {
        if (c7696l.f20978d != null) {
            C7500e c7500e = new C7500e("roas");
            c7500e.m24912a(true);
            if (j2 != 0) {
                c7500e.m24908a(j2);
            }
            c7500e.m24914b(1);
            try {
                c7500e.m24911a(c7696l.m26056b(str));
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            c7696l.f20978d.m24976a(c7500e);
        }
    }

    /* renamed from: a */
    static /* synthetic */ void m26052a(C7696l c7696l, String str) {
        c7696l.f20983i.addReportMessage(str, 2);
        Handler handler = c7696l.f20979e;
        if (handler != null && !handler.hasMessages(1)) {
            Message obtain = Message.obtain();
            obtain.what = 1;
            c7696l.f20979e.sendMessageDelayed(obtain, c7696l.f20981g);
        }
        if (c7696l.f20984j.incrementAndGet() < c7696l.f20980f || c7696l.f20979e == null) {
            return;
        }
        Message obtain2 = Message.obtain();
        Bundle bundle = new Bundle();
        bundle.putLong("last_report_time", System.currentTimeMillis());
        obtain2.setData(bundle);
        obtain2.what = 2;
        c7696l.f20979e.sendMessage(obtain2);
        c7696l.f20984j.set(0);
    }
}
