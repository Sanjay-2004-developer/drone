package com.ironsource.eventsTracker;

import android.util.Log;
import android.util.Pair;
import com.ironsource.network.C7169d;
import com.ironsource.network.C7170e;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* renamed from: com.ironsource.eventsTracker.b */
/* loaded from: classes3.dex */
public class C6919b {

    /* renamed from: e */
    private static final String f14929e = "EventsTracker";

    /* renamed from: a */
    private InterfaceC6920c f14930a;

    /* renamed from: b */
    private C6918a f14931b;

    /* renamed from: c */
    private InterfaceC6921d f14932c;

    /* renamed from: d */
    private ExecutorService f14933d;

    /* renamed from: com.ironsource.eventsTracker.b$a */
    class a implements Runnable {

        /* renamed from: a */
        final /* synthetic */ String f14934a;

        a(String str) {
            this.f14934a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                C7170e c7170e = new C7170e();
                ArrayList<Pair<String, String>> m20657d = C6919b.this.f14931b.m20657d();
                if ("POST".equals(C6919b.this.f14931b.m20658e())) {
                    c7170e = C7169d.m22864b(C6919b.this.f14931b.m20655b(), this.f14934a, m20657d);
                } else if ("GET".equals(C6919b.this.f14931b.m20658e())) {
                    c7170e = C7169d.m22857a(C6919b.this.f14931b.m20655b(), this.f14934a, m20657d);
                }
                C6919b.this.m20676a("response status code: " + c7170e.f17154a);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public C6919b(C6918a c6918a, InterfaceC6920c interfaceC6920c) {
        if (c6918a == null) {
            throw new InvalidParameterException("Null configuration not supported ");
        }
        if (c6918a.m20656c() == null) {
            throw new InvalidParameterException("Null formatter not supported ");
        }
        this.f14931b = c6918a;
        this.f14930a = interfaceC6920c;
        this.f14932c = c6918a.m20656c();
        this.f14933d = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m20676a(String str) {
        if (this.f14931b.m20659f()) {
            Log.d(f14929e, str);
        }
    }

    /* renamed from: a */
    private void m20677a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        } catch (Exception unused) {
        }
    }

    /* renamed from: b */
    private void m20678b(String str) {
        this.f14933d.submit(new a(str));
    }

    /* renamed from: a */
    public void m20679a(String str, Map<String, Object> map) {
        m20676a(String.format(Locale.ENGLISH, "%s %s", str, map.toString()));
        if (this.f14931b.m20654a() && !str.isEmpty()) {
            HashMap hashMap = new HashMap();
            hashMap.put("eventname", str);
            m20677a(hashMap, this.f14930a.mo20680a());
            m20677a(hashMap, map);
            m20678b(this.f14932c.mo20681a(hashMap));
        }
    }
}
