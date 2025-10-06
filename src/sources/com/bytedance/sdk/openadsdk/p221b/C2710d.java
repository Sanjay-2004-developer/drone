package com.bytedance.sdk.openadsdk.p221b;

/* compiled from: AdEventRepertoryImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.d */
/* loaded from: classes2.dex */
public class C2710d {
    /* renamed from: a */
    public static String m14280a() {
        return "CREATE TABLE IF NOT EXISTS adevent (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* renamed from: b */
    public static String m14281b() {
        return "ALTER TABLE adevent ADD COLUMN encrypt INTEGER default 0";
    }
}
