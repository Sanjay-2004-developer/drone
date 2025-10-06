package sg.bigo.ads.common.c.a;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.io.File;
import java.util.concurrent.atomic.AtomicBoolean;
import sg.bigo.ads.common.c.a.c;
import sg.bigo.ads.common.utils.t;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    static c f18359a;

    /* renamed from: b, reason: collision with root package name */
    static AtomicBoolean f18360b = new AtomicBoolean(false);

    /* renamed from: c, reason: collision with root package name */
    static SQLiteDatabase f18361c;

    /* renamed from: sg.bigo.ads.common.c.a.a$a, reason: collision with other inner class name */
    public interface InterfaceC0340a {
        void a();

        void a(String str);
    }

    public static int a(String str, ContentValues contentValues, String str2, String[] strArr) {
        b();
        SQLiteDatabase sQLiteDatabase = f18361c;
        if (sQLiteDatabase == null) {
            return 0;
        }
        try {
            return sQLiteDatabase.update(str, contentValues, str2, strArr);
        } catch (SQLException unused) {
            sg.bigo.ads.common.k.a.a(0, "DbHelper", "Failed: ".concat(String.valueOf(contentValues)));
            return 0;
        }
    }

    public static long a(String str, ContentValues contentValues) {
        b();
        if (f18361c == null || sg.bigo.ads.common.o.a.p()) {
            return 0L;
        }
        return f18361c.insert(str, null, contentValues);
    }

    public static Cursor a(String str, String str2, String[] strArr) {
        b();
        SQLiteDatabase sQLiteDatabase = f18361c;
        if (sQLiteDatabase == null) {
            return null;
        }
        return sQLiteDatabase.query(str, null, str2, strArr, null, null, null);
    }

    public static Cursor a(String str, String str2, String[] strArr, String str3, int i2) {
        b();
        SQLiteDatabase sQLiteDatabase = f18361c;
        if (sQLiteDatabase == null) {
            return null;
        }
        return sQLiteDatabase.query(str, null, str2, strArr, null, null, str3, Integer.toString(i2));
    }

    public static SQLiteDatabase a() {
        return f18361c;
    }

    public static void a(final Context context, final InterfaceC0340a interfaceC0340a) {
        c cVar = new c();
        f18359a = cVar;
        c.a aVar = new c.a(new Runnable() { // from class: sg.bigo.ads.common.c.a.a.1
            @Override // java.lang.Runnable
            public final void run() {
                String format;
                sg.bigo.ads.common.k.a.a(0, 3, "DbHelper", "init start");
                try {
                    a.f18361c = b.a(context).getWritableDatabase();
                    format = "";
                } catch (Throwable th) {
                    File databasePath = context.getDatabasePath("bigo_ads_sdk.db");
                    format = String.format("exception path:%s exists:%s isfile:%s read:%s write:%s exec:%s hidden:%s errormsg:%s", databasePath.getPath(), Boolean.valueOf(databasePath.exists()), Boolean.valueOf(databasePath.isFile()), Boolean.valueOf(databasePath.canRead()), Boolean.valueOf(databasePath.canWrite()), Boolean.valueOf(databasePath.canExecute()), Boolean.valueOf(databasePath.isHidden()), Log.getStackTraceString(th));
                    sg.bigo.ads.common.k.a.a(0, "DbHelper", format);
                    sg.bigo.ads.common.k.a.a(0, 3, "DbHelper", "deleteDatabase start");
                    context.deleteDatabase("bigo_ads_sdk.db");
                    b.a();
                    sg.bigo.ads.common.k.a.a(0, 3, "DbHelper", "deleteDatabase end");
                    try {
                        a.f18361c = b.a(context).getWritableDatabase();
                    } catch (Throwable th2) {
                        sg.bigo.ads.common.k.a.a(0, "DbHelper", "can't get db final," + th2.getMessage());
                        a.f18361c = null;
                    }
                }
                a.f18360b.set(true);
                a.f18359a = null;
                if (a.f18361c != null) {
                    interfaceC0340a.a();
                } else {
                    interfaceC0340a.a(format);
                }
                sg.bigo.ads.common.k.a.a(0, 3, "DbHelper", "init end");
            }
        });
        Runnable runnable = aVar.f18372b;
        synchronized (cVar.f18366b) {
            cVar.f18365a.add(runnable);
        }
        cVar.f18367c.execute(new Runnable() { // from class: sg.bigo.ads.common.c.a.c.1

            /* renamed from: a */
            final /* synthetic */ a f18368a;

            /* renamed from: b */
            final /* synthetic */ Runnable f18369b;

            AnonymousClass1(a aVar2, Runnable runnable2) {
                r2 = aVar2;
                r3 = runnable2;
            }

            @Override // java.lang.Runnable
            public final void run() {
                r2.run();
                r3.run();
                synchronized (c.this.f18366b) {
                    c.this.f18365a.remove(r3);
                }
            }
        });
    }

    public static int b(String str, String str2, String[] strArr) {
        b();
        SQLiteDatabase sQLiteDatabase = f18361c;
        if (sQLiteDatabase == null) {
            return 0;
        }
        return sQLiteDatabase.delete(str, str2, strArr);
    }

    public static long b(String str, ContentValues contentValues) {
        b();
        if (f18361c == null || sg.bigo.ads.common.o.a.p()) {
            return 0L;
        }
        return f18361c.insertWithOnConflict(str, null, contentValues, 5);
    }

    public static void b() {
        Runnable poll;
        c cVar = f18359a;
        if (cVar == null || f18360b.get()) {
            return;
        }
        while (true) {
            synchronized (cVar.f18366b) {
                poll = cVar.f18365a.poll();
            }
            if (poll == null) {
                return;
            } else {
                poll.run();
            }
        }
    }

    public static void c() {
        t.a();
    }
}
