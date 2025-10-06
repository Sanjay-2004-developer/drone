package com.bytedance.sdk.openadsdk.p221b;

/* compiled from: StatsEventRepertoryImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.n */
/* loaded from: classes2.dex */
public class C2736n {
    /* renamed from: a */
    public static String m14433a() {
        return "CREATE TABLE IF NOT EXISTS logstats (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , encrypt INTEGER default 0 , retry INTEGER default 0)";
    }

    /* renamed from: b */
    public static String m14434b() {
        return "ALTER TABLE logstats ADD COLUMN encrypt INTEGER default 0";
    }
}
