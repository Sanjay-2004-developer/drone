package com.bytedance.sdk.component.e.a.a.a;

import android.content.Context;
import com.bytedance.sdk.component.e.a.a.a.b;

/* compiled from: DBAdapter.java */
/* loaded from: classes2.dex */
public class a extends b {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f3628a;

    @Override // com.bytedance.sdk.component.e.a.a.a.b
    public /* bridge */ /* synthetic */ b.C0122b a() {
        return super.a();
    }

    public static a a(Context context) {
        if (f3628a == null) {
            synchronized (a.class) {
                if (f3628a == null) {
                    f3628a = new a(context);
                }
            }
        }
        return f3628a;
    }

    private a(Context context) {
        super(context);
    }
}
