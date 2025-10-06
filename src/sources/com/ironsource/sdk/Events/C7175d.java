package com.ironsource.sdk.Events;

import android.content.Context;
import android.text.TextUtils;
import com.ironsource.eventsTracker.InterfaceC6920c;
import com.ironsource.network.C7168c;
import com.ironsource.sdk.constants.C7199b;
import com.ironsource.sdk.utils.C7291a;
import com.ironsource.sdk.utils.SDKUtils;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.ironsource.sdk.Events.d */
/* loaded from: classes3.dex */
public class C7175d implements InterfaceC6920c {

    /* renamed from: a */
    private static Map<String, Object> f17157a = new HashMap();

    /* renamed from: com.ironsource.sdk.Events.d$b */
    public static class b {

        /* renamed from: a */
        String f17158a;

        /* renamed from: b */
        String f17159b;

        /* renamed from: c */
        String f17160c;

        /* renamed from: d */
        Context f17161d;

        /* renamed from: e */
        String f17162e;

        /* renamed from: a */
        b m22882a(Context context) {
            this.f17161d = context;
            return this;
        }

        /* renamed from: a */
        b m22883a(String str) {
            this.f17159b = str;
            return this;
        }

        /* renamed from: a */
        public C7175d m22884a() {
            return new C7175d(this);
        }

        /* renamed from: b */
        b m22885b(String str) {
            this.f17160c = str;
            return this;
        }

        /* renamed from: c */
        b m22886c(String str) {
            this.f17158a = str;
            return this;
        }

        /* renamed from: d */
        b m22887d(String str) {
            this.f17162e = str;
            return this;
        }
    }

    private C7175d(b bVar) {
        m22880a(bVar);
        m22879a(bVar.f17161d);
    }

    /* renamed from: a */
    private void m22879a(Context context) {
        f17157a.put(C7199b.f17728e, C7168c.m22853b(context));
    }

    /* renamed from: a */
    private void m22880a(b bVar) {
        Context context = bVar.f17161d;
        C7291a m23815b = C7291a.m23815b(context);
        f17157a.put(C7199b.f17732i, SDKUtils.encodeString(m23815b.m23822e()));
        f17157a.put(C7199b.f17733j, SDKUtils.encodeString(m23815b.m23823f()));
        f17157a.put(C7199b.f17734k, Integer.valueOf(m23815b.m23818a()));
        f17157a.put(C7199b.f17735l, SDKUtils.encodeString(m23815b.m23821d()));
        f17157a.put(C7199b.f17736m, SDKUtils.encodeString(m23815b.m23820c()));
        f17157a.put(C7199b.f17727d, SDKUtils.encodeString(context.getPackageName()));
        f17157a.put(C7199b.f17729f, SDKUtils.encodeString(bVar.f17159b));
        f17157a.put("sessionid", SDKUtils.encodeString(bVar.f17158a));
        f17157a.put(C7199b.f17725b, SDKUtils.encodeString(SDKUtils.getSDKVersion()));
        f17157a.put(C7199b.f17737n, "prod");
        f17157a.put("origin", "n");
        if (TextUtils.isEmpty(bVar.f17162e)) {
            return;
        }
        f17157a.put(C7199b.f17731h, SDKUtils.encodeString(bVar.f17162e));
    }

    /* renamed from: a */
    public static void m22881a(String str) {
        f17157a.put(C7199b.f17728e, SDKUtils.encodeString(str));
    }

    @Override // com.ironsource.eventsTracker.InterfaceC6920c
    /* renamed from: a */
    public Map<String, Object> mo20680a() {
        return f17157a;
    }
}
