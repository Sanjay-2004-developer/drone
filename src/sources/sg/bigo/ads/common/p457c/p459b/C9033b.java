package sg.bigo.ads.common.p457c.p459b;

import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;

/* renamed from: sg.bigo.ads.common.c.b.b */
/* loaded from: classes4.dex */
public class C9033b {

    /* renamed from: a */
    public long f26154a;

    /* renamed from: b */
    public String f26155b;

    /* renamed from: c */
    public String f26156c;

    /* renamed from: d */
    public long f26157d;

    /* renamed from: e */
    public String f26158e;

    /* renamed from: f */
    public long f26159f;

    /* renamed from: g */
    public long f26160g;

    public C9033b(Cursor cursor) {
        this.f26154a = -1L;
        this.f26154a = cursor.getLong(cursor.getColumnIndex("_id"));
        this.f26155b = cursor.getString(cursor.getColumnIndex("event_id"));
        this.f26156c = cursor.getString(cursor.getColumnIndex("event_info"));
        this.f26157d = cursor.getLong(cursor.getColumnIndex("expired_ts"));
        this.f26158e = cursor.getString(cursor.getColumnIndex(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS));
        this.f26159f = cursor.getLong(cursor.getColumnIndex("ctime"));
        this.f26160g = cursor.getLong(cursor.getColumnIndex("mtime"));
    }

    public C9033b(String str, String str2, long j2) {
        this.f26154a = -1L;
        long currentTimeMillis = System.currentTimeMillis();
        this.f26155b = str;
        this.f26156c = str2;
        this.f26157d = j2;
        this.f26158e = "";
        this.f26159f = currentTimeMillis;
        this.f26160g = currentTimeMillis;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != C9033b.class) {
            return false;
        }
        long j2 = this.f26154a;
        return j2 >= 0 && j2 == ((C9033b) obj).f26154a;
    }

    public String toString() {
        return "mId = " + this.f26154a + ",mEventId = " + this.f26155b + ",mExpiredTs = " + this.f26157d + ",eventInfo = " + this.f26156c;
    }
}
