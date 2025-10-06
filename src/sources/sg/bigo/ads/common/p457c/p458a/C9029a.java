package sg.bigo.ads.common.p457c.p458a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.p457c.p458a.C9031c;
import sg.bigo.ads.common.p470k.C9080a;
import sg.bigo.ads.common.p477o.C9108a;
import sg.bigo.ads.common.utils.C9135t;

/* renamed from: sg.bigo.ads.common.c.a.a */
/* loaded from: classes4.dex */
public final class C9029a {

    /* renamed from: a */
    static C9031c f26131a;

    /* renamed from: b */
    static AtomicBoolean f26132b = new AtomicBoolean(false);

    /* renamed from: c */
    static SQLiteDatabase f26133c;

    /* renamed from: sg.bigo.ads.common.c.a.a$a */
    public interface a {
        /* renamed from: a */
        void mo30274a();

        /* renamed from: a */
        void mo30275a(String str);
    }

    /* renamed from: a */
    public static int m30264a(String str, ContentValues contentValues, String str2, String[] strArr) {
        m30272b();
        SQLiteDatabase sQLiteDatabase = f26133c;
        if (sQLiteDatabase == null) {
            return 0;
        }
        try {
            return sQLiteDatabase.update(str, contentValues, str2, strArr);
        } catch (SQLException unused) {
            C9080a.m30532a(0, "DbHelper", "Failed: ".concat(String.valueOf(contentValues)));
            return 0;
        }
    }

    /* renamed from: a */
    public static long m30265a(String str, ContentValues contentValues) {
        m30272b();
        if (f26133c == null || C9108a.m30652p()) {
            return 0L;
        }
        return f26133c.insert(str, null, contentValues);
    }

    /* renamed from: a */
    public static Cursor m30266a(String str, String str2, String[] strArr) {
        m30272b();
        SQLiteDatabase sQLiteDatabase = f26133c;
        if (sQLiteDatabase == null) {
            return null;
        }
        return sQLiteDatabase.query(str, null, str2, strArr, null, null, null);
    }

    /* renamed from: a */
    public static Cursor m30267a(String str, String str2, String[] strArr, String str3, int i2) {
        m30272b();
        SQLiteDatabase sQLiteDatabase = f26133c;
        if (sQLiteDatabase == null) {
            return null;
        }
        return sQLiteDatabase.query(str, null, str2, strArr, null, null, str3, Integer.toString(i2));
    }

    /* renamed from: a */
    public static SQLiteDatabase m30268a() {
        return f26133c;
    }

    /* renamed from: a */
    public static void m30269a(final Context context, final a aVar) {
        C9031c c9031c = new C9031c();
        f26131a = c9031c;
        C9031c.a aVar2 = new C9031c.a(new Runnable() { // from class: sg.bigo.ads.common.c.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                String format;
                C9080a.m30531a(0, 3, "DbHelper", "init start");
                try {
                    C9029a.f26133c = C9030b.m30276a(context).getWritableDatabase();
                    format = "";
                } catch (Throwable th) {
                    File databasePath = context.getDatabasePath("bigo_ads_sdk.db");
                    format = String.format("exception path:%s exists:%s isfile:%s read:%s write:%s exec:%s hidden:%s errormsg:%s", databasePath.getPath(), Boolean.valueOf(databasePath.exists()), Boolean.valueOf(databasePath.isFile()), Boolean.valueOf(databasePath.canRead()), Boolean.valueOf(databasePath.canWrite()), Boolean.valueOf(databasePath.canExecute()), Boolean.valueOf(databasePath.isHidden()), Log.getStackTraceString(th));
                    C9080a.m30532a(0, "DbHelper", format);
                    C9080a.m30531a(0, 3, "DbHelper", "deleteDatabase start");
                    context.deleteDatabase("bigo_ads_sdk.db");
                    C9030b.m30277a();
                    C9080a.m30531a(0, 3, "DbHelper", "deleteDatabase end");
                    try {
                        C9029a.f26133c = C9030b.m30276a(context).getWritableDatabase();
                    } catch (Throwable th2) {
                        C9080a.m30532a(0, "DbHelper", "can't get db final," + th2.getMessage());
                        C9029a.f26133c = null;
                    }
                }
                C9029a.f26132b.set(true);
                C9029a.f26131a = null;
                if (C9029a.f26133c != null) {
                    aVar.mo30274a();
                } else {
                    aVar.mo30275a(format);
                }
                C9080a.m30531a(0, 3, "DbHelper", "init end");
            }
        });
        Runnable runnable = aVar2.f26144b;
        synchronized (c9031c.f26138b) {
            c9031c.f26137a.add(runnable);
        }
        c9031c.f26139c.execute(new Runnable() { // from class: sg.bigo.ads.common.c.a.c.1

            /* renamed from: a */
            final /* synthetic */ a f26140a;

            /* renamed from: b */
            final /* synthetic */ Runnable f26141b;

            AnonymousClass1(a aVar22, Runnable runnable2) {
                r2 = aVar22;
                r3 = runnable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r2.run();
                r3.run();
                synchronized (C9031c.this.f26138b) {
                    C9031c.this.f26137a.remove(r3);
                }
            }
        });
    }

    /* renamed from: b */
    public static int m30270b(String str, String str2, String[] strArr) {
        m30272b();
        SQLiteDatabase sQLiteDatabase = f26133c;
        if (sQLiteDatabase == null) {
            return 0;
        }
        return sQLiteDatabase.delete(str, str2, strArr);
    }

    /* renamed from: b */
    public static long m30271b(String str, ContentValues contentValues) {
        m30272b();
        if (f26133c == null || C9108a.m30652p()) {
            return 0L;
        }
        return f26133c.insertWithOnConflict(str, null, contentValues, 5);
    }

    /* renamed from: b */
    public static void m30272b() {
        Runnable poll;
        C9031c c9031c = f26131a;
        if (c9031c == null || f26132b.get()) {
            return;
        }
        while (true) {
            synchronized (c9031c.f26138b) {
                poll = c9031c.f26137a.poll();
            }
            if (poll == null) {
                return;
            } else {
                poll.run();
            }
        }
    }

    /* renamed from: c */
    public static void m30273c() {
        C9135t.m30806a();
    }
}
