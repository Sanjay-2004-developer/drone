package com.bytedance.sdk.openadsdk.p221b;

/* compiled from: HighPriorityEventRepertoryImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.h */
/* loaded from: classes2.dex */
public class C2730h extends C2710d {
    /* renamed from: c */
    public static String m14381c() {
        return "CREATE TABLE IF NOT EXISTS loghighpriority (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* renamed from: d */
    public static String m14382d() {
        return "ALTER TABLE loghighpriority ADD COLUMN encrypt INTEGER default 0";
    }
}
