package com.ironsource.eventsmodule;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.os.SystemClock;
import android.provider.BaseColumns;

/* renamed from: com.ironsource.eventsmodule.a */
/* loaded from: classes3.dex */
public class C6923a extends SQLiteOpenHelper implements InterfaceC6929g {

    /* renamed from: e */
    private static C6923a f14938e = null;

    /* renamed from: f */
    private static final String f14939f = " TEXT";

    /* renamed from: g */
    private static final String f14940g = " INTEGER";

    /* renamed from: h */
    private static final String f14941h = ",";

    /* renamed from: a */
    private final int f14942a;

    /* renamed from: b */
    private final int f14943b;

    /* renamed from: c */
    private final String f14944c;

    /* renamed from: d */
    private final String f14945d;

    /* renamed from: com.ironsource.eventsmodule.a$a */
    static abstract class a implements BaseColumns {

        /* renamed from: a */
        public static final String f14946a = "events";

        /* renamed from: b */
        public static final int f14947b = 4;

        /* renamed from: c */
        public static final String f14948c = "eventid";

        /* renamed from: d */
        public static final String f14949d = "timestamp";

        /* renamed from: e */
        public static final String f14950e = "type";

        /* renamed from: f */
        public static final String f14951f = "data";

        a() {
        }
    }

    public C6923a(Context context, String str, int i2) {
        super(context, str, (SQLiteDatabase.CursorFactory) null, i2);
        this.f14942a = 4;
        this.f14943b = 400;
        this.f14944c = "DROP TABLE IF EXISTS events";
        this.f14945d = "CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )";
    }

    /* renamed from: a */
    private ContentValues m20682a(C6924b c6924b, String str) {
        if (c6924b == null) {
            return null;
        }
        ContentValues contentValues = new ContentValues(4);
        contentValues.put("eventid", Integer.valueOf(c6924b.m20692c()));
        contentValues.put("timestamp", Long.valueOf(c6924b.m20693d()));
        contentValues.put("type", str);
        contentValues.put("data", c6924b.m20688a());
        return contentValues;
    }

    /* renamed from: a */
    private synchronized SQLiteDatabase m20683a(boolean z) throws Throwable {
        int i2 = 0;
        while (true) {
            try {
                if (z) {
                    return getWritableDatabase();
                }
                return getReadableDatabase();
            } catch (Throwable th) {
                i2++;
                if (i2 >= 4) {
                    throw th;
                }
                SystemClock.sleep(i2 * 400);
            }
        }
    }

    /* renamed from: a */
    public static synchronized C6923a m20684a(Context context, String str, int i2) {
        C6923a c6923a;
        synchronized (C6923a.class) {
            if (f14938e == null) {
                f14938e = new C6923a(context, str, i2);
            }
            c6923a = f14938e;
        }
        return c6923a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x006d, code lost:
    
        if (r11.isOpen() != false) goto L31;
     */
    @Override // com.ironsource.eventsmodule.InterfaceC6929g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized java.util.ArrayList<com.ironsource.eventsmodule.C6924b> mo20685a(java.lang.String r13) {
        /*
            r12 = this;
            monitor-enter(r12)
            java.util.ArrayList r0 = new java.util.ArrayList     // Catch: java.lang.Throwable -> Lab
            r0.<init>()     // Catch: java.lang.Throwable -> Lab
            r1 = 0
            r2 = 0
            android.database.sqlite.SQLiteDatabase r11 = r12.m20683a(r1)     // Catch: java.lang.Throwable -> L72
            java.lang.String r6 = "type = ?"
            r3 = 1
            java.lang.String[] r7 = new java.lang.String[r3]     // Catch: java.lang.Throwable -> L70
            r7[r1] = r13     // Catch: java.lang.Throwable -> L70
            java.lang.String r10 = "timestamp ASC"
            java.lang.String r4 = "events"
            r5 = 0
            r8 = 0
            r9 = 0
            r3 = r11
            android.database.Cursor r2 = r3.query(r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L70
            int r13 = r2.getCount()     // Catch: java.lang.Throwable -> L70
            if (r13 <= 0) goto L60
            r2.moveToFirst()     // Catch: java.lang.Throwable -> L70
        L28:
            boolean r13 = r2.isAfterLast()     // Catch: java.lang.Throwable -> L70
            if (r13 != 0) goto L5d
            java.lang.String r13 = "eventid"
            int r13 = r2.getColumnIndex(r13)     // Catch: java.lang.Throwable -> L70
            int r13 = r2.getInt(r13)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "timestamp"
            int r1 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L70
            long r3 = r2.getLong(r1)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = "data"
            int r1 = r2.getColumnIndex(r1)     // Catch: java.lang.Throwable -> L70
            java.lang.String r1 = r2.getString(r1)     // Catch: java.lang.Throwable -> L70
            com.ironsource.eventsmodule.b r5 = new com.ironsource.eventsmodule.b     // Catch: java.lang.Throwable -> L70
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: java.lang.Throwable -> L70
            r6.<init>(r1)     // Catch: java.lang.Throwable -> L70
            r5.<init>(r13, r3, r6)     // Catch: java.lang.Throwable -> L70
            r0.add(r5)     // Catch: java.lang.Throwable -> L70
            r2.moveToNext()     // Catch: java.lang.Throwable -> L70
            goto L28
        L5d:
            r2.close()     // Catch: java.lang.Throwable -> L70
        L60:
            boolean r13 = r2.isClosed()     // Catch: java.lang.Throwable -> Lab
            if (r13 != 0) goto L69
            r2.close()     // Catch: java.lang.Throwable -> Lab
        L69:
            boolean r13 = r11.isOpen()     // Catch: java.lang.Throwable -> Lab
            if (r13 == 0) goto L91
            goto L8e
        L70:
            r13 = move-exception
            goto L74
        L72:
            r13 = move-exception
            r11 = r2
        L74:
            java.lang.String r1 = "IronSource"
            java.lang.String r3 = "Exception while loading events: "
            android.util.Log.e(r1, r3, r13)     // Catch: java.lang.Throwable -> L93
            if (r2 == 0) goto L86
            boolean r13 = r2.isClosed()     // Catch: java.lang.Throwable -> Lab
            if (r13 != 0) goto L86
            r2.close()     // Catch: java.lang.Throwable -> Lab
        L86:
            if (r11 == 0) goto L91
            boolean r13 = r11.isOpen()     // Catch: java.lang.Throwable -> Lab
            if (r13 == 0) goto L91
        L8e:
            r11.close()     // Catch: java.lang.Throwable -> Lab
        L91:
            monitor-exit(r12)
            return r0
        L93:
            r13 = move-exception
            if (r2 == 0) goto L9f
            boolean r0 = r2.isClosed()     // Catch: java.lang.Throwable -> Lab
            if (r0 != 0) goto L9f
            r2.close()     // Catch: java.lang.Throwable -> Lab
        L9f:
            if (r11 == 0) goto Laa
            boolean r0 = r11.isOpen()     // Catch: java.lang.Throwable -> Lab
            if (r0 == 0) goto Laa
            r11.close()     // Catch: java.lang.Throwable -> Lab
        Laa:
            throw r13     // Catch: java.lang.Throwable -> Lab
        Lab:
            r13 = move-exception
            monitor-exit(r12)
            throw r13
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.eventsmodule.C6923a.mo20685a(java.lang.String):java.util.ArrayList");
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0034, code lost:
    
        if (r0.isOpen() != false) goto L29;
     */
    @Override // com.ironsource.eventsmodule.InterfaceC6929g
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void mo20686a(java.util.List<com.ironsource.eventsmodule.C6924b> r5, java.lang.String r6) {
        /*
            r4 = this;
            monitor-enter(r4)
            if (r5 == 0) goto L60
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Throwable -> L5d
            if (r0 == 0) goto La
            goto L60
        La:
            r0 = 1
            r1 = 0
            android.database.sqlite.SQLiteDatabase r0 = r4.m20683a(r0)     // Catch: java.lang.Throwable -> L3a
            java.util.Iterator r5 = r5.iterator()     // Catch: java.lang.Throwable -> L37
        L14:
            boolean r2 = r5.hasNext()     // Catch: java.lang.Throwable -> L37
            if (r2 == 0) goto L2e
            java.lang.Object r2 = r5.next()     // Catch: java.lang.Throwable -> L37
            com.ironsource.eventsmodule.b r2 = (com.ironsource.eventsmodule.C6924b) r2     // Catch: java.lang.Throwable -> L37
            android.content.ContentValues r2 = r4.m20682a(r2, r6)     // Catch: java.lang.Throwable -> L37
            if (r0 == 0) goto L14
            if (r2 == 0) goto L14
            java.lang.String r3 = "events"
            r0.insert(r3, r1, r2)     // Catch: java.lang.Throwable -> L37
            goto L14
        L2e:
            if (r0 == 0) goto L4e
            boolean r5 = r0.isOpen()     // Catch: java.lang.Throwable -> L5d
            if (r5 == 0) goto L4e
            goto L4b
        L37:
            r5 = move-exception
            r1 = r0
            goto L3b
        L3a:
            r5 = move-exception
        L3b:
            java.lang.String r6 = "IronSource"
            java.lang.String r0 = "Exception while saving events: "
            android.util.Log.e(r6, r0, r5)     // Catch: java.lang.Throwable -> L50
            if (r1 == 0) goto L4e
            boolean r5 = r1.isOpen()     // Catch: java.lang.Throwable -> L5d
            if (r5 == 0) goto L4e
            r0 = r1
        L4b:
            r0.close()     // Catch: java.lang.Throwable -> L5d
        L4e:
            monitor-exit(r4)
            return
        L50:
            r5 = move-exception
            if (r1 == 0) goto L5c
            boolean r6 = r1.isOpen()     // Catch: java.lang.Throwable -> L5d
            if (r6 == 0) goto L5c
            r1.close()     // Catch: java.lang.Throwable -> L5d
        L5c:
            throw r5     // Catch: java.lang.Throwable -> L5d
        L5d:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        L60:
            monitor-exit(r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.eventsmodule.C6923a.mo20686a(java.util.List, java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:9:0x0016, code lost:
    
        if (r5.isOpen() != false) goto L17;
     */
    @Override // com.ironsource.eventsmodule.InterfaceC6929g
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public synchronized void mo20687b(java.lang.String r5) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.lang.String r0 = "type = ?"
            r1 = 1
            java.lang.String[] r2 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L3e
            r3 = 0
            r2[r3] = r5     // Catch: java.lang.Throwable -> L3e
            android.database.sqlite.SQLiteDatabase r5 = r4.m20683a(r1)     // Catch: java.lang.Throwable -> L1b
            java.lang.String r1 = "events"
            r5.delete(r1, r0, r2)     // Catch: java.lang.Throwable -> L19
            boolean r0 = r5.isOpen()     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L2f
            goto L2c
        L19:
            r0 = move-exception
            goto L1d
        L1b:
            r0 = move-exception
            r5 = 0
        L1d:
            java.lang.String r1 = "IronSource"
            java.lang.String r2 = "Exception while clearing events: "
            android.util.Log.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L31
            if (r5 == 0) goto L2f
            boolean r0 = r5.isOpen()     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L2f
        L2c:
            r5.close()     // Catch: java.lang.Throwable -> L3e
        L2f:
            monitor-exit(r4)
            return
        L31:
            r0 = move-exception
            if (r5 == 0) goto L3d
            boolean r1 = r5.isOpen()     // Catch: java.lang.Throwable -> L3e
            if (r1 == 0) goto L3d
            r5.close()     // Catch: java.lang.Throwable -> L3e
        L3d:
            throw r0     // Catch: java.lang.Throwable -> L3e
        L3e:
            r5 = move-exception
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.eventsmodule.C6923a.mo20687b(java.lang.String):void");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onCreate(SQLiteDatabase sQLiteDatabase) {
        sQLiteDatabase.execSQL("CREATE TABLE events (_id INTEGER PRIMARY KEY,eventid INTEGER,timestamp INTEGER,type TEXT,data TEXT )");
    }

    @Override // android.database.sqlite.SQLiteOpenHelper
    public void onUpgrade(SQLiteDatabase sQLiteDatabase, int i2, int i3) {
        sQLiteDatabase.execSQL("DROP TABLE IF EXISTS events");
        onCreate(sQLiteDatabase);
    }
}
