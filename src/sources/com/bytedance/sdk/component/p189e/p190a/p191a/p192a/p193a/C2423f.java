package com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a;

import android.content.Context;
import com.bytedance.sdk.component.p189e.p190a.C2480i;
import com.bytedance.sdk.component.p189e.p190a.p200d.p202b.C2463a;

/* compiled from: StatsBatchLogEventRepoImpl.java */
/* renamed from: com.bytedance.sdk.component.e.a.a.a.a.f */
/* loaded from: classes2.dex */
public class C2423f extends C2424g {
    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2424g
    /* renamed from: a */
    public byte mo12805a() {
        return (byte) 1;
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2424g
    /* renamed from: c */
    public byte mo12806c() {
        return (byte) 3;
    }

    public C2423f(Context context, C2463a c2463a) {
        super(context, c2463a);
    }

    @Override // com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.C2424g, com.bytedance.sdk.component.p189e.p190a.p191a.p192a.p193a.AbstractC2420c
    /* renamed from: b */
    public String mo12794b() {
        return C2480i.m13173g().m13189d().mo12839e();
    }

    /* renamed from: a */
    public static String m12807a(String str) {
        return "CREATE TABLE IF NOT EXISTS " + str + " (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }
}
