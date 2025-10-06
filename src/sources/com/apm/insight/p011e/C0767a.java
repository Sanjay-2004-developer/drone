package com.apm.insight.p011e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.C0790i;
import com.apm.insight.p011e.p012a.C0768a;
import com.apm.insight.p011e.p013b.C0771b;
import com.apm.insight.p020l.C0828q;

/* renamed from: com.apm.insight.e.a */
/* loaded from: classes.dex */
public class C0767a {

    /* renamed from: a */
    private static volatile C0767a f1107a;

    /* renamed from: b */
    private C0771b f1108b;

    /* renamed from: c */
    private SQLiteDatabase f1109c;

    private C0767a() {
    }

    /* renamed from: a */
    public static C0767a m1274a() {
        if (f1107a == null) {
            synchronized (C0767a.class) {
                if (f1107a == null) {
                    f1107a = new C0767a();
                }
            }
        }
        return f1107a;
    }

    /* renamed from: b */
    private void m1275b() {
        if (this.f1108b == null) {
            m1276a(C0790i.m1486g());
        }
    }

    /* renamed from: a */
    public synchronized void m1276a(Context context) {
        try {
            this.f1109c = new C0769b(context).getWritableDatabase();
        } catch (Throwable th) {
            C0828q.m1779b(th);
        }
        this.f1108b = new C0771b();
    }

    /* renamed from: a */
    public synchronized void m1277a(C0768a c0768a) {
        m1275b();
        C0771b c0771b = this.f1108b;
        if (c0771b != null) {
            c0771b.mo1283a(this.f1109c, c0768a);
        }
    }

    /* renamed from: a */
    public synchronized boolean m1278a(String str) {
        m1275b();
        C0771b c0771b = this.f1108b;
        if (c0771b == null) {
            return false;
        }
        return c0771b.m1284a(this.f1109c, str);
    }
}
