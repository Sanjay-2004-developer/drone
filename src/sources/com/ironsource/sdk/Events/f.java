package com.ironsource.sdk.Events;

import android.util.Log;
import com.ironsource.sdk.Events.h;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes3.dex */
public class f {

    /* renamed from: b, reason: collision with root package name */
    private static f f10847b;

    /* renamed from: a, reason: collision with root package name */
    private com.ironsource.eventsTracker.b f10848a;

    private f() {
    }

    private static f a() {
        if (f10847b == null) {
            f10847b = new f();
        }
        return f10847b;
    }

    public static void a(com.ironsource.eventsTracker.a aVar, d dVar) {
        if (aVar != null) {
            try {
                a().f10848a = new com.ironsource.eventsTracker.b(aVar, dVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static void a(h.a aVar) {
        a(aVar, new HashMap());
    }

    public static void a(h.a aVar, Map<String, Object> map) {
        com.ironsource.eventsTracker.b bVar = a().f10848a;
        if (bVar == null) {
            Log.d(com.ironsource.sdk.constants.b.f11192a, com.ironsource.sdk.constants.b.S);
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.f10869b));
        }
        bVar.a(aVar.f10868a, map);
    }
}
