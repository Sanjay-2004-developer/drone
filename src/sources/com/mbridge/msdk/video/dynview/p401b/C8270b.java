package com.mbridge.msdk.video.dynview.p401b;

import android.view.View;
import com.mbridge.msdk.video.dynview.C8271c;
import com.mbridge.msdk.video.dynview.p413j.C8293b;
import java.util.Map;

/* compiled from: UIEnergize.java */
/* renamed from: com.mbridge.msdk.video.dynview.b.b */
/* loaded from: classes4.dex */
public class C8270b {

    /* renamed from: a */
    private static volatile C8270b f23367a;

    private C8270b() {
    }

    /* renamed from: a */
    public static C8270b m28133a() {
        C8270b c8270b;
        if (f23367a == null) {
            synchronized (C8270b.class) {
                if (f23367a == null) {
                    f23367a = new C8270b();
                }
                c8270b = f23367a;
            }
            return c8270b;
        }
        return f23367a;
    }

    /* renamed from: a */
    public final void m28134a(View view, C8271c c8271c, Map<String, Object> map) {
        if (c8271c == null) {
            return;
        }
        int m28142h = c8271c.m28142h();
        if (m28142h == 1) {
            new C8293b().m28277a(view, map);
            return;
        }
        if (m28142h == 102 || m28142h == 202 || m28142h == 302 || m28142h == 802 || m28142h == 904) {
            new C8293b().m28276a(view, c8271c, map);
            return;
        }
        if (m28142h == 3) {
            new C8293b().m28275a(view, c8271c);
        } else if (m28142h == 4) {
            new C8293b().m28278b(view, c8271c, map);
        } else {
            if (m28142h != 5) {
                return;
            }
            new C8293b();
        }
    }
}
