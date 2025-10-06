package com.mbridge.msdk.p327e;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.ironsource.sdk.constants.C7198a;
import java.util.HashMap;
import org.json.JSONObject;

/* compiled from: ReportMonitor.java */
/* renamed from: com.mbridge.msdk.e.t */
/* loaded from: classes3.dex */
public class C7515t {

    /* renamed from: d */
    private static volatile C7515t f20045d;

    /* renamed from: b */
    private C7508m f20047b;

    /* renamed from: c */
    private C7518w f20048c;

    /* renamed from: e */
    private volatile boolean f20049e = false;

    /* renamed from: f */
    private int f20050f = 30000;

    /* renamed from: g */
    private final HashMap<String, String> f20051g = new HashMap<>();

    /* renamed from: a */
    Handler f20046a = new Handler(Looper.getMainLooper()) { // from class: com.mbridge.msdk.e.t.1
        @Override // android.os.Handler
        public final void handleMessage(Message message) {
            super.handleMessage(message);
            if (message.what != 1) {
                return;
            }
            try {
                C7515t.this.m25019c();
                C7515t.this.f20046a.removeMessages(1);
                C7515t.this.m25016d();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    };

    private C7515t() {
    }

    /* renamed from: a */
    public final void m25017a(Context context, C7518w c7518w, int i2, JSONObject jSONObject) {
        this.f20048c = c7518w;
        this.f20050f = i2;
        C7508m m24970a = C7508m.m24970a("monitor", context, c7518w);
        this.f20047b = m24970a;
        if (m24970a != null) {
            m24970a.m24977a(jSONObject);
            this.f20047b.m24975a();
        }
        m25018b();
    }

    /* renamed from: a */
    public static C7515t m25014a() {
        if (f20045d == null) {
            synchronized (C7515t.class) {
                if (f20045d == null) {
                    f20045d = new C7515t();
                }
            }
        }
        return f20045d;
    }

    /* renamed from: b */
    public final synchronized void m25018b() {
        if (this.f20049e) {
            return;
        }
        this.f20049e = true;
        m25016d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: d */
    public void m25016d() {
        try {
            this.f20046a.sendEmptyMessageDelayed(1, this.f20050f);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    /* renamed from: c */
    public final void m25019c() {
        C7508m[] m24974d = C7508m.m24974d();
        if (m24974d.length == 0) {
            return;
        }
        try {
            for (C7508m c7508m : m24974d) {
                String m24980c = c7508m.m24980c();
                if (!"monitor".equals(m24980c)) {
                    String m24979b = c7508m.m24979b();
                    long[] m24982f = c7508m.m24982f();
                    long j2 = m24982f[1];
                    if (j2 != 0) {
                        long j3 = m24982f[0];
                        if (this.f20051g.containsKey(m24980c)) {
                            if ((j3 + "").equals(this.f20051g.get(m24980c))) {
                            }
                        }
                        this.f20051g.put(m24980c, j3 + "");
                        if (this.f20047b != null) {
                            try {
                                C7500e c7500e = new C7500e("event_lib_monitor");
                                c7500e.m24914b(1);
                                JSONObject jSONObject = new JSONObject();
                                jSONObject.put(C7198a.h.f17580W, "m_report_rate");
                                jSONObject.put("task_name", m24980c);
                                jSONObject.put("task_count", j2);
                                jSONObject.put("task_session_id", m24979b);
                                jSONObject.put("task_ts", j3);
                                c7500e.m24911a(jSONObject);
                                this.f20047b.m24976a(c7500e);
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    }
                }
            }
        } catch (Exception e3) {
            e3.printStackTrace();
        }
    }
}
