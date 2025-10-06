package com.iab.omid.library.amazon;

import android.content.Context;
import com.iab.omid.library.amazon.internal.f;
import com.iab.omid.library.amazon.internal.h;
import com.iab.omid.library.amazon.utils.e;
import com.iab.omid.library.amazon.utils.g;

/* loaded from: classes3.dex */
public class b {

    /* renamed from: a, reason: collision with root package name */
    private boolean f7929a;

    private void b(Context context) {
        g.a(context, "Application Context cannot be null");
    }

    String a() {
        return "1.4.3-Amazon";
    }

    void a(Context context) {
        b(context);
        if (b()) {
            return;
        }
        a(true);
        h.c().a(context);
        com.iab.omid.library.amazon.internal.b.g().a(context);
        com.iab.omid.library.amazon.utils.a.a(context);
        com.iab.omid.library.amazon.utils.c.a(context);
        e.a(context);
        f.b().a(context);
        com.iab.omid.library.amazon.internal.a.a().a(context);
    }

    void a(boolean z) {
        this.f7929a = z;
    }

    boolean b() {
        return this.f7929a;
    }

    void c() {
        g.a();
        com.iab.omid.library.amazon.internal.a.a().d();
    }
}
