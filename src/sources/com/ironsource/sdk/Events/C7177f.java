package com.ironsource.sdk.Events;

import android.util.Log;
import com.ironsource.eventsTracker.C6918a;
import com.ironsource.eventsTracker.C6919b;
import com.ironsource.sdk.Events.C7179h;
import com.ironsource.sdk.constants.C7199b;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.sdk.Events.f */
/* loaded from: classes3.dex */
public class C7177f {

    /* renamed from: b */
    private static C7177f f17163b;

    /* renamed from: a */
    private C6919b f17164a;

    private C7177f() {
    }

    /* renamed from: a */
    private static C7177f m22888a() {
        if (f17163b == null) {
            f17163b = new C7177f();
        }
        return f17163b;
    }

    /* renamed from: a */
    public static void m22889a(C6918a c6918a, C7175d c7175d) {
        if (c6918a != null) {
            try {
                m22888a().f17164a = new C6919b(c6918a, c7175d);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    /* renamed from: a */
    public static void m22890a(C7179h.a aVar) {
        m22891a(aVar, new HashMap());
    }

    /* renamed from: a */
    public static void m22891a(C7179h.a aVar, Map<String, Object> map) {
        C6919b c6919b = m22888a().f17164a;
        if (c6919b == null) {
            Log.d(C7199b.f17724a, C7199b.f17723S);
            return;
        }
        if (map != null) {
            map.put("eventid", Integer.valueOf(aVar.f17192b));
        }
        c6919b.m20679a(aVar.f17191a, map);
    }
}
