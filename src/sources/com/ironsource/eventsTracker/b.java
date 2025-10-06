package com.ironsource.eventsTracker;

import android.util.Log;
import android.util.Pair;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: e, reason: collision with root package name */
    private static final String f9036e = "EventsTracker";

    /* renamed from: a, reason: collision with root package name */
    private c f9037a;

    /* renamed from: b, reason: collision with root package name */
    private com.ironsource.eventsTracker.a f9038b;

    /* renamed from: c, reason: collision with root package name */
    private d f9039c;

    /* renamed from: d, reason: collision with root package name */
    private ExecutorService f9040d;

    class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        final /* synthetic */ String f9041a;

        a(String str) {
            this.f9041a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                com.ironsource.network.e eVar = new com.ironsource.network.e();
                ArrayList<Pair<String, String>> d2 = b.this.f9038b.d();
                if ("POST".equals(b.this.f9038b.e())) {
                    eVar = com.ironsource.network.d.b(b.this.f9038b.b(), this.f9041a, d2);
                } else if ("GET".equals(b.this.f9038b.e())) {
                    eVar = com.ironsource.network.d.a(b.this.f9038b.b(), this.f9041a, d2);
                }
                b.this.a("response status code: " + eVar.f10838a);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public b(com.ironsource.eventsTracker.a aVar, c cVar) {
        if (aVar == null) {
            throw new InvalidParameterException("Null configuration not supported ");
        }
        if (aVar.c() == null) {
            throw new InvalidParameterException("Null formatter not supported ");
        }
        this.f9038b = aVar;
        this.f9037a = cVar;
        this.f9039c = aVar.c();
        this.f9040d = Executors.newSingleThreadExecutor();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void a(String str) {
        if (this.f9038b.f()) {
            Log.d(f9036e, str);
        }
    }

    private void a(Map<String, Object> map, Map<String, Object> map2) {
        try {
            map.putAll(map2);
        } catch (Exception unused) {
        }
    }

    private void b(String str) {
        this.f9040d.submit(new a(str));
    }

    public void a(String str, Map<String, Object> map) {
        a(String.format(Locale.ENGLISH, "%s %s", str, map.toString()));
        if (this.f9038b.a() && !str.isEmpty()) {
            HashMap hashMap = new HashMap();
            hashMap.put("eventname", str);
            a(hashMap, this.f9037a.a());
            a(hashMap, map);
            b(this.f9039c.a(hashMap));
        }
    }
}
