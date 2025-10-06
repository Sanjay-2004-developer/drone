package com.mbridge.msdk.video.dynview.p401b;

import android.view.View;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.p403d.InterfaceC8273a;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8278e;
import com.mbridge.msdk.video.dynview.p413j.C8292a;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: DataEnergize.java */
/* renamed from: com.mbridge.msdk.video.dynview.b.a */
/* loaded from: classes4.dex */
public class C8269a {

    /* renamed from: b */
    private static volatile C8269a f23365b;

    /* renamed from: a */
    public InterfaceC8273a f23366a;

    private C8269a() {
    }

    /* renamed from: a */
    public static C8269a m28130a() {
        C8269a c8269a;
        if (f23365b == null) {
            synchronized (C8269a.class) {
                if (f23365b == null) {
                    f23365b = new C8269a();
                }
                c8269a = f23365b;
            }
            return c8269a;
        }
        return f23365b;
    }

    /* renamed from: a */
    public final void m28131a(View view, C8271c c8271c, Map map, InterfaceC8278e interfaceC8278e) {
        int m28142h = c8271c.m28142h();
        if (m28142h == 1) {
            C8292a c8292a = new C8292a();
            c8292a.m28270a(c8271c, view, map, interfaceC8278e);
            this.f23366a = c8292a.f23460a;
        } else {
            if (m28142h == 102 || m28142h == 202 || m28142h == 302 || m28142h == 802 || m28142h == 904) {
                new C8292a().m28271b(c8271c, view, map, interfaceC8278e);
                return;
            }
            if (m28142h == 4) {
                new C8292a().m28269a(c8271c, view, interfaceC8278e);
            } else if (m28142h != 5) {
                interfaceC8278e.mo28185a(view, new ArrayList());
            } else {
                new C8292a().m28272c(c8271c, view, map, interfaceC8278e);
            }
        }
    }

    /* renamed from: b */
    public final void m28132b() {
        InterfaceC8273a interfaceC8273a = this.f23366a;
        if (interfaceC8273a != null) {
            interfaceC8273a.mo28180c();
        }
    }
}
