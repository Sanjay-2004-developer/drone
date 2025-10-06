package com.bytedance.sdk.component.b.a.a.a;

import android.text.TextUtils;
import com.bytedance.sdk.component.b.a.k;
import com.bytedance.sdk.component.b.a.m;

/* compiled from: NetClient.java */
/* loaded from: classes2.dex */
public class c extends k {

    /* renamed from: h, reason: collision with root package name */
    public d f3280h;

    public c(k.a aVar) {
        super(aVar);
        this.f3280h = new d();
    }

    @Override // com.bytedance.sdk.component.b.a.k
    public com.bytedance.sdk.component.b.a.d a() {
        return this.f3280h;
    }

    @Override // com.bytedance.sdk.component.b.a.k
    public com.bytedance.sdk.component.b.a.b a(m mVar) {
        mVar.a(this);
        if (mVar == null || mVar.b() == null || mVar.b().a() == null || TextUtils.isEmpty(mVar.b().a().toString())) {
            return null;
        }
        a aVar = new a(mVar, this.f3280h);
        this.f3280h.c().add(aVar);
        return aVar;
    }
}
