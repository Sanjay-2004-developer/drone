package com.apm.insight.e;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.i;
import com.apm.insight.l.q;

/* loaded from: classes.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    private static volatile a f944a;

    /* renamed from: b, reason: collision with root package name */
    private com.apm.insight.e.b.b f945b;

    /* renamed from: c, reason: collision with root package name */
    private SQLiteDatabase f946c;

    private a() {
    }

    public static a a() {
        if (f944a == null) {
            synchronized (a.class) {
                if (f944a == null) {
                    f944a = new a();
                }
            }
        }
        return f944a;
    }

    private void b() {
        if (this.f945b == null) {
            a(i.g());
        }
    }

    public synchronized void a(Context context) {
        try {
            this.f946c = new b(context).getWritableDatabase();
        } catch (Throwable th) {
            q.b(th);
        }
        this.f945b = new com.apm.insight.e.b.b();
    }

    public synchronized void a(com.apm.insight.e.a.a aVar) {
        b();
        com.apm.insight.e.b.b bVar = this.f945b;
        if (bVar != null) {
            bVar.a(this.f946c, aVar);
        }
    }

    public synchronized boolean a(String str) {
        b();
        com.apm.insight.e.b.b bVar = this.f945b;
        if (bVar == null) {
            return false;
        }
        return bVar.a(this.f946c, str);
    }
}
