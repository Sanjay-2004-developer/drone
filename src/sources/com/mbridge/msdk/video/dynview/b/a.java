package com.mbridge.msdk.video.dynview.b;

import android.view.View;
import com.mbridge.msdk.video.dynview.c;
import com.mbridge.msdk.video.dynview.e.e;
import java.util.ArrayList;
import java.util.Map;

/* compiled from: DataEnergize.java */
/* loaded from: classes4.dex */
public class a {

    /* renamed from: b, reason: collision with root package name */
    private static volatile a f16043b;

    /* renamed from: a, reason: collision with root package name */
    public com.mbridge.msdk.video.dynview.d.a f16044a;

    private a() {
    }

    public static a a() {
        a aVar;
        if (f16043b == null) {
            synchronized (a.class) {
                if (f16043b == null) {
                    f16043b = new a();
                }
                aVar = f16043b;
            }
            return aVar;
        }
        return f16043b;
    }

    public final void a(View view, c cVar, Map map, e eVar) {
        int h2 = cVar.h();
        if (h2 == 1) {
            com.mbridge.msdk.video.dynview.j.a aVar = new com.mbridge.msdk.video.dynview.j.a();
            aVar.a(cVar, view, map, eVar);
            this.f16044a = aVar.f16138a;
        } else {
            if (h2 == 102 || h2 == 202 || h2 == 302 || h2 == 802 || h2 == 904) {
                new com.mbridge.msdk.video.dynview.j.a().b(cVar, view, map, eVar);
                return;
            }
            if (h2 == 4) {
                new com.mbridge.msdk.video.dynview.j.a().a(cVar, view, eVar);
            } else if (h2 != 5) {
                eVar.a(view, new ArrayList());
            } else {
                new com.mbridge.msdk.video.dynview.j.a().c(cVar, view, map, eVar);
            }
        }
    }

    public final void b() {
        com.mbridge.msdk.video.dynview.d.a aVar = this.f16044a;
        if (aVar != null) {
            aVar.c();
        }
    }
}
