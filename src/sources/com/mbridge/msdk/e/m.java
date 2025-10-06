package com.mbridge.msdk.e;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: MBridgeTrackManager.java */
/* loaded from: classes3.dex */
public final class m {

    /* renamed from: b, reason: collision with root package name */
    private static final ConcurrentHashMap<String, m> f13198b = new ConcurrentHashMap<>();

    /* renamed from: a, reason: collision with root package name */
    private final k f13199a;

    private m(String str, Context context, w wVar) {
        k kVar = new k(str, this);
        this.f13199a = kVar;
        kVar.a(context);
        kVar.a(wVar);
    }

    public static m a(String str, Context context, w wVar) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ConcurrentHashMap<String, m> concurrentHashMap = f13198b;
        m mVar = concurrentHashMap.get(str);
        if (!y.a(mVar)) {
            return mVar;
        }
        m mVar2 = new m(str, context, wVar);
        concurrentHashMap.put(str, mVar2);
        return mVar2;
    }

    public final String b() {
        return this.f13199a.b();
    }

    public final String c() {
        return this.f13199a.c();
    }

    public static m[] d() {
        ConcurrentHashMap<String, m> concurrentHashMap = f13198b;
        m[] mVarArr = new m[concurrentHashMap.size()];
        try {
            Iterator<Map.Entry<String, m>> it = concurrentHashMap.entrySet().iterator();
            int i2 = 0;
            while (it.hasNext()) {
                mVarArr[i2] = it.next().getValue();
                i2++;
            }
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "getAllTrackManager error", e2);
            }
        }
        return mVarArr;
    }

    public final void e() {
        try {
            this.f13199a.i().a(new Runnable() { // from class: com.mbridge.msdk.e.m.1
                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        t.a().c();
                        m.this.f13199a.o().b();
                    } catch (Exception e2) {
                        if (a.f13036a) {
                            Log.e("TrackManager", "flush error", e2);
                        }
                    }
                }
            });
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "flush error", e2);
            }
        }
    }

    public final void a(JSONObject jSONObject) {
        this.f13199a.a(jSONObject);
    }

    public final boolean a(String str) {
        return b(new e(str));
    }

    private boolean b(e eVar) {
        try {
            return c(eVar);
        } catch (Exception unused) {
            return false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(e eVar) {
        if (y.a(eVar) || TextUtils.isEmpty(eVar.a())) {
            return false;
        }
        return this.f13199a.a(eVar);
    }

    public final void a(final e eVar) {
        if (this.f13199a.r()) {
            if (a.f13036a) {
                Log.d("TrackManager", "SDK is shutdown, track event will not be processed");
                return;
            }
            return;
        }
        try {
            this.f13199a.i().a(new Runnable() { // from class: com.mbridge.msdk.e.m.2
                @Override // java.lang.Runnable
                public final void run() {
                    if (m.this.c(eVar)) {
                        m.this.f13199a.h().a(eVar);
                        eVar.c(m.this.f13199a.d().f13254f);
                        JSONObject d2 = eVar.d();
                        if (d2 != null) {
                            try {
                                d2.put("session_id", m.this.b());
                                long[] f2 = m.this.f();
                                d2.put("track_time", f2[0]);
                                d2.put("track_count", f2[1]);
                            } catch (JSONException e2) {
                                e2.printStackTrace();
                            }
                            eVar.a(d2);
                        }
                        m.this.f13199a.h().b(eVar);
                    }
                }
            });
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "trackEvent error", e2);
            }
        }
    }

    public final long[] f() {
        return this.f13199a.h().a();
    }

    public final String a() {
        if (!this.f13199a.r()) {
            if (a.f13036a) {
                Log.e("TrackManager", "MBridgeTrackManager is already running");
            }
            return this.f13199a.b();
        }
        return this.f13199a.a();
    }
}
