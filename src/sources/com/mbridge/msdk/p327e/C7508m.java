package com.mbridge.msdk.p327e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MBridgeTrackManager.java */
/* renamed from: com.mbridge.msdk.e.m */
/* loaded from: classes3.dex */
public final class C7508m {

    /* renamed from: b */
    private static final ConcurrentHashMap<String, C7508m> f20007b = new ConcurrentHashMap<>();

    /* renamed from: a */
    private final C7506k f20008a;

    private C7508m(String str, Context context, C7518w c7518w) {
        C7506k c7506k = new C7506k(str, this);
        this.f20008a = c7506k;
        c7506k.m24948a(context);
        c7506k.m24949a(c7518w);
    }

    /* renamed from: a */
    public static C7508m m24970a(String str, Context context, C7518w c7518w) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, C7508m> concurrentHashMap = f20007b;
        C7508m c7508m = concurrentHashMap.get(str);
        if (!C7520y.m25049a(c7508m)) {
            return c7508m;
        }
        C7508m c7508m2 = new C7508m(str, context, c7518w);
        concurrentHashMap.put(str, c7508m2);
        return c7508m2;
    }

    /* renamed from: b */
    public final String m24979b() {
        return this.f20008a.m24952b();
    }

    /* renamed from: c */
    public final String m24980c() {
        return this.f20008a.m24953c();
    }

    /* renamed from: d */
    public static C7508m[] m24974d() {
        ConcurrentHashMap<String, C7508m> concurrentHashMap = f20007b;
        C7508m[] c7508mArr = new C7508m[concurrentHashMap.size()];
        try {
            Iterator<Map.Entry<String, C7508m>> it = concurrentHashMap.entrySet().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                c7508mArr[i2] = it.next().getValue();
                i2++;
            }
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "getAllTrackManager error", e2);
            }
        }
        return c7508mArr;
    }

    /* renamed from: e */
    public final void m24981e() {
        try {
            this.f20008a.m24959i().m24945a(new Runnable() { // from class: com.mbridge.msdk.e.m.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        C7515t.m25014a().m25019c();
                        C7508m.this.f20008a.m24965o().m25006b();
                    } catch (Exception e2) {
                        if (C7462a.f19844a) {
                            Log.e("TrackManager", "flush error", e2);
                        }
                    }
                }
            });
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "flush error", e2);
            }
        }
    }

    /* renamed from: a */
    public final void m24977a(JSONObject jSONObject) {
        this.f20008a.m24950a(jSONObject);
    }

    /* renamed from: a */
    public final boolean m24978a(String str) {
        return m24972b(new C7500e(str));
    }

    /* renamed from: b */
    private boolean m24972b(C7500e c7500e) {
        try {
            return m24973c(c7500e);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: c */
    public boolean m24973c(C7500e c7500e) {
        if (C7520y.m25049a(c7500e) || TextUtils.isEmpty(c7500e.m24906a())) {
            return false;
        }
        return this.f20008a.m24951a(c7500e);
    }

    /* renamed from: a */
    public final void m24976a(final C7500e c7500e) {
        if (this.f20008a.m24968r()) {
            if (C7462a.f19844a) {
                Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
                return;
            }
            return;
        }
        try {
            this.f20008a.m24959i().m24945a(new Runnable() { // from class: com.mbridge.msdk.e.m.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (C7508m.this.m24973c(c7500e)) {
                        C7508m.this.f20008a.m24958h().mo24929a(c7500e);
                        c7500e.m24917c(C7508m.this.f20008a.m24954d().f20063f);
                        JSONObject m24918d = c7500e.m24918d();
                        if (m24918d != null) {
                            try {
                                m24918d.put("session_id", C7508m.this.m24979b());
                                long[] m24982f = C7508m.this.m24982f();
                                m24918d.put("track_time", m24982f[0]);
                                m24918d.put("track_count", m24982f[1]);
                            } catch (JSONException e2) {
                                e2.printStackTrace();
                            }
                            c7500e.m24911a(m24918d);
                        }
                        C7508m.this.f20008a.m24958h().mo24931b(c7500e);
                    }
                }
            });
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "trackEvent error", e2);
            }
        }
    }

    /* renamed from: f */
    public final long[] m24982f() {
        return this.f20008a.m24958h().mo24930a();
    }

    /* renamed from: a */
    public final String m24975a() {
        if (!this.f20008a.m24968r()) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "MBridgeTrackManager is already running");
            }
            return this.f20008a.m24952b();
        }
        return this.f20008a.m24947a();
    }
}
