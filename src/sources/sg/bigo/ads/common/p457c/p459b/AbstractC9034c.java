package sg.bigo.ads.common.p457c.p459b;

import android.database.Cursor;
import com.amazon.aps.shared.metrics.model.ApsMetricsDataMap;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;
import sg.bigo.ads.common.utils.C9125j;

/* renamed from: sg.bigo.ads.common.c.b.c */
/* loaded from: classes4.dex */
public abstract class AbstractC9034c {

    /* renamed from: a */
    public long f26161a;

    /* renamed from: b */
    public boolean f26162b;

    /* renamed from: c */
    public int f26163c;

    /* renamed from: d */
    public long f26164d;

    /* renamed from: e */
    public String f26165e;

    /* renamed from: f */
    public long f26166f;

    /* renamed from: g */
    public long f26167g;

    /* renamed from: h */
    public Map<String, String> f26168h;

    public AbstractC9034c(Cursor cursor) {
        this.f26161a = -1L;
        this.f26162b = false;
        this.f26163c = 0;
        this.f26164d = 0L;
        this.f26165e = "";
        this.f26161a = cursor.getLong(cursor.getColumnIndex("_id"));
        try {
            this.f26168h = C9125j.m30746a(new JSONObject(cursor.getString(cursor.getColumnIndex("ad_data"))));
        } catch (JSONException unused) {
        }
        mo30279a(cursor.getString(cursor.getColumnIndex("tracker_imp")));
        mo30281b(cursor.getString(cursor.getColumnIndex("tracker_cli")));
        mo30283c(cursor.getString(cursor.getColumnIndex("tracker_nurl")));
        mo30285d(cursor.getString(cursor.getColumnIndex("tracker_lurl")));
        this.f26163c = cursor.getInt(cursor.getColumnIndex("tracker_type"));
        this.f26164d = cursor.getLong(cursor.getColumnIndex("last_retry_ts"));
        this.f26165e = cursor.getString(cursor.getColumnIndex(ApsMetricsDataMap.APSMETRICS_FIELD_EXTRAATTRS));
        this.f26166f = cursor.getLong(cursor.getColumnIndex("ctime"));
        this.f26167g = cursor.getLong(cursor.getColumnIndex("mtime"));
        this.f26162b = true;
    }

    public AbstractC9034c(Map<String, String> map) {
        this.f26161a = -1L;
        this.f26162b = false;
        this.f26163c = 0;
        this.f26164d = 0L;
        this.f26165e = "";
        long currentTimeMillis = System.currentTimeMillis();
        this.f26168h = map;
        this.f26166f = currentTimeMillis;
        this.f26167g = currentTimeMillis;
    }

    /* renamed from: a */
    public final String m30278a() {
        Map<String, String> map = this.f26168h;
        if (map == null) {
            return "";
        }
        if ((map instanceof HashMap) && map != null) {
            map.remove(null);
            map.values().removeAll(Collections.singleton(null));
        }
        return new JSONObject(this.f26168h).toString();
    }

    /* renamed from: a */
    protected abstract void mo30279a(String str);

    /* renamed from: b */
    public abstract String mo30280b();

    /* renamed from: b */
    protected abstract void mo30281b(String str);

    /* renamed from: c */
    public abstract String mo30282c();

    /* renamed from: c */
    protected abstract void mo30283c(String str);

    /* renamed from: d */
    public abstract String mo30284d();

    /* renamed from: d */
    protected abstract void mo30285d(String str);

    /* renamed from: e */
    public abstract String mo30286e();

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (obj.getClass() != AbstractC9034c.class) {
            return false;
        }
        long j2 = this.f26161a;
        return j2 >= 0 && j2 == ((AbstractC9034c) obj).f26161a;
    }

    /* renamed from: f */
    public long mo30287f() {
        return 0L;
    }

    public String toString() {
        return "mId = " + this.f26161a;
    }
}
