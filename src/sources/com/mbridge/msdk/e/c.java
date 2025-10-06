package com.mbridge.msdk.e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.util.List;

/* compiled from: DatabaseManager.java */
/* loaded from: classes3.dex */
final class c {

    /* renamed from: a, reason: collision with root package name */
    private final b f13147a;

    /* renamed from: b, reason: collision with root package name */
    private final String f13148b;

    /* renamed from: c, reason: collision with root package name */
    private final Object f13149c = new Object();

    public c(b bVar, String str) {
        this.f13147a = bVar;
        this.f13148b = str;
    }

    private static boolean a(SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase == null || !sQLiteDatabase.isOpen() || sQLiteDatabase.isReadOnly();
    }

    public final long a(i iVar) {
        synchronized (this.f13149c) {
            long j2 = -1;
            if (y.a(this.f13147a)) {
                return -1L;
            }
            SQLiteDatabase writableDatabase = this.f13147a.getWritableDatabase();
            if (a(writableDatabase)) {
                return -1L;
            }
            try {
                try {
                    d(writableDatabase);
                    ContentValues contentValues = new ContentValues(16);
                    e c2 = iVar.c();
                    contentValues.put("name", c2.a());
                    contentValues.put("type", Integer.valueOf(c2.b()));
                    contentValues.put("time_stamp", Long.valueOf(c2.f()));
                    contentValues.put("properties", c2.d().toString());
                    contentValues.put("priority", Integer.valueOf(c2.c()));
                    contentValues.put("state", Integer.valueOf(iVar.e()));
                    contentValues.put("report_count", Integer.valueOf(iVar.d()));
                    contentValues.put("uuid", c2.e());
                    int i2 = 0;
                    contentValues.put("ignore_max_timeout", Integer.valueOf(c2.j() ? 0 : 1));
                    if (!c2.k()) {
                        i2 = 1;
                    }
                    contentValues.put("ignore_max_retry_times", Integer.valueOf(i2));
                    contentValues.put("invalid_time", Long.valueOf(iVar.g()));
                    j2 = writableDatabase.insert(this.f13148b, null, contentValues);
                    c(writableDatabase);
                } catch (Exception e2) {
                    if (a.f13036a) {
                        Log.e("TrackManager", "insert: " + e2.getMessage());
                    }
                }
                return j2;
            } finally {
                b(writableDatabase);
            }
        }
    }

    public final List<i> a(int i2) {
        List<i> list;
        Cursor query;
        synchronized (this.f13149c) {
            Cursor cursor = null;
            List<i> list2 = null;
            cursor = null;
            if (y.a(this.f13147a)) {
                return null;
            }
            SQLiteDatabase readableDatabase = this.f13147a.getReadableDatabase();
            if (a(readableDatabase)) {
                return null;
            }
            try {
                try {
                    d(readableDatabase);
                    query = readableDatabase.query(this.f13148b, null, "state = ? OR state = ?", new String[]{String.valueOf(0), String.valueOf(3)}, null, null, "priority DESC", String.valueOf(i2));
                } catch (Exception e2) {
                    e = e2;
                    list = null;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                list2 = y.b(query);
                c(readableDatabase);
                b(readableDatabase);
                y.a(query);
            } catch (Exception e3) {
                e = e3;
                List<i> list3 = list2;
                cursor = query;
                list = list3;
                if (a.f13036a) {
                    Log.e("TrackManager", "getAvailable: " + e.getMessage());
                }
                b(readableDatabase);
                y.a(cursor);
                list2 = list;
                return list2;
            } catch (Throwable th2) {
                th = th2;
                cursor = query;
                b(readableDatabase);
                y.a(cursor);
                throw th;
            }
            return list2;
        }
    }

    public final int a() {
        synchronized (this.f13149c) {
            int i2 = 0;
            if (y.a(this.f13147a)) {
                return 0;
            }
            SQLiteDatabase readableDatabase = this.f13147a.getReadableDatabase();
            if (a(readableDatabase)) {
                return 0;
            }
            Cursor cursor = null;
            try {
                try {
                    d(readableDatabase);
                    cursor = readableDatabase.query(this.f13148b, null, "state = ? OR state = ?", new String[]{String.valueOf(3), String.valueOf(0)}, null, null, null, null);
                    if (cursor != null && cursor.moveToNext()) {
                        i2 = Math.max(cursor.getCount(), 0);
                    }
                    c(readableDatabase);
                    b(readableDatabase);
                } catch (Exception e2) {
                    if (a.f13036a) {
                        Log.e("TrackManager", "getAvailableCount: " + e2.getMessage());
                    }
                    b(readableDatabase);
                }
                y.a(cursor);
                return i2;
            } catch (Throwable th) {
                b(readableDatabase);
                y.a(cursor);
                throw th;
            }
        }
    }

    public final void a(List<i> list) {
        synchronized (this.f13149c) {
            if (!y.a(this.f13147a) && !y.a((List<?>) list)) {
                SQLiteDatabase writableDatabase = this.f13147a.getWritableDatabase();
                if (a(writableDatabase)) {
                    return;
                }
                try {
                    try {
                        d(writableDatabase);
                        for (i iVar : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("state", (Integer) 1);
                            writableDatabase.update(this.f13148b, contentValues, "uuid = ?", new String[]{iVar.f()});
                        }
                        c(writableDatabase);
                    } catch (Exception e2) {
                        if (a.f13036a) {
                            Log.e("TrackManager", "updateReportStateReporting: " + e2.getMessage());
                        }
                    }
                } finally {
                    b(writableDatabase);
                }
            }
        }
    }

    public final void b(List<i> list) {
        synchronized (this.f13149c) {
            if (!y.a(this.f13147a) && !y.a((List<?>) list)) {
                SQLiteDatabase writableDatabase = this.f13147a.getWritableDatabase();
                if (a(writableDatabase)) {
                    return;
                }
                try {
                    try {
                        d(writableDatabase);
                        for (i iVar : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("state", (Integer) 2);
                            writableDatabase.update(this.f13148b, contentValues, "uuid = ?", new String[]{iVar.f()});
                        }
                        c(writableDatabase);
                    } catch (Exception e2) {
                        if (a.f13036a) {
                            Log.e("TrackManager", "updateReportStateSuccess: " + e2.getMessage());
                        }
                    }
                } finally {
                    b(writableDatabase);
                }
            }
        }
    }

    public final void c(List<i> list) {
        synchronized (this.f13149c) {
            if (!y.a(this.f13147a) && !y.a((List<?>) list)) {
                SQLiteDatabase writableDatabase = this.f13147a.getWritableDatabase();
                if (a(writableDatabase)) {
                    return;
                }
                try {
                    try {
                        d(writableDatabase);
                        for (i iVar : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("state", Integer.valueOf(iVar.e()));
                            contentValues.put("report_count", Integer.valueOf(iVar.d()));
                            writableDatabase.update(this.f13148b, contentValues, "uuid = ?", new String[]{iVar.f()});
                        }
                        c(writableDatabase);
                    } catch (Exception e2) {
                        if (a.f13036a) {
                            Log.e("TrackManager", "updateReportStateFailed: " + e2.getMessage());
                        }
                    }
                } finally {
                    b(writableDatabase);
                }
            }
        }
    }

    public final int b() {
        synchronized (this.f13149c) {
            int i2 = -1;
            if (y.a(this.f13147a)) {
                return -1;
            }
            SQLiteDatabase writableDatabase = this.f13147a.getWritableDatabase();
            try {
                if (a(writableDatabase)) {
                    return -1;
                }
                try {
                    d(writableDatabase);
                    i2 = writableDatabase.delete(this.f13148b, "state = ? OR state = ?", new String[]{String.valueOf(-1), String.valueOf(2)});
                    c(writableDatabase);
                } catch (Exception e2) {
                    if (a.f13036a) {
                        Log.e("TrackManager", "deleteInvalidEvents: " + e2.getMessage());
                    }
                }
                return i2;
            } finally {
                b(writableDatabase);
            }
        }
    }

    public final void c() {
        synchronized (this.f13149c) {
            if (y.a(this.f13147a)) {
                return;
            }
            SQLiteDatabase writableDatabase = this.f13147a.getWritableDatabase();
            if (a(writableDatabase)) {
                return;
            }
            try {
                try {
                    d(writableDatabase);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("state", (Integer) 3);
                    writableDatabase.update(this.f13148b, contentValues, "state = ?", new String[]{String.valueOf(1)});
                    c(writableDatabase);
                } catch (Exception e2) {
                    if (a.f13036a) {
                        Log.e("TrackManager", "updateReportStateForReporting: " + e2.getMessage());
                    }
                }
            } finally {
                b(writableDatabase);
            }
        }
    }

    private static void b(SQLiteDatabase sQLiteDatabase) {
        if (y.a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.endTransaction();
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "endTransaction: ", e2);
            }
        }
    }

    private static void c(SQLiteDatabase sQLiteDatabase) {
        if (y.a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "transactionSuccess: ", e2);
            }
        }
    }

    private static void d(SQLiteDatabase sQLiteDatabase) {
        if (y.a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
        } catch (Exception e2) {
            if (a.f13036a) {
                Log.e("TrackManager", "beginTransaction: ", e2);
            }
        }
    }
}
