package com.bytedance.sdk.openadsdk.p221b.p222a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;
import com.bytedance.sdk.openadsdk.core.C2891e;

/* compiled from: MyDBCallback.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.a.h */
/* loaded from: classes2.dex */
public class C2694h implements InterfaceC2441e {

    /* renamed from: a */
    public static final C2694h f9476a = new C2694h();

    /* renamed from: b */
    private volatile SQLiteDatabase f9477b;

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e
    /* renamed from: a */
    public String mo12835a() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e
    /* renamed from: b */
    public String mo12836b() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e
    /* renamed from: c */
    public String mo12837c() {
        return null;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e
    /* renamed from: d */
    public String mo12838d() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e
    /* renamed from: e */
    public String mo12839e() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e
    /* renamed from: f */
    public String mo12840f() {
        return null;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e
    /* renamed from: a */
    public SQLiteDatabase mo12834a(Context context) {
        if (this.f9477b == null) {
            synchronized (this) {
                if (this.f9477b == null) {
                    this.f9477b = C2891e.m15628a(context).mo15629a().m15672a();
                    C2457c.m13041a("---------------DB CREATE  SUCCESS------------");
                }
            }
        }
        return this.f9477b;
    }
}
