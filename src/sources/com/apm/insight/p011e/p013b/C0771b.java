package com.apm.insight.p011e.p013b;

import android.content.ContentValues;
import android.database.sqlite.SQLiteDatabase;
import com.apm.insight.p011e.p012a.C0768a;
import com.apm.insight.p020l.C0828q;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.HashMap;

/* renamed from: com.apm.insight.e.b.b */
/* loaded from: classes.dex */
public class C0771b extends AbstractC0770a<C0768a> {
    public C0771b() {
        super("duplicatelog");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.apm.insight.p011e.p013b.AbstractC0770a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public ContentValues mo1280a(C0768a c0768a) {
        ContentValues contentValues = new ContentValues();
        contentValues.put("path", c0768a.f1110a);
        contentValues.put("insert_time", Long.valueOf(c0768a.f1111b));
        return contentValues;
    }

    @Override // com.apm.insight.p011e.p013b.AbstractC0770a
    /* renamed from: a */
    protected HashMap<String, String> mo1281a() {
        HashMap<String, String> hashMap = new HashMap<>();
        hashMap.put("path", "TEXT");
        hashMap.put("insert_time", "INTEGER");
        hashMap.put(IronSourceConstants.EVENTS_EXT1, "TEXT");
        hashMap.put("ext2", "TEXT");
        return hashMap;
    }

    @Override // com.apm.insight.p011e.p013b.AbstractC0770a
    /* renamed from: a, reason: avoid collision after fix types in other method and merged with bridge method [inline-methods] */
    public void mo1283a(SQLiteDatabase sQLiteDatabase, C0768a c0768a) {
        if (c0768a == null || m1284a(sQLiteDatabase, c0768a.f1110a)) {
            return;
        }
        super.mo1283a(sQLiteDatabase, (SQLiteDatabase) c0768a);
        try {
            sQLiteDatabase.execSQL("delete from " + this.f1113b + " where _id in (select _id from " + this.f1113b + " order by insert_time desc limit 1000 offset 500)");
        } catch (Exception e2) {
            C0828q.m1779b((Throwable) e2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002d A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:13:? A[RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean m1284a(android.database.sqlite.SQLiteDatabase r11, java.lang.String r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 == 0) goto L2e
            boolean r1 = android.text.TextUtils.isEmpty(r12)
            if (r1 == 0) goto La
            goto L2e
        La:
            r1 = 1
            java.lang.String r3 = r10.f1113b     // Catch: java.lang.Throwable -> L26
            r4 = 0
            java.lang.String r5 = "path=?"
            java.lang.String[] r6 = new java.lang.String[r1]     // Catch: java.lang.Throwable -> L26
            r6[r0] = r12     // Catch: java.lang.Throwable -> L26
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r11
            android.database.Cursor r11 = r2.query(r3, r4, r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L26
            int r12 = r11.getCount()     // Catch: java.lang.Throwable -> L26
            r11.close()     // Catch: java.lang.Throwable -> L24
            goto L2b
        L24:
            r11 = move-exception
            goto L28
        L26:
            r11 = move-exception
            r12 = 0
        L28:
            com.apm.insight.p020l.C0828q.m1779b(r11)
        L2b:
            if (r12 <= 0) goto L2e
            r0 = 1
        L2e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.p011e.p013b.C0771b.m1284a(android.database.sqlite.SQLiteDatabase, java.lang.String):boolean");
    }
}
