package com.mbridge.msdk.foundation.p337db;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import com.mbridge.msdk.foundation.same.report.BatchReportMessage;
import com.mbridge.msdk.system.NoProGuard;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.UUID;

/* loaded from: classes3.dex */
public class BatchReportDao extends C7538a<BatchReportMessage> implements NoProGuard, Serializable {
    private static volatile BatchReportDao instance;

    protected BatchReportDao(AbstractC7545g abstractC7545g) {
        super(abstractC7545g);
    }

    public static BatchReportDao getInstance(AbstractC7545g abstractC7545g) {
        if (instance == null) {
            synchronized (BatchReportDao.class) {
                if (instance == null) {
                    instance = new BatchReportDao(abstractC7545g);
                }
            }
        }
        return instance;
    }

    public static BatchReportDao getInstance(Context context) {
        if (instance == null) {
            synchronized (BatchReportDao.class) {
                if (instance == null) {
                    instance = new BatchReportDao(C7546h.m25341a(context));
                }
            }
        }
        return instance;
    }

    public synchronized void addReportMessage(String str, int i2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase == null || !writableDatabase.isOpen() || writableDatabase.isReadOnly()) {
            return;
        }
        try {
            ContentValues contentValues = new ContentValues();
            contentValues.put("report_message", str);
            contentValues.put("time", Long.valueOf(System.currentTimeMillis()));
            contentValues.put("uuid", UUID.randomUUID().toString().replace("-", ""));
            contentValues.put("report_state", (Integer) 0);
            contentValues.put("type", Integer.valueOf(i2));
            writableDatabase.insert("batch_report", null, contentValues);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    public synchronized ArrayList<BatchReportMessage> getBatchReportMessages(long j2, int i2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        Cursor cursor = null;
        if (writableDatabase != null && writableDatabase.isOpen() && !writableDatabase.isReadOnly()) {
            ArrayList<BatchReportMessage> arrayList = new ArrayList<>();
            StringBuilder sb = new StringBuilder("SELECT * FROM batch_report WHERE time <= ");
            sb.append(j2);
            sb.append(" AND report_state = 0 AND type");
            sb.append(" = " + i2);
            sb.append(" ORDER BY time ASC ");
            try {
                try {
                    Cursor rawQuery = writableDatabase.rawQuery(sb.toString(), null);
                    if (rawQuery != null) {
                        while (rawQuery.moveToNext()) {
                            try {
                                arrayList.add(new BatchReportMessage(rawQuery.getString(rawQuery.getColumnIndex("uuid")), rawQuery.getString(rawQuery.getColumnIndex("report_message")), rawQuery.getLong(rawQuery.getColumnIndex("time"))));
                            } catch (Throwable th) {
                                th = th;
                                cursor = rawQuery;
                                if (cursor != null) {
                                    try {
                                        cursor.close();
                                    } catch (Exception unused) {
                                    }
                                }
                                throw th;
                            }
                        }
                    }
                    if (rawQuery != null) {
                        try {
                            rawQuery.close();
                        } catch (Exception unused2) {
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            try {
                ContentValues contentValues = new ContentValues();
                contentValues.put("report_state", (Integer) 1);
                writableDatabase.update("batch_report", contentValues, "time <= " + j2, null);
            } catch (Exception e3) {
                e3.printStackTrace();
            }
            return arrayList;
        }
        return null;
    }

    public synchronized void updateMessagesReportState(ArrayList<BatchReportMessage> arrayList) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase != null && writableDatabase.isOpen() && !writableDatabase.isReadOnly()) {
            if (arrayList != null && arrayList.size() != 0 && writableDatabase != null) {
                Iterator<BatchReportMessage> it = arrayList.iterator();
                while (it.hasNext()) {
                    BatchReportMessage next = it.next();
                    try {
                        ContentValues contentValues = new ContentValues();
                        contentValues.put("report_state", (Integer) 0);
                        writableDatabase.update("batch_report", contentValues, "uuid = '" + next.getUuid() + "'", null);
                    } catch (Exception e2) {
                        e2.printStackTrace();
                    }
                }
            }
        }
    }

    public synchronized void deleteBatchReportMessagesByTimestamp(long j2) {
        SQLiteDatabase writableDatabase = getWritableDatabase();
        if (writableDatabase != null && writableDatabase.isOpen() && !writableDatabase.isReadOnly()) {
            try {
                writableDatabase.execSQL("delete from batch_report where time <= " + j2);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
