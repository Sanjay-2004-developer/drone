package com.mbridge.msdk.p327e;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.util.Log;
import java.util.List;

/* compiled from: DatabaseManager.java */
/* renamed from: com.mbridge.msdk.e.c */
/* loaded from: classes3.dex */
final class C7498c {

    /* renamed from: a */
    private final C7497b f19956a;

    /* renamed from: b */
    private final String f19957b;

    /* renamed from: c */
    private final Object f19958c = new Object();

    public C7498c(C7497b c7497b, String str) {
        this.f19956a = c7497b;
        this.f19957b = str;
    }

    /* renamed from: a */
    private static boolean m24893a(SQLiteDatabase sQLiteDatabase) {
        return sQLiteDatabase == null || !sQLiteDatabase.isOpen() || sQLiteDatabase.isReadOnly();
    }

    /* renamed from: a */
    public final long m24898a(C7504i c7504i) {
        synchronized (this.f19958c) {
            long j2 = -1;
            if (C7520y.m25049a(this.f19956a)) {
                return -1L;
            }
            SQLiteDatabase writableDatabase = this.f19956a.getWritableDatabase();
            if (m24893a(writableDatabase)) {
                return -1L;
            }
            try {
                try {
                    m24896d(writableDatabase);
                    ContentValues contentValues = new ContentValues(16);
                    C7500e m24940c = c7504i.m24940c();
                    contentValues.put("name", m24940c.m24906a());
                    contentValues.put("type", Integer.valueOf(m24940c.m24913b()));
                    contentValues.put("time_stamp", Long.valueOf(m24940c.m24920f()));
                    contentValues.put("properties", m24940c.m24918d().toString());
                    contentValues.put("priority", Integer.valueOf(m24940c.m24916c()));
                    contentValues.put("state", Integer.valueOf(c7504i.m24942e()));
                    contentValues.put("report_count", Integer.valueOf(c7504i.m24941d()));
                    contentValues.put("uuid", m24940c.m24919e());
                    int i2 = 0;
                    contentValues.put("ignore_max_timeout", Integer.valueOf(m24940c.m24924j() ? 0 : 1));
                    if (!m24940c.m24925k()) {
                        i2 = 1;
                    }
                    contentValues.put("ignore_max_retry_times", Integer.valueOf(i2));
                    contentValues.put("invalid_time", Long.valueOf(c7504i.m24944g()));
                    j2 = writableDatabase.insert(this.f19957b, null, contentValues);
                    m24895c(writableDatabase);
                } catch (Exception e2) {
                    if (C7462a.f19844a) {
                        Log.e("TrackManager", "insert: " + e2.getMessage());
                    }
                }
                return j2;
            } finally {
                m24894b(writableDatabase);
            }
        }
    }

    /* renamed from: a */
    public final List<C7504i> m24899a(int i2) {
        List<C7504i> list;
        Cursor query;
        synchronized (this.f19958c) {
            Cursor cursor = null;
            List<C7504i> list2 = null;
            cursor = null;
            if (C7520y.m25049a(this.f19956a)) {
                return null;
            }
            SQLiteDatabase readableDatabase = this.f19956a.getReadableDatabase();
            if (m24893a(readableDatabase)) {
                return null;
            }
            try {
                try {
                    m24896d(readableDatabase);
                    query = readableDatabase.query(this.f19957b, null, "state = ? OR state = ?", new String[]{String.valueOf(0), String.valueOf(3)}, null, null, "priority DESC", String.valueOf(i2));
                } catch (Exception e2) {
                    e = e2;
                    list = null;
                }
            } catch (Throwable th) {
                th = th;
            }
            try {
                list2 = C7520y.m25051b(query);
                m24895c(readableDatabase);
                m24894b(readableDatabase);
                C7520y.m25047a(query);
            } catch (Exception e3) {
                e = e3;
                List<C7504i> list3 = list2;
                cursor = query;
                list = list3;
                if (C7462a.f19844a) {
                    Log.e("TrackManager", "getAvailable: " + e.getMessage());
                }
                m24894b(readableDatabase);
                C7520y.m25047a(cursor);
                list2 = list;
                return list2;
            } catch (Throwable th2) {
                th = th2;
                cursor = query;
                m24894b(readableDatabase);
                C7520y.m25047a(cursor);
                throw th;
            }
            return list2;
        }
    }

    /* renamed from: a */
    public final int m24897a() {
        synchronized (this.f19958c) {
            int i2 = 0;
            if (C7520y.m25049a(this.f19956a)) {
                return 0;
            }
            SQLiteDatabase readableDatabase = this.f19956a.getReadableDatabase();
            if (m24893a(readableDatabase)) {
                return 0;
            }
            Cursor cursor = null;
            try {
                try {
                    m24896d(readableDatabase);
                    cursor = readableDatabase.query(this.f19957b, null, "state = ? OR state = ?", new String[]{String.valueOf(3), String.valueOf(0)}, null, null, null, null);
                    if (cursor != null && cursor.moveToNext()) {
                        i2 = Math.max(cursor.getCount(), 0);
                    }
                    m24895c(readableDatabase);
                    m24894b(readableDatabase);
                } catch (Exception e2) {
                    if (C7462a.f19844a) {
                        Log.e("TrackManager", "getAvailableCount: " + e2.getMessage());
                    }
                    m24894b(readableDatabase);
                }
                C7520y.m25047a(cursor);
                return i2;
            } catch (Throwable th) {
                m24894b(readableDatabase);
                C7520y.m25047a(cursor);
                throw th;
            }
        }
    }

    /* renamed from: a */
    public final void m24900a(List<C7504i> list) {
        synchronized (this.f19958c) {
            if (!C7520y.m25049a(this.f19956a) && !C7520y.m25050a((List<?>) list)) {
                SQLiteDatabase writableDatabase = this.f19956a.getWritableDatabase();
                if (m24893a(writableDatabase)) {
                    return;
                }
                try {
                    try {
                        m24896d(writableDatabase);
                        for (C7504i c7504i : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("state", (Integer) 1);
                            writableDatabase.update(this.f19957b, contentValues, "uuid = ?", new String[]{c7504i.m24943f()});
                        }
                        m24895c(writableDatabase);
                    } catch (Exception e2) {
                        if (C7462a.f19844a) {
                            Log.e("TrackManager", "updateReportStateReporting: " + e2.getMessage());
                        }
                    }
                } finally {
                    m24894b(writableDatabase);
                }
            }
        }
    }

    /* renamed from: b */
    public final void m24902b(List<C7504i> list) {
        synchronized (this.f19958c) {
            if (!C7520y.m25049a(this.f19956a) && !C7520y.m25050a((List<?>) list)) {
                SQLiteDatabase writableDatabase = this.f19956a.getWritableDatabase();
                if (m24893a(writableDatabase)) {
                    return;
                }
                try {
                    try {
                        m24896d(writableDatabase);
                        for (C7504i c7504i : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("state", (Integer) 2);
                            writableDatabase.update(this.f19957b, contentValues, "uuid = ?", new String[]{c7504i.m24943f()});
                        }
                        m24895c(writableDatabase);
                    } catch (Exception e2) {
                        if (C7462a.f19844a) {
                            Log.e("TrackManager", "updateReportStateSuccess: " + e2.getMessage());
                        }
                    }
                } finally {
                    m24894b(writableDatabase);
                }
            }
        }
    }

    /* renamed from: c */
    public final void m24904c(List<C7504i> list) {
        synchronized (this.f19958c) {
            if (!C7520y.m25049a(this.f19956a) && !C7520y.m25050a((List<?>) list)) {
                SQLiteDatabase writableDatabase = this.f19956a.getWritableDatabase();
                if (m24893a(writableDatabase)) {
                    return;
                }
                try {
                    try {
                        m24896d(writableDatabase);
                        for (C7504i c7504i : list) {
                            ContentValues contentValues = new ContentValues();
                            contentValues.put("state", Integer.valueOf(c7504i.m24942e()));
                            contentValues.put("report_count", Integer.valueOf(c7504i.m24941d()));
                            writableDatabase.update(this.f19957b, contentValues, "uuid = ?", new String[]{c7504i.m24943f()});
                        }
                        m24895c(writableDatabase);
                    } catch (Exception e2) {
                        if (C7462a.f19844a) {
                            Log.e("TrackManager", "updateReportStateFailed: " + e2.getMessage());
                        }
                    }
                } finally {
                    m24894b(writableDatabase);
                }
            }
        }
    }

    /* renamed from: b */
    public final int m24901b() {
        synchronized (this.f19958c) {
            int i2 = -1;
            if (C7520y.m25049a(this.f19956a)) {
                return -1;
            }
            SQLiteDatabase writableDatabase = this.f19956a.getWritableDatabase();
            try {
                if (m24893a(writableDatabase)) {
                    return -1;
                }
                try {
                    m24896d(writableDatabase);
                    i2 = writableDatabase.delete(this.f19957b, "state = ? OR state = ?", new String[]{String.valueOf(-1), String.valueOf(2)});
                    m24895c(writableDatabase);
                } catch (Exception e2) {
                    if (C7462a.f19844a) {
                        Log.e("TrackManager", "deleteInvalidEvents: " + e2.getMessage());
                    }
                }
                return i2;
            } finally {
                m24894b(writableDatabase);
            }
        }
    }

    /* renamed from: c */
    public final void m24903c() {
        synchronized (this.f19958c) {
            if (C7520y.m25049a(this.f19956a)) {
                return;
            }
            SQLiteDatabase writableDatabase = this.f19956a.getWritableDatabase();
            if (m24893a(writableDatabase)) {
                return;
            }
            try {
                try {
                    m24896d(writableDatabase);
                    ContentValues contentValues = new ContentValues();
                    contentValues.put("state", (Integer) 3);
                    writableDatabase.update(this.f19957b, contentValues, "state = ?", new String[]{String.valueOf(1)});
                    m24895c(writableDatabase);
                } catch (Exception e2) {
                    if (C7462a.f19844a) {
                        Log.e("TrackManager", "updateReportStateForReporting: " + e2.getMessage());
                    }
                }
            } finally {
                m24894b(writableDatabase);
            }
        }
    }

    /* renamed from: b */
    private static void m24894b(SQLiteDatabase sQLiteDatabase) {
        if (C7520y.m25049a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.endTransaction();
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "endTransaction: ", e2);
            }
        }
    }

    /* renamed from: c */
    private static void m24895c(SQLiteDatabase sQLiteDatabase) {
        if (C7520y.m25049a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.setTransactionSuccessful();
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "transactionSuccess: ", e2);
            }
        }
    }

    /* renamed from: d */
    private static void m24896d(SQLiteDatabase sQLiteDatabase) {
        if (C7520y.m25049a(sQLiteDatabase)) {
            return;
        }
        try {
            sQLiteDatabase.beginTransaction();
        } catch (Exception e2) {
            if (C7462a.f19844a) {
                Log.e("TrackManager", "beginTransaction: ", e2);
            }
        }
    }
}
