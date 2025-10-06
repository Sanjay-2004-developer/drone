package com.bytedance.sdk.openadsdk.p221b;

/* compiled from: StatsBatchEventRepertoryImpl.java */
/* renamed from: com.bytedance.sdk.openadsdk.b.m */
/* loaded from: classes2.dex */
public class C2735m {
    /* renamed from: a */
    public static String m14431a() {
        return "CREATE TABLE IF NOT EXISTS logstatsbatch (_id INTEGER PRIMARY KEY AUTOINCREMENT,id TEXT UNIQUE,value TEXT ,gen_time TEXT , retry INTEGER default 0 , encrypt INTEGER default 0)";
    }

    /* renamed from: b */
    public static String m14432b() {
        return "ALTER TABLE logstatsbatch ADD COLUMN encrypt INTEGER default 0";
    }
}
