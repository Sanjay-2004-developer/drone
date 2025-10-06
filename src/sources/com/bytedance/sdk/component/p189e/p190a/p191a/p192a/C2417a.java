package com.bytedance.sdk.component.p189e.p190a.p191a.p192a;

import android.content.Context;
import com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2425b;

/* compiled from: DBAdapter.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.a */
/* loaded from: classes2.dex */
public class C2417a extends C2425b {

    /* renamed from: a */
    private static volatile C2417a f8284a;

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.C2425b
    /* renamed from: a */
    public /* bridge */ /* synthetic */ C2425b.b mo12785a() {
        return super.mo12785a();
    }

    /* renamed from: a */
    public static C2417a m12784a(Context context) {
        if (f8284a == null) {
            synchronized (C2417a.class) {
                if (f8284a == null) {
                    f8284a = new C2417a(context);
                }
            }
        }
        return f8284a;
    }

    private C2417a(Context context) {
        super(context);
    }
}
