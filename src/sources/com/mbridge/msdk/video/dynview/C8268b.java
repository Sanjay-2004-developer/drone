package com.mbridge.msdk.video.dynview;

import android.view.View;
import com.mbridge.msdk.video.dynview.p404e.InterfaceC8280g;
import com.mbridge.msdk.video.dynview.p408h.C8285a;
import java.lang.ref.SoftReference;
import java.util.HashMap;
import java.util.Map;

/* compiled from: MBUIController.java */
/* renamed from: com.mbridge.msdk.video.dynview.b */
/* loaded from: classes4.dex */
public class C8268b {

    /* renamed from: b */
    private static volatile C8268b f23363b;

    /* renamed from: a */
    public Map<String, SoftReference<View>> f23364a = new HashMap();

    private C8268b() {
    }

    /* renamed from: a */
    public static C8268b m28128a() {
        C8268b c8268b;
        if (f23363b == null) {
            synchronized (C8268b.class) {
                if (f23363b == null) {
                    f23363b = new C8268b();
                }
                c8268b = f23363b;
            }
            return c8268b;
        }
        return f23363b;
    }

    /* renamed from: a */
    public final void m28129a(C8271c c8271c, InterfaceC8280g interfaceC8280g) {
        new C8285a(c8271c, interfaceC8280g, new HashMap());
    }
}
