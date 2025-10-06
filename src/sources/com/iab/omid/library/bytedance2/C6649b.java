package com.iab.omid.library.bytedance2;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.C6656a;
import com.iab.omid.library.bytedance2.internal.C6657b;
import com.iab.omid.library.bytedance2.internal.C6661f;
import com.iab.omid.library.bytedance2.internal.C6663h;
import com.iab.omid.library.bytedance2.utils.C6671a;
import com.iab.omid.library.bytedance2.utils.C6673c;
import com.iab.omid.library.bytedance2.utils.C6675e;
import com.iab.omid.library.bytedance2.utils.C6677g;

/* renamed from: com.iab.omid.library.bytedance2.b */
/* loaded from: classes3.dex */
public class C6649b {

    /* renamed from: a */
    private boolean f14054a;

    /* renamed from: b */
    private void m19579b(Context context) {
        C6677g.m19726a(context, "Application Context cannot be null");
    }

    /* renamed from: a */
    String m19580a() {
        return "1.4.4-Bytedance2";
    }

    /* renamed from: a */
    void m19581a(Context context) {
        m19579b(context);
        if (m19583b()) {
            return;
        }
        m19582a(true);
        C6663h.m19650c().m19651a(context);
        C6657b.m19606g().m19618a(context);
        C6671a.m19690a(context);
        C6673c.m19698a(context);
        C6675e.m19720a(context);
        C6661f.m19628b().m19630a(context);
        C6656a.m19600a().m19602a(context);
    }

    /* renamed from: a */
    void m19582a(boolean z) {
        this.f14054a = z;
    }

    /* renamed from: b */
    boolean m19583b() {
        return this.f14054a;
    }

    /* renamed from: c */
    void m19584c() {
        C6677g.m19723a();
        C6656a.m19600a().m19605d();
    }
}
