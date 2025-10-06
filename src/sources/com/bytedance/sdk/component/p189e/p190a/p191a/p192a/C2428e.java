package com.bytedance.sdk.component.p189e.p190a.p191a.p192a;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e;
import com.bytedance.sdk.component.p189e.p190a.p199c.C2457c;

/* compiled from: MyDBCallback.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.e */
/* loaded from: classes2.dex */
public class C2428e implements InterfaceC2441e {

    /* renamed from: a */
    public static final C2428e f8301a = new C2428e();

    /* renamed from: b */
    private volatile SQLiteDatabase f8302b;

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
        if (this.f8302b == null) {
            synchronized (this) {
                if (this.f8302b == null) {
                    this.f8302b = new C2427d(context).getWritableDatabase();
                    C2457c.m13041a("---------------DB CREATE  SUCCESS------------");
                }
            }
        }
        return this.f8302b;
    }
}
