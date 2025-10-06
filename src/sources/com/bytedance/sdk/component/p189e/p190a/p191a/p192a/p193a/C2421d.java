package com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a;

import android.content.Context;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p191a.InterfaceC2441e;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;

/* compiled from: HighPriorityAdEventRepoImpl.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.a.d */
/* loaded from: classes2.dex */
public class C2421d extends C2418a {
    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2418a
    /* renamed from: c */
    public byte mo12796c() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2418a
    /* renamed from: d */
    public byte mo12797d() {
        return (byte) 0;
    }

    public C2421d(Context context, C2463a c2463a) {
        super(context, c2463a);
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2418a, com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.AbstractC2420c
    /* renamed from: b */
    public String mo12794b() {
        InterfaceC2441e m13189d = C2480i.m13173g().m13189d();
        if (m13189d != null) {
            return m13189d.mo12835a();
        }
        return null;
    }

    /* renamed from: c */
    public static String m12804c(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
