package com.bytedance.sdk.component.d.d;

import android.text.TextUtils;

/* compiled from: CacheKeyVisitor.java */
/* loaded from: classes2.dex */
public class c extends a {
    @Override // com.bytedance.sdk.component.d.d.i
    public String a() {
        return "generate_key";
    }

    @Override // com.bytedance.sdk.component.d.d.i
    public void a(com.bytedance.sdk.component.d.c.c cVar) {
        if (TextUtils.isEmpty(cVar.e())) {
            com.bytedance.sdk.component.d.l e2 = cVar.s().e();
            cVar.b(e2.a(cVar));
            cVar.a(e2.b(cVar));
        }
        cVar.a(new g());
    }
}
