package com.bytedance.sdk.openadsdk.b.a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;

/* compiled from: MyDBCallback.java */
/* loaded from: classes2.dex */
public class h implements com.bytedance.sdk.component.e.a.a.e {

    /* renamed from: a, reason: collision with root package name */
    public static final h f4651a = new h();

    /* renamed from: b, reason: collision with root package name */
    private volatile SQLiteDatabase f4652b;

    @Override // com.bytedance.sdk.component.e.a.a.e
    public String a() {
        return "loghighpriority";
    }

    @Override // com.bytedance.sdk.component.e.a.a.e
    public String b() {
        return "adevent";
    }

    @Override // com.bytedance.sdk.component.e.a.a.e
    public String c() {
        return null;
    }

    @Override // com.bytedance.sdk.component.e.a.a.e
    public String d() {
        return "logstats";
    }

    @Override // com.bytedance.sdk.component.e.a.a.e
    public String e() {
        return "logstatsbatch";
    }

    @Override // com.bytedance.sdk.component.e.a.a.e
    public String f() {
        return null;
    }

    @Override // com.bytedance.sdk.component.e.a.a.e
    public SQLiteDatabase a(Context context) {
        if (this.f4652b == null) {
            synchronized (this) {
                if (this.f4652b == null) {
                    this.f4652b = com.bytedance.sdk.openadsdk.core.e.a(context).a().a();
                    com.bytedance.sdk.component.e.a.c.c.a("---------------DB CREATE  SUCCESS------------");
                }
            }
        }
        return this.f4652b;
    }
}
